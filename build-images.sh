#!/bin/bash
set -e

export APP_VERSION=$(date +%Y%m%d-%H%M)
echo "🚀 [CI Local] Nouvelle version détectée : $APP_VERSION"
echo "APP_VERSION=$APP_VERSION" > .env

echo "☕ [1/2] Compilation de tous les projets Java avec Maven..."
# On compile les 4 projets en local sur ton Mac d'un seul coup
mvn -f ./eureka/pom.xml clean package -DskipTests
mvn -f ./gateway/pom.xml clean package -DskipTests
mvn -f ./service-demande-cb/pom.xml clean package -DskipTests
mvn -f ./service-generate-cb/pom.xml clean package -DskipTests

echo "🐳 [2/2] Création des images Docker..."
docker build -t ufo-registry/eureka:$APP_VERSION ./eureka
docker build -t ufo-registry/gateway:$APP_VERSION ./gateway
docker build -t ufo-registry/service-demande-cb:$APP_VERSION ./service-demande-cb
docker build -t ufo-registry/service-generate-cb:$APP_VERSION ./service-generate-cb

echo "✅ [CI Local] Toutes les images ont été créées avec succès !"