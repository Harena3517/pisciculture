# Système de Gestion de Pisciculture 🐟

Application Java pour gérer et suivre l'évolution d'une pisciculture.

## 📋 Prérequis

- Java 11 ou supérieur
- PostgreSQL 12 ou supérieur
- Maven 3.6 ou supérieur

## 🗄️ Configuration de la base de données

### 1. Créer la base de données

```bash
# Se connecter à PostgreSQL
psql -U postgres

# Créer la base de données
CREATE DATABASE bd_poisson;

# Se connecter à la base
\c bd_poisson

# Exécuter le script de création des tables
\i src/main/resources/schema.sql
```

### 2. Configurer la connexion

Modifiez le fichier `src/main/resources/database.properties` selon votre configuration :

```properties
db.url=jdbc:postgresql://localhost:5432/bd_poisson
db.username=postgres
db.password=votre_mot_de_passe
db.driver=org.postgresql.Driver
```

## 🏗️ Architecture du projet

```
src/main/java/com/pisciculture/
├── model/              # Classes de modèle (Race, Poisson, Aliment, etc.)
├── dao/                # Data Access Objects (accès base de données)
├── service/            # Logique métier
│   ├── CroissanceService.java        # Calcul évolution poissons
│   ├── RepartitionAlimentService.java # Répartition aliments
│   ├── PoissonService.java           # Gestion poissons
│   └── BilanService.java             # Calcul bénéfices
├── util/               # Classes utilitaires (connexion DB)
└── Main.java           # Point d'entrée application
```

## 🚀 Compilation et exécution

### Avec Maven

```bash
# Compiler le projet
mvn clean compile

# Exécuter l'application
mvn exec:java -Dexec.mainClass="com.pisciculture.Main"

# Créer un JAR exécutable
mvn clean package

# Exécuter le JAR
java -jar target/pisciculture-1.0-SNAPSHOT.jar
```

## 📊 Fonctionnalités

### 1. Calculer l'évolution d'un étang

Calcule l'augmentation de poids de tous les poissons d'un étang après distribution d'aliments.

**Logique de calcul :**
- Récupération des plats donnés à une date
- Calcul de l'apport total en protéines et glucides
- Répartition équitable entre poissons actifs (non max)
- Calcul de l'augmentation selon la formule :
  - Unités protéine = apport / besoin_proteine
  - Unités glucide = apport / besoin_glucide
  - Gain = (unités_P × augmentation/2) + (unités_G × augmentation/2)

### 2. Voir la situation d'un étang

Affiche l'état de tous les poissons d'un étang à une date donnée :
- Nom et race
- Poids initial et actuel
- Augmentation totale
- Poids maximum
- Pourcentage de progression
- Statut (actif/max atteint)

### 3. Calculer le bénéfice

Calcule le bénéfice financier à une date donnée :
- **Valeur des poissons** = Σ (prix_vente × poids_actuel)
- **Coût d'achat** = Σ (prix_achat × poids_initial)
- **Coût aliments** = Σ (prix_aliment × poids_donné)
- **Bénéfice** = Valeur - Coût achat - Coût aliments

### 4. Rapport complet

Génère un rapport détaillé avec :
- Liste des poissons et leur valeur
- Récapitulatif financier complet

## 📝 Exemple d'utilisation

### Données de test (déjà insérées par le script SQL)

- **Étang 1** : 10 poissons (Carpe) de 150g chacun
- **Aliment** : Carotte à 2000 Ar/kg (10% protéine, 10% glucide)
- **Plat donné** : 5000g de carotte le 02/02/2026

### Test automatique

```java
// Dans Main.java
public static void main(String[] args) {
    Main.testAvecDonneesExemple();
}
```

### Résultat attendu (exemple)

Pour chaque poisson de race Carpe (capacité +10g, besoin 2g P + 4g G) :

1. **Apport total** : 5000g carotte × 10% = 500g P et 500g G
2. **Par poisson** : 500g ÷ 10 = 50g P et 50g G
3. **Unités utilisables** :
   - Protéine : 50 ÷ 2 = 25 unités
   - Glucide : 50 ÷ 4 = 12 unités (reste 2g)
4. **Gain de poids** :
   - Gain P : 25 × 5 = 125g
   - Gain G : 12 × 5 = 60g
   - **Total : 185g**
5. **Poids final** : 150g + 185g = **335g**

## 🔧 Personnalisation

### Ajouter une nouvelle race

```sql
INSERT INTO t_race (nom, prix_vente, prix_achat, poid_max, 
                    capacite_augmentation, besoin_proteine, besoin_glucide) 
VALUES ('Saumon', 15000, 5000, 3000, 12, 3, 5);
```

### Ajouter un nouvel aliment

```sql
INSERT INTO t_aliment (nom, prix_achat, pourcent_apport_proteine, pourcent_apport_glucide) 
VALUES ('Maïs', 1500, 8, 12);
```

### Ajouter des poissons

```sql
INSERT INTO t_poisson (nom, id_race, poid_initial, id_etang, date_entree) 
VALUES ('P11', 1, 200, 1, '2026-02-01');
```

## 📚 Structure de la base de données

### Tables principales

- **t_race** : Espèces de poissons et leurs caractéristiques
- **t_poisson** : Poissons individuels dans les étangs
- **t_aliment** : Types d'aliments disponibles
- **t_plat** : Composition des plats (aliment + quantité)
- **t_plat_donne** : Historique des distributions
- **t_etang** : Étangs de la pisciculture
- **t_evolution_poids** : Historique des poids
- **t_reste_nutriment** : Nutriments non consommés

## 🐛 Dépannage

### Erreur de connexion à PostgreSQL

Vérifiez :
- PostgreSQL est démarré
- Les credentials dans `database.properties`
- Le port (par défaut 5432)

### Base de données introuvable

```bash
# Recréer la base
dropdb bd_poisson
createdb bd_poisson
psql -d bd_poisson -f src/main/resources/schema.sql
```

## 📄 Licence

Projet éducatif - Libre d'utilisation

## 👨‍💻 Auteur

Système de gestion de pisciculture développé avec Java, PostgreSQL et Maven.
