# TP-15 Service GraphQL avec Spring Boot

Un service GraphQL pour la gestion de comptes bancaires et de transactions, développé avec Spring Boot.

## Technologies utilisées

- **Spring Boot 3.5.8**
- **Spring GraphQL**
- **Spring Data JPA**
- **H2 Database** (base de données en mémoire)
- **Lombok**
- **Java 17**

## Fonctionnalités

### Queries (Requêtes)

- `allComptes`: Récupère tous les comptes
- `compteById(id: ID)`: Récupère un compte par son ID
- `totalSolde`: Retourne des statistiques sur les soldes (count, sum, average)
- `compteTransactions(id: ID)`: Récupère toutes les transactions d'un compte
- `transactionStats`: Retourne des statistiques sur les transactions (count, sumDepots, sumRetraits)

### Mutations

- `saveCompte(compte: CompteRequest)`: Crée ou met à jour un compte
- `addTransaction(transactionRequest: TransactionRequest)`: Ajoute une transaction à un compte

## Configuration

Le service s'exécute sur le port **8082** par défaut.

### Accès à GraphiQL

GraphiQL est activé et accessible à l'adresse: `http://localhost:8082/graphiql`

### Accès à la console H2

La console H2 est accessible à: `http://localhost:8082/h2-console`

- URL JDBC: `jdbc:h2:mem:banque`
- Username: `sa`
- Password: (vide)

## Structure du projet

```
src/
├── main/
│   ├── java/com/example/banqueservice/
│   │   ├── controllers/
│   │   │   └── CompteControllerGraphQL.java
│   │   ├── entities/
│   │   │   ├── Compte.java
│   │   │   ├── CompteRequest.java
│   │   │   ├── Transaction.java
│   │   │   ├── TransactionRequest.java
│   │   │   ├── TypeCompte.java
│   │   │   └── TypeTransaction.java
│   │   ├── repositories/
│   │   │   ├── CompteRepository.java
│   │   │   └── TransactionRepository.java
│   │   └── exception/
│   │       └── GraphQLExceptionHandler.java
│   └── resources/
│       ├── application.properties
│       └── graphql/
│           └── schema.graphqls
```

## Exécution

### Prérequis

- Java 17 ou supérieur
- Maven 3.6+

### Lancer l'application

```bash
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

## Exemples de requêtes GraphQL

### Créer un compte

```graphql
mutation {
  saveCompte(compte: {
    solde: 1000.0
    dateCreation: "2024-01-15"
    type: COURANT
  }) {
    id
    solde
    type
  }
}
```

### Récupérer tous les comptes

```graphql
query {
  allComptes {
    id
    solde
    dateCreation
    type
  }
}
```

### Ajouter une transaction

```graphql
mutation {
  addTransaction(transactionRequest: {
    compteId: 1
    montant: 500.0
    date: "2024-01-20"
    type: DEPOT
  }) {
    id
    montant
    type
    compte {
      id
      solde
    }
  }
}
```

### Obtenir les statistiques

```graphql
query {
  totalSolde {
    count
    sum
    average
  }
  transactionStats {
    count
    sumDepots
    sumRetraits
  }
}
```

## Auteur

Développé dans le cadre du TP-15 sur les services GraphQL avec Spring Boot.

