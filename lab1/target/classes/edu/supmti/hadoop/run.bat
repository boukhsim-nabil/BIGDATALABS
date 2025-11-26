@echo off
echo 🔨 Compilation du projet Lab1...
echo 📍 Chemin actuel: %CD%

:: Vérifier que pom.xml existe
if not exist "pom.xml" (
    echo ❌ Fichier pom.xml introuvable!
    echo 📁 Contenu du dossier:
    dir
    pause
    exit /b 1
)

:: Compiler avec le chemin absolu
docker run -it --rm -v "%CD%:/app" -w /app maven:3.8.1-openjdk-8 mvn clean package

if exist "target\hadoop-app.jar" (
    echo ✅ Compilation réussie!
    echo 📦 Copie du JAR vers le conteneur...
    docker cp target/hadoop-app.jar hadoop-master:/root/
    echo 🚀 Execution du programme...
    docker exec -it hadoop-master java -jar /root/hadoop-app.jar
) else (
    echo ❌ Erreur lors de la compilation
    echo 📋 Détails du dossier target:
    if exist target dir target
    pause
)