# SEPA26 - Validation XML avec XSD

## 📚 Description du projet

Projet universitaire (M1 GIL - Université de Rouen) pour le cours de Langage Web 2.  
Ce projet implémente la validation de documents XML SEPA (Single Euro Payments Area) à l'aide de schémas XSD en Java.

## 🎯 Objectifs pédagogiques

- Création et manipulation de schémas XSD
- Validation de documents XML avec les API Java DOM et SAX
- Configuration d'un projet Maven avec JUnit 5
- Gestion des espaces de noms XML
- Tests unitaires avec JUnit 5

## 📁 Structure du projet

```
sepa26/
├── pom.xml                           # Configuration Maven
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── fr/univrouen/sepa26/
│   │   │       ├── App.java          # Classe principale
│   │   │       └── SimpleErrorHandler.java  # Gestionnaire d'erreurs SAX/DOM
│   │   └── resources/
│   │       └── sepa26.tp1.xsd        # Schéma XSD SEPA
│   └── test/
│       ├── java/
│       │   └── fr/univrouen/sepa26/
│       │       ├── AppTest.java
│       │       └── TestXML.java      # Tests de validation XML
│       └── resources/
│           ├── sepa26.tp1.xml        # Document XML initial
│           ├── sepa26.tp2a.xml       # Document XML valide (sans elementFormDefault)
│           ├── sepa26.tp2b.xml       # Document XML valide (avec elementFormDefault="qualified")
│           ├── sepa26.tp2c.xml       # Document XML non-valide (BIC invalide)
│           └── sepa26.tp2d.xml       # Document XML non-valide (élément manquant)
└── target/                           # Fichiers compilés (généré par Maven)
```

## 🛠️ Technologies utilisées

- **Java 21** (OpenJDK)
- **Maven 3.x** - Gestion des dépendances et build
- **JUnit 5.12.0** - Framework de tests
- **API Java XML** :
  - DOM (Document Object Model)
  - SAX (Simple API for XML)
  - javax.xml.validation

## 🚀 Commandes Maven

### Compilation du projet
```bash
mvn compile
```

### Compilation sans tests
```bash
mvn compile -Dmaven.test.skip
```

### Exécution des tests
```bash
mvn test
```

### Validation du projet
```bash
mvn validate
```

### Nettoyage
```bash
mvn clean
```

### Package (création du JAR)
```bash
mvn package
```

### Génération du rapport de tests
```bash
mvn surefire-report:report
```
Le rapport HTML sera disponible dans `target/site/surefire-report.html`

## 📝 Description des fichiers XSD/XML

### Schéma XSD (sepa26.tp1.xsd)

Le schéma définit la structure d'un prélèvement SEPA avec les types suivants :

- **Max35Text** : Chaîne de 1 à 35 caractères alphanumériques
- **AmountType** : Montant décimal (18 chiffres, 2 décimales)
- **CurrencyType** : Code devise ISO 4217 (3 lettres)
- **IBANType** : Numéro IBAN (5 à 34 caractères)
- **BICType** : Code BIC bancaire (8 ou 11 caractères)

### Éléments principaux

- **DrctDbtTxInf** : Élément racine (Information de transaction de débit direct)
- **PmtId** : Identifiant du paiement
- **InstdAmt** : Montant avec devise
- **DrctDbtTx** : Informations sur le mandat
- **DbtrAgt** : Agent du débiteur (banque)
- **Dbtr** : Débiteur
- **DbtrAcct** : Compte du débiteur
- **RmtInf** : Information de remise (optionnel)

## 🧪 Tests implémentés

### 1. testResources()
Vérifie la présence des fichiers XSD et XML dans les ressources.

### 2. test_with_DOM()
Valide un document XML en utilisant l'API DOM (charge tout le document en mémoire).

### 3. test_with_SAX()
Valide un document XML en utilisant l'API SAX (lecture événementielle, plus économe en mémoire).

## 📊 Différences DOM vs SAX

| Critère | DOM | SAX |
|---------|-----|-----|
| Chargement | Tout le document en mémoire | Lecture en flux (stream) |
| Mémoire | Consommation élevée | Consommation faible |
| Vitesse | Plus lent au chargement | Plus rapide |
| Navigation | Bidirectionnelle | Unidirectionnelle |
| Modification | Possible | Non (lecture seule) |
| Usage | Petits documents, modifications | Gros documents, validation |

## 📄 Espaces de noms (Namespaces)

### Qu'est-ce qu'un espace de nom ?
Un espace de nom XML permet d'éviter les conflits de noms d'éléments en les qualifiant avec un URI unique.

### Rôle du targetNamespace
Définit l'URI de l'espace de nom dans lequel les éléments du schéma sont définis.

### xmlns:xs="http://www.w3.org/2001/XMLSchema"
Déclare le préfixe `xs` pour référencer les types et éléments du langage XSD.

### elementFormDefault="qualified"
Indique que tous les éléments locaux doivent être qualifiés avec l'espace de nom (préfixe `p:`).

## 🔍 Directives XSD

- **xs:sequence** : Les éléments doivent apparaître dans l'ordre spécifié
- **xs:all** : Les éléments peuvent apparaître dans n'importe quel ordre (une seule fois)
- **xs:choice** : Un seul élément parmi les choix proposés doit être présent

## 👨‍💻 Auteur

Projet réalisé dans le cadre du TP2 - M1 GIL  
Université de Rouen - Langage Web 2  
Février 2026

## 📜 Licence

Projet éducatif - Université de Rouen

