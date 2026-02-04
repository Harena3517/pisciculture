# 📊 Calcul du Bénéfice - Explications Détaillées

## Formule Générale

```
Bénéfice = Valeur de vente - Coût d'achat - Coût aliments
```

## ⚠️ Point Important : Prix par Kilogramme

Les prix dans la base de données sont **par kilogramme (kg)**, donc 1000 grammes.

## 📐 Exemple Complet

### Données de base

**10 poissons (race Carpe)**
- Prix d'achat: **3 000 Ar/kg**
- Prix de vente: **12 000 Ar/kg**
- Poids initial par poisson: 150g
- Poids total initial: 10 × 150g = **1 500g = 1,5 kg**

### Étape 1: Achat des poissons

```
Coût d'achat = Poids total initial (en kg) × Prix d'achat (Ar/kg)
Coût d'achat = 1,5 kg × 3 000 Ar/kg
Coût d'achat = 4 500 Ar
```

**Votre exemple** (avec 20kg total):
```
Coût d'achat = 20 kg × 3 000 Ar/kg = 60 000 Ar ✓
```

### Étape 2: Alimentation

Supposons qu'on donne des aliments qui coûtent **40 000 Ar** au total.

```
Coût aliments = 40 000 Ar ✓
```

### Étape 3: Croissance

Les poissons grandissent grâce à l'alimentation.

Dans l'exemple:
- Poids initial total: 1,5 kg
- Poids final total: 50 kg (après croissance)

### Étape 4: Vente

```
Valeur de vente = Poids final (en kg) × Prix de vente (Ar/kg)
Valeur de vente = 50 kg × 12 000 Ar/kg
Valeur de vente = 600 000 Ar
```

**Votre exemple** (avec prix de vente 30 000 Ar/kg):
```
Valeur de vente = 50 kg × 30 000 Ar/kg = 1 500 000 Ar ✓
```

### Étape 5: Bénéfice Final

**Avec prix Carpe (12 000 Ar/kg):**
```
Bénéfice = 600 000 - 4 500 - 40 000
Bénéfice = 555 500 Ar
```

**Avec votre exemple (prix 30 000 Ar/kg):**
```
Bénéfice = 1 500 000 - 60 000 - 40 000
Bénéfice = 1 400 000 Ar ✓
```

## 🔍 Détail du Code

### Dans BilanService.java

```java
public double calculerCoutAchatPoissons(LocalDate date) throws SQLException {
    double coutTotal = 0;
    List<Poisson> poissons = poissonDAO.findByDateEntreeAvant(date);
    
    for (Poisson poisson : poissons) {
        // IMPORTANT: Prix par kg, poids en grammes
        // Formule: (prix_achat / 1000) × poids_grammes
        // OU: prix_achat × (poids_grammes / 1000)
        
        double coutPoisson = (poisson.getRace().getPrixAchat() / 1000.0) * poisson.getPoidInitial();
        coutTotal += coutPoisson;
    }
    
    return coutTotal;
}
```

**Exemple de calcul dans le code:**
- Prix achat: 3 000 Ar/kg
- Poids initial: 150g
- Calcul: (3000 / 1000) × 150 = 3 × 150 = **450 Ar** par poisson
- Pour 10 poissons: 450 × 10 = **4 500 Ar**

### Calcul de la valeur de vente

```java
public double calculerValeurPoissons(LocalDate date) throws SQLException {
    double valeurTotale = 0;
    List<Poisson> poissons = poissonDAO.findByDateEntreeAvant(date);
    
    for (Poisson poisson : poissons) {
        double poidsActuel = poissonService.getPoidsActuelPoisson(poisson.getId(), date);
        
        // Valeur = (prix_vente / 1000) × poids_actuel
        double valeurPoisson = (poisson.getRace().getPrixVente() / 1000.0) * poidsActuel;
        valeurTotale += valeurPoisson;
    }
    
    return valeurTotale;
}
```

**Exemple:**
- Prix vente: 12 000 Ar/kg
- Poids final: 5 000g (5 kg) pour un poisson
- Calcul: (12000 / 1000) × 5000 = 12 × 5000 = **60 000 Ar**

### Calcul du coût des aliments

```java
public double calculerCoutAliments(LocalDate date) throws SQLException {
    double coutTotal = 0;
    
    String sql = "SELECT p.poids, a.prix_achat " +
                 "FROM t_plat p " +
                 "INNER JOIN t_plat_donne pd ON p.id = pd.id_plat " +
                 "INNER JOIN t_aliment a ON p.id_aliment = a.id " +
                 "WHERE pd.date_donne <= ?";
    
    // Pour chaque plat donné
    while (rs.next()) {
        double poids = rs.getDouble("poids");
        double prixAchat = rs.getDouble("prix_achat");
        
        // Coût = (prix_achat / 1000) × poids
        double coutPlat = (prixAchat / 1000.0) * poids;
        coutTotal += coutPlat;
    }
    
    return coutTotal;
}
```

**Exemple:**
- Aliment: Carotte à 2 000 Ar/kg
- Quantité donnée: 5 000g
- Calcul: (2000 / 1000) × 5000 = 2 × 5000 = **10 000 Ar**

## 💡 Récapitulatif de la Conversion

| Unité | Conversion | Exemple |
|-------|-----------|---------|
| Prix | **Ar/kg** | 3 000 Ar/kg |
| Poids | **grammes (g)** | 150g |
| Calcul | **(prix/1000) × poids** | (3000/1000) × 150 = 450 Ar |

**OU équivalent:**
| Calcul alternatif | **prix × (poids/1000)** | 3000 × (150/1000) = 450 Ar |

## 📋 Tableau Complet de l'Exemple

| Élément | Quantité | Prix unitaire | Calcul | Total |
|---------|----------|---------------|--------|-------|
| **ACHAT** ||||
| 10 poissons | 1 500g total | 3 000 Ar/kg | 1,5 × 3000 | **4 500 Ar** |
| **ALIMENTATION** ||||
| Carottes | 5 000g | 2 000 Ar/kg | 5 × 2000 | **10 000 Ar** |
| Autres aliments | - | - | - | **30 000 Ar** |
| **Sous-total coûts** |||| **44 500 Ar** |
| **VENTE** ||||
| 10 poissons | 5 000g total | 12 000 Ar/kg | 5 × 12000 | **60 000 Ar** |
| **BÉNÉFICE** ||||
| Vente - Coûts |||| **15 500 Ar** |

## 🎯 Points Clés à Retenir

1. ✅ Les prix sont **par kilogramme**
2. ✅ Les poids sont en **grammes**
3. ✅ Il faut **diviser par 1000** pour convertir
4. ✅ Le bénéfice = Vente - Achat - Aliments
5. ✅ Les restes de nutriments sont comptabilisés

## 🔄 Gestion des Restes

Les restes de nutriments (protéines et glucides non consommés) sont:
1. **Stockés** dans `t_reste_nutriment`
2. **Réutilisés** lors de la prochaine distribution
3. **Recalculés** après chaque distribution

Cela permet d'éviter le gaspillage d'aliments !

## 📝 Formules Finales

```
Coût achat poissons = Σ [(prix_achat_race ÷ 1000) × poids_initial]

Coût aliments = Σ [(prix_achat_aliment ÷ 1000) × poids_donné]

Valeur poissons = Σ [(prix_vente_race ÷ 1000) × poids_actuel]

BÉNÉFICE = Valeur poissons - Coût achat poissons - Coût aliments
```

Ces formules sont **exactement** ce qui est implémenté dans le code !
