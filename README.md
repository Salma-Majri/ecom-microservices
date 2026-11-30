#  Système Distribué de Gestion de Commandes (E-Commerce)

Ce projet est une application de gestion de commandes basée sur une **architecture micro-services** pilotée par les événements. Il met en œuvre les patterns **CQRS** (Command Query Responsibility Segregation) et **Event Sourcing** pour garantir scalabilité, résilience et traçabilité.

##  Technologies Utilisées

- **Framework** : Spring Boot 3.3.5, Spring Cloud 2023.0.3
- **CQRS / Event Sourcing** : Axon Framework 4.10.3, Axon Server 2024.1.4
- **Services techniques** : Spring Cloud Gateway, Eureka, Spring Cloud Config
- **Persistance** : MySQL 8 (une base par micro-service), Spring Data JPA
- **Streaming** : Apache Kafka 3.8, Kafka Streams
- **Déploiement** : Docker, Docker Compose

---

##  Architecture du Système

L'architecture repose sur un point d'entrée unique (Gateway) et des micro-services indépendants communiquant de manière asynchrone via Axon Server et Kafka.

```mermaid
graph TD
    Client[Frontend / Client] -->|HTTP| GW[Gateway Service :8888]
    
    subgraph Spring Cloud
        GW -->|Routage| EU[Discovery Service Eureka :8761]
        CONF[Config Service :9999]
    end

    GW --> CUST[Customer Service :8081]
    GW --> INV[Inventory Service :8082]
    GW --> ORD[Order Service :8083]

    subgraph Event-Driven Core
        CUST <-->|Commandes/Events| AXON[(Axon Server)]
        INV <-->|Commandes/Events| AXON
        ORD <-->|Commandes/Events| AXON
    end

    ORD -->|Publie OrderCreatedEvent| KAFKA[Apache Kafka]
    KAFKA -->|Consomme| ANA[Analytics Service :8084]

    CUST --> DB1[(MySQL customer_db)]
    INV --> DB2[(MySQL inventory_db)]
    ORD --> DB3[(MySQL order_db)]
```

### Ports et Bases de Données

| Service | Port | Base de données |
| :--- | :---: | :--- |
| `discovery-service` | `8761` | - |
| `config-service` | `9999` | - |
| `gateway-service` | `8888` | - |
| `customer-service` | `8081` | `customer_db` |
| `inventory-service` | `8082` | `inventory_db` |
| `order-service` | `8083` | `order_db` |
| `analytics-service` | `8084` | - (State store Kafka) |

---

##  Diagramme de Classes Global

Chaque micro-service possède sa propre base de données (*Database per service*). Les relations inter-services sont gérées par des identifiants (ex: `customerId` dans `Order`) et non par des clés étrangères JPA.

```mermaid
classDiagram
    class Customer {
        +String id
        +String name
        +String email
        +String address
        +String phone
    }

    class Product {
        +String id
        +String name
        +double price
        +int quantity
    }

    class Order {
        +String id
        +Date date
        +OrderStatus status
        +String customerId
    }

    class OrderItem {
        +Long id
        +String productId
        +double price
        +int quantity
    }

    class OrderStatus {
        <<enumeration>>
        CREATED
        ACTIVATED
        IN_PREPARATION
        SHIPPED
        DELIVERED
        CANCELLED
    }

    Order "1" *-- "many" OrderItem : contient
    Order --> OrderStatus : statut
    Order ..> Customer : référence (customerId)
    OrderItem ..> Product : référence (productId)
```

---

##  Fonctionnement CQRS et Event Sourcing

Le système sépare strictement l'écriture (**Command**) de la lecture (**Query**) :

1. **Command** : Le client envoie une requête d'écriture. L'Agrégat valide les règles métier et émet un Événement.
2. **Event Store** : L'événement est stocké de manière immuable dans Axon Server (*Event Sourcing*).
3. **Query** : Les *Event Handlers* écoutent ces événements pour mettre à jour la base MySQL (Projection). Les requêtes de lecture lisent ensuite cette base optimisée.

### Cycle de vie d'une commande (Order)

L'agrégat `OrderAggregate` garantit le respect strict des transitions de statut :
`CREATED` ➔ `ACTIVATED` ➔ `IN_PREPARATION` ➔ `SHIPPED` ➔ `DELIVERED`  
*(Annulation possible à chaque étape via `CANCELLED`)*.

---

##  Démarrage de l'Infrastructure

L'infrastructure de base (Axon Server, MySQL, Kafka) est conteneurisée. Pour la lancer :

```bash
docker-compose up -d
```

- **Axon Server** : `http://localhost:8024`
- **MySQL** : `localhost:3306` (`root` / `root`)
- **Kafka** : `localhost:9092`

> ️ **Note sur Axon Server** : L'image utilisée est `axoniq/axonserver:2024.1.4-jdk-17`. La version `latest` exige une licence commerciale (essai limité à 12h).


---

## Défis Rencontrés et Solutions

| Problème | Solution |
| :--- | :--- |
| Spring Boot 4 incompatible avec Axon 4 | Alignement manuel des `pom.xml` sur Spring Boot `3.3.5` |
| Axon Server `latest` limité à 12h | Utilisation de l'image `2024.1.4-jdk-17` |
| Erreur gRPC `UnsupportedOperationException` | Mise à jour d'Axon Framework en `4.10.3` |
| `No spring.config.import property` | Ajout de la propriété dans chaque micro-service client du Config Server |

---

##  Auteur

- **Réalisé par** : Salma MAJRI
- **Encadré par** : Pr. Mohamed YOUSSFI