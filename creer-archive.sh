#!/bin/bash

# Script de création de l'archive à rendre pour le TP2
# Université de Rouen - M1 GIL - Langage Web 2

echo "📦 Création de l'archive sepa26-tp2 pour le rendu..."

# Nom de l'archive
ARCHIVE_NAME="sepa26-tp2"
DATE=$(date +%Y%m%d)

# Se placer dans le répertoire du projet
cd /home/souleyman/eclipse-workspace/sepa26

# Créer un répertoire temporaire pour l'archive
mkdir -p /tmp/${ARCHIVE_NAME}

# Copier les fichiers requis
echo "📋 Copie des fichiers..."

# Configuration Maven
cp pom.xml /tmp/${ARCHIVE_NAME}/

# Schéma XSD
mkdir -p /tmp/${ARCHIVE_NAME}/src/main/resources
cp src/main/resources/sepa26.tp1.xsd /tmp/${ARCHIVE_NAME}/src/main/resources/

# Documents XML de test
mkdir -p /tmp/${ARCHIVE_NAME}/src/test/resources
cp src/test/resources/sepa26.tp1.xml /tmp/${ARCHIVE_NAME}/src/test/resources/
cp src/test/resources/sepa26.tp2a.xml /tmp/${ARCHIVE_NAME}/src/test/resources/
cp src/test/resources/sepa26.tp2b.xml /tmp/${ARCHIVE_NAME}/src/test/resources/
cp src/test/resources/sepa26.tp2c.xml /tmp/${ARCHIVE_NAME}/src/test/resources/
cp src/test/resources/sepa26.tp2d.xml /tmp/${ARCHIVE_NAME}/src/test/resources/

# Code Java
mkdir -p /tmp/${ARCHIVE_NAME}/src/main/java/fr/univrouen/sepa26
cp src/main/java/fr/univrouen/sepa26/*.java /tmp/${ARCHIVE_NAME}/src/main/java/fr/univrouen/sepa26/
cp src/main/java/module-info.java /tmp/${ARCHIVE_NAME}/src/main/java/

mkdir -p /tmp/${ARCHIVE_NAME}/src/test/java/fr/univrouen/sepa26
cp src/test/java/fr/univrouen/sepa26/*.java /tmp/${ARCHIVE_NAME}/src/test/java/fr/univrouen/sepa26/

# Documentation
cp README.md /tmp/${ARCHIVE_NAME}/
cp REPONSES_TP2.md /tmp/${ARCHIVE_NAME}/
cp RESUME_TP2.md /tmp/${ARCHIVE_NAME}/

# Créer l'archive ZIP
echo "🗜️  Création de l'archive ZIP..."
cd /tmp
zip -r ${ARCHIVE_NAME}-${DATE}.zip ${ARCHIVE_NAME}/

# Copier l'archive dans le répertoire du projet
cp ${ARCHIVE_NAME}-${DATE}.zip /home/souleyman/eclipse-workspace/sepa26/

# Créer aussi une version tar.gz
echo "🗜️  Création de l'archive TAR.GZ..."
tar -czf ${ARCHIVE_NAME}-${DATE}.tar.gz ${ARCHIVE_NAME}/
cp ${ARCHIVE_NAME}-${DATE}.tar.gz /home/souleyman/eclipse-workspace/sepa26/

# Nettoyage
rm -rf /tmp/${ARCHIVE_NAME}

echo ""
echo "✅ Archives créées avec succès !"
echo ""
echo "📦 Fichiers disponibles :"
echo "   - sepa26-tp2-${DATE}.zip"
echo "   - sepa26-tp2-${DATE}.tar.gz"
echo ""
echo "📍 Emplacement : /home/souleyman/eclipse-workspace/sepa26/"
echo ""
echo "📋 Contenu de l'archive :"
cd /home/souleyman/eclipse-workspace/sepa26
unzip -l ${ARCHIVE_NAME}-${DATE}.zip | head -30
echo ""
echo "🎯 Prêt à déposer sur UniversiTice !"

