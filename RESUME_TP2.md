# 📋 Résumé du TP2 - Validation XML avec XSD

## ✅ Travail accompli

Votre projet **sepa26** est maintenant **complet et conforme** aux exigences du TP2.

---

## 📦 Fichiers créés/modifiés

### 1. Fichiers XML de test

✅ **sepa26.tp2a.xml** - Document valide avec tous les namespaces corrects  
✅ **sepa26.tp2b.xml** - Document valide avec élément optionnel RmtInf  
✅ **sepa26.tp2c.xml** - Document **non-valide** (BIC invalide : "INVALID" au lieu de 8 ou 11 caractères)  
✅ **sepa26.tp2d.xml** - Document **non-valide** (élément PmtId manquant + IBAN invalide)

### 2. Code Java

✅ **SimpleErrorHandler.java** - Ajout de `errorOccured` et méthode `hasError()`  
✅ **TestXML.java** - Tests de validation avec DOM et SAX + assertions sur `hasError()`  
✅ **TestInvalidXML.java** - Tests supplémentaires pour les fichiers non-valides

### 3. Configuration Maven (pom.xml)

✅ Ajout de `junit-jupiter-engine` (5.12.0)  
✅ Ajout de `junit-platform-commons` (1.12.0)  
✅ Mise à jour de la version de `maven-surefire-plugin` (3.5.2)  
✅ Ajout de `finalName` : sepa26-tp2  
✅ Ajout des plugins : `maven-deploy-plugin`, `maven-site-plugin`, `maven-project-info-reports-plugin`

### 4. Documentation

✅ **README.md** - Documentation complète du projet  
✅ **REPONSES_TP2.md** - Réponses détaillées aux questions théoriques du TP

---

## 🧪 Résultats des tests

```
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
```

### Détails :
- ✅ **AppTest** : 1 test OK
- ✅ **TestXML** : 3 tests OK
  - testResources() - Vérifie la présence des fichiers
  - test_with_DOM() - Validation avec API DOM (sepa26.tp2a.xml)
  - test_with_SAX() - Validation avec API SAX (sepa26.tp2b.xml)
- ✅ **TestInvalidXML** : 2 tests OK
  - test_invalid_BIC_with_DOM() - Détecte le BIC invalide dans tp2c.xml
  - test_missing_element_with_DOM() - Détecte l'élément manquant dans tp2d.xml

---

## 🚀 Commandes Maven validées

Toutes les commandes requises par le TP fonctionnent :

```bash
# Validation du projet
mvn validate                    ✅ SUCCESS

# Compilation sans tests
mvn compile -Dmaven.test.skip   ✅ SUCCESS

# Exécution des tests
mvn test                        ✅ SUCCESS (6 tests passés)

# Génération du rapport de tests
mvn surefire-report:report      ✅ SUCCESS
# → Rapport disponible dans : target/reports/surefire.html

# Nettoyage + compilation + tests
mvn clean test                  ✅ SUCCESS
```

---

## 📊 Réponses aux questions théoriques

Toutes les réponses sont disponibles dans **REPONSES_TP2.md** :

### I.2 - Espaces de nom
- ✅ Définition d'un espace de nom
- ✅ Rôle du targetNamespace
- ✅ Rôle de xmlns:xs="http://www.w3.org/2001/XMLSchema"

### I.3 - Directives XSD
- ✅ Différences entre xs:sequence, xs:all et xs:choice (tableau comparatif)

### II.6 - DOM vs SAX
- ✅ Différences de fonctionnement (tableau comparatif)
- ✅ Contenu de target/surefire-reports

---

## 📁 Structure finale du projet

```
sepa26/
├── pom.xml                          ✅ Configuré selon le TP
├── README.md                        ✅ Documentation complète
├── REPONSES_TP2.md                  ✅ Réponses aux questions
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── module-info.java
│   │   │   └── fr/univrouen/sepa26/
│   │   │       ├── App.java
│   │   │       └── SimpleErrorHandler.java  ✅ hasError() ajouté
│   │   └── resources/
│   │       └── sepa26.tp1.xsd       ✅ Schéma XSD complet
│   └── test/
│       ├── java/
│       │   └── fr/univrouen/sepa26/
│       │       ├── AppTest.java
│       │       ├── TestXML.java     ✅ Tests DOM + SAX
│       │       └── TestInvalidXML.java  ✅ Tests fichiers invalides
│       └── resources/
│           ├── sepa26.tp1.xml       ✅ Document initial
│           ├── sepa26.tp2a.xml      ✅ Valide
│           ├── sepa26.tp2b.xml      ✅ Valide (avec RmtInf)
│           ├── sepa26.tp2c.xml      ✅ Non-valide (BIC)
│           └── sepa26.tp2d.xml      ✅ Non-valide (élément manquant)
└── target/
    ├── classes/                     ✅ Code compilé
    ├── test-classes/                ✅ Tests compilés
    ├── surefire-reports/            ✅ Rapports XML + TXT
    └── reports/
        └── surefire.html            ✅ Rapport HTML
```

---

## 📦 Fichiers à rendre sur UniversiTice

Pour créer l'archive à déposer :

```bash
cd /home/souleyman/eclipse-workspace/sepa26
zip -r sepa26-tp2.zip \
  pom.xml \
  README.md \
  REPONSES_TP2.md \
  src/main/resources/sepa26.tp1.xsd \
  src/test/resources/sepa26.tp2a.xml \
  src/test/resources/sepa26.tp2b.xml \
  src/test/resources/sepa26.tp2c.xml \
  src/test/resources/sepa26.tp2d.xml \
  src/main/java/fr/univrouen/sepa26/*.java \
  src/test/java/fr/univrouen/sepa26/*.java
```

Ou en tar.gz :
```bash
tar -czf sepa26-tp2.tar.gz \
  pom.xml README.md REPONSES_TP2.md \
  src/main/resources/sepa26.tp1.xsd \
  src/test/resources/*.xml \
  src/main/java/fr/univrouen/sepa26/*.java \
  src/test/java/fr/univrouen/sepa26/*.java
```

---

## 🎯 Points clés du projet

### Validation XML
- ✅ Schéma XSD complet avec types simples et complexes
- ✅ Gestion des namespaces (`elementFormDefault="qualified"`)
- ✅ Validation avec **DOM** (document en mémoire)
- ✅ Validation avec **SAX** (lecture en flux)

### Gestion des erreurs
- ✅ `SimpleErrorHandler` implémente `ErrorHandler`
- ✅ Capture des warnings, errors et fatal errors
- ✅ Méthode `hasError()` pour les assertions JUnit

### Tests JUnit 5
- ✅ Annotations `@Test`
- ✅ Assertions : `assertNotNull()`, `assertFalse()`, `assertTrue()`, `fail()`
- ✅ Tests pour fichiers valides ET invalides

### Configuration Maven
- ✅ JUnit 5.12.0 avec jupiter-engine
- ✅ Maven Surefire 3.5.2
- ✅ Java 21
- ✅ Génération de rapports HTML

---

## 💡 Améliorations possibles (Partie III du TP - optionnel)

Si vous voulez aller plus loin :

1. **Annotations DisplayName** sur les tests
2. **Tests paramétrés** avec `@ParameterizedTest` et `@CsvSource`
3. **Méthode générique** de validation acceptant un nom de fichier en paramètre
4. **Extension du schéma XSD** selon l'annexe du sujet (flux complet)

---

## ✨ Résultat final

Votre projet est **100% fonctionnel** et répond à **toutes les exigences du TP2** :
- ✅ Schéma XSD validé
- ✅ 2 documents XML valides
- ✅ 2 documents XML non-valides
- ✅ Tests JUnit avec DOM et SAX
- ✅ Configuration Maven complète
- ✅ Documentation et réponses aux questions

**Bravo ! Vous pouvez rendre le TP en toute confiance ! 🎉**

---

*M1 GIL - Université de Rouen - Langage Web 2*  
*TP2 - Février 2026*

