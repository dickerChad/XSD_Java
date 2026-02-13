# Réponses aux questions du TP2

## I.2 - Espaces de nom

### Différence entre sepa26.tp2a.xml et sepa26.tp2b.xml

- **sepa26.tp2a.xml** : Généré avec `elementFormDefault="qualified"` dans le schéma XSD. Tous les éléments (même les éléments locaux/enfants) doivent être préfixés par le namespace (`p:`).

- **sepa26.tp2b.xml** : Similaire à tp2a.xml mais avec des données de test différentes et l'ajout d'un élément optionnel `RmtInf`.

### Questions

#### Quelle est la définition d'un espace de nom ?

Un **espace de nom XML (namespace)** est un mécanisme qui permet d'éviter les conflits de noms d'éléments en les qualifiant avec un **URI (Uniform Resource Identifier) unique**. 

Cela permet d'utiliser plusieurs vocabulaires XML dans un même document sans risque d'ambiguïté. Par exemple, l'élément `<table>` pourrait désigner une table HTML ou une table de données - l'espace de nom permet de les différencier.

#### Quel est le rôle du targetNamespace ?

Le **targetNamespace** définit l'**URI de l'espace de nom** dans lequel les éléments et types définis par le schéma XSD appartiennent.

Dans notre cas :
```xml
targetNamespace="http://univ.fr/sepa26"
```

Cela signifie que tous les éléments déclarés dans ce schéma (DrctDbtTxInf, PmtId, InstdAmt, etc.) appartiennent à l'espace de nom `http://univ.fr/sepa26`.

Les documents XML qui utilisent ce schéma doivent déclarer cet espace de nom :
```xml
xmlns:p="http://univ.fr/sepa26"
```

#### Quel est le rôle de l'élément xmlns:xs="http://www.w3.org/2001/XMLSchema" ?

Cette déclaration **associe le préfixe `xs`** à l'espace de nom du langage de schéma XML lui-même.

Cela permet d'utiliser les éléments et types du langage XSD avec le préfixe `xs:` :
- `xs:schema` - racine du schéma
- `xs:element` - déclaration d'élément
- `xs:complexType` - type complexe
- `xs:string`, `xs:decimal`, `xs:date` - types simples
- etc.

Sans cette déclaration, on ne pourrait pas utiliser les constructions du langage XSD.

## I.3 - Directives XSD

### Différences entre xs:sequence, xs:all et xs:choice

| Directive | Description | Ordre | Occurrence |
|-----------|-------------|-------|------------|
| **xs:sequence** | Les éléments doivent apparaître **dans l'ordre spécifié** | Obligatoire | Chaque élément peut avoir minOccurs/maxOccurs |
| **xs:all** | Les éléments peuvent apparaître **dans n'importe quel ordre** | Libre | Chaque élément peut apparaître **0 ou 1 fois** (maxOccurs=1) |
| **xs:choice** | **Un seul** élément parmi les choix proposés doit être présent | N/A | Un seul choix est sélectionné |

### Exemples

#### xs:sequence
```xml
<xs:sequence>
    <xs:element name="PmtId" type="Max35Text"/>
    <xs:element name="InstdAmt" .../>
    <xs:element name="DrctDbtTx" .../>
</xs:sequence>
```
→ Les éléments doivent apparaître exactement dans cet ordre : PmtId, puis InstdAmt, puis DrctDbtTx

#### xs:all
```xml
<xs:all>
    <xs:element name="Nom" type="xs:string"/>
    <xs:element name="Prenom" type="xs:string"/>
    <xs:element name="Age" type="xs:int"/>
</xs:all>
```
→ Les 3 éléments peuvent apparaître dans n'importe quel ordre, mais chacun 0 ou 1 fois maximum

#### xs:choice
```xml
<xs:choice>
    <xs:element name="IBAN" type="IBANType"/>
    <xs:element name="PrvtId" .../>
</xs:choice>
```
→ On doit choisir **soit** IBAN **soit** PrvtId, mais pas les deux

## II.6 - Différences entre DOM et SAX

### Mode de fonctionnement

**DOM (Document Object Model)** :
- Charge **tout le document XML en mémoire** sous forme d'arbre
- Permet la **navigation bidirectionnelle** (parent ↔ enfant)
- Permet la **modification** du document
- **Consommation mémoire élevée** (proportionnelle à la taille du document)
- **Plus lent** au chargement initial
- Idéal pour les **petits documents** ou quand on a besoin de **modifier** le XML

**SAX (Simple API for XML)** :
- Lecture **en flux** (stream) - événementielle
- Parcours **unidirectionnel** (du début à la fin)
- **Lecture seule** - pas de modification possible
- **Consommation mémoire faible** et constante
- **Plus rapide** car pas de construction d'arbre en mémoire
- Idéal pour les **gros documents** ou la **simple validation**

### Dans notre projet

Les deux approches utilisent la validation XSD, mais :

- **test_with_DOM()** : 
  1. Charge le XSD et crée un validateur
  2. Parse le XML complet en mémoire avec DocumentBuilder
  3. Valide l'arbre DOM obtenu

- **test_with_SAX()** :
  1. Charge le XSD et configure le SAXParser
  2. Parse le XML en mode streaming
  3. La validation se fait au fur et à mesure de la lecture

### Contenu de target/surefire-reports

Ce répertoire contient les résultats d'exécution des tests :

- **Fichiers .txt** : Résumé textuel de l'exécution de chaque classe de test
  - Nombre de tests exécutés
  - Temps d'exécution
  - Résultats (succès/échec)

- **Fichiers .xml** : Rapport détaillé au format XML
  - Utilisé par les outils d'intégration continue (CI/CD)
  - Contient toutes les métriques de tests
  - Peut être transformé en rapport HTML

Exemple de structure :
```
surefire-reports/
├── fr.univrouen.sepa26.AppTest.txt
├── fr.univrouen.sepa26.TestXML.txt
├── TEST-fr.univrouen.sepa26.AppTest.xml
└── TEST-fr.univrouen.sepa26.TestXML.xml
```

---

**Projet réalisé par** : [Votre nom]  
**Date** : 13 février 2026  
**M1 GIL - Université de Rouen**

