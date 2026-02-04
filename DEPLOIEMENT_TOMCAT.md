# 🚀 Déploiement de l'Application Pisciculture sur Tomcat

## 📋 Prérequis

1. **Apache Tomcat** (version 9 ou supérieure)
2. **Java 11** ou supérieur
3. Le code source de l'application

## 🔧 Étapes de Déploiement

### 1. Compilation du Projet

```bash
cd d:/F/pisciculture/pisciculture
mvn clean compile
```

### 2. Création du WAR Manuel

Si Maven ne crée pas le WAR automatiquement, suivez ces étapes :

#### Option A : Création du WAR avec jar
```bash
# Créer le répertoire temporaire
mkdir target\pisciculture
mkdir target\pisciculture\WEB-INF
mkdir target\pisciculture\WEB-INF\classes

# Copier les fichiers webapp
xcopy src\main\webapp\* target\pisciculture\ /E /Y

# Copier les classes compilées
xcopy target\classes\* target\pisciculture\WEB-INF\classes\ /E /Y

# Créer le WAR
cd target
jar -cfM pisciculture.war -C pisciculture .
cd ..
```

#### Option B : Structure manuelle
1. Créez un dossier `pisciculture` dans `target/`
2. Copiez tout le contenu de `src/main/webapp/` dans `target/pisciculture/`
3. Copiez le contenu de `target/classes/` dans `target/pisciculture/WEB-INF/classes/`
4. Utilisez WinRAR ou 7-Zip pour créer `pisciculture.war`

### 3. Déploiement sur Tomcat

1. **Téléchargez et installez Apache Tomcat**
   - URL : https://tomcat.apache.org/download-90.cgi
   - Extraire dans `C:\tomcat\` par exemple

2. **Copiez le WAR dans Tomcat**
   ```bash
   copy target\pisciculture.war C:\tomcat\webapps\
   ```

3. **Démarrez Tomcat**
   ```bash
   cd C:\tomcat\bin
   startup.bat
   ```

4. **Vérifiez le déploiement**
   - Ouvrez : http://localhost:8080/
   - Vous devriez voir "pisciculture" dans la liste des applications

## 🌐 Accès à l'Application

Une fois Tomcat démarré, accédez à :

- **Page d'accueil** : http://localhost:8080/pisciculture/
- **Distribution des plats** : http://localhost:8080/pisciculture/distribution
- **Consultation des bénéfices** : http://localhost:8080/pisciculture/benefice
- **Situation des poissons** : http://localhost:8080/pisciculture/situation

## 🐟 Fonctionnalités

### 1. Distribution des Plats
- Sélectionnez la date de distribution
- Choisissez l'étang
- Cochez les plats à distribuer
- Spécifiez les quantités (en grammes)
- Validation automatique des quantités

### 2. Consultation des Bénéfices
- Sélectionnez une date d'analyse
- Visualisez :
  - Valeur totale des poissons
  - Coût d'achat des poissons
  - Coût des aliments
  - Bénéfice net
  - Rentabilité en pourcentage

### 3. Situation des Poissons
- Sélectionnez un étang
- Consultez l'évolution du poids des poissons
- Filtrez par nom de poisson
- Visualisez les tendances de croissance

## 🔍 Dépannage

### Problèmes courants :

1. **Erreur 404 - Application non trouvée**
   - Vérifiez que le WAR est bien dans `webapps/`
   - Redémarrez Tomcat

2. **Erreur 500 - Erreur interne**
   - Vérifiez les logs Tomcat dans `logs/catalina.out`
   - Assurez-vous que la base de données PostgreSQL est accessible

3. **Problème de connexion BDD**
   - Vérifiez le fichier `DatabaseConnection.java`
   - Assurez-vous que PostgreSQL est démarré
   - Vérifiez les identifiants de connexion

## 📝 Configuration Base de Données

L'application utilise PostgreSQL. Assurez-vous que :

1. PostgreSQL est installé et démarré
2. La base de données `pisciculture` existe
3. Les tables sont créées (voir scripts SQL dans les ressources)
4. L'utilisateur a les droits nécessaires

## 🎯 Test de l'Application

1. Accédez à la page d'accueil
2. Testez chaque fonctionnalité :
   - Distribution d'un plat
   - Calcul des bénéfices
   - Consultation de la situation

## 📞 Support

En cas de problème :
1. Vérifiez les logs Tomcat
2. Vérifiez la compilation Maven
3. Assurez-vous que Java 11 est bien utilisé
4. Contactez le support technique

---

**🎉 Votre application de gestion piscicole est prête !**
