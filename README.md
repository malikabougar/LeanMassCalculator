# LeanMass — Calculateur de Masse Maigre (LBM)

Application Android native permettant de calculer la **Lean Body Mass (LBM)** — la masse maigre corporelle — à partir du poids, de la taille et du genre de l'utilisateur, avec gestion de comptes et historique des calculs.

---

## Fonctionnalités

- **Inscription / Connexion** sécurisée avec mot de passe hashé (SHA-256)
- **Calcul du LBM** selon la formule de Boer
- **Résultat interprété** : satisfaisant ✅ ou à surveiller ⚠️
- **Historique** des calculs enregistrés par utilisateur
- **Suppression** d'un calcul depuis l'historique
- **Session persistante** : l'utilisateur reste connecté entre les lancements
- **Déconnexion** manuelle

---

## Formule utilisée — Boer

| Genre | Formule |
|-------|---------|
| Homme | `LBM = (0.407 × Poids) + (0.267 × Taille) − 19.2` |
| Femme | `LBM = (0.252 × Poids) + (0.473 × Taille) − 48.3` |

> Poids en **kg**, Taille en **cm**

### Normes indicatives
- Homme : LBM ≥ **38 kg**
- Femme : LBM ≥ **24 kg**

---

## Architecture du projet

```
app/src/main/java/com/example/leanmasscalculator_v1/
│
├── activities/
│   ├── SplashActivity.kt       # Écran de démarrage (redirige selon session)
│   ├── LoginActivity.kt        # Connexion
│   ├── RegisterActivity.kt     # Inscription
│   ├── CalculatorActivity.kt   # Calcul du LBM
│   └── HistoryActivity.kt      # Historique des calculs
│
├── adapters/
│   └── CalculationAdapter.kt   # RecyclerView adapter pour l'historique
│
├── database/
│   └── DatabaseHelper.kt       # SQLite (users + calculations)
│
├── models/
│   ├── User.kt                 # Modèle utilisateur
│   └── Calculation.kt          # Modèle calcul
│
└── utils/
    ├── HashUtils.kt            # SHA-256 pour les mots de passe
    └── LBMCalculator.kt        # Formule de Boer
```

---

## Stack technique

| Composant | Technologie |
|-----------|-------------|
| Langage | Kotlin |
| UI | XML Layouts + ViewBinding |
| Base de données | SQLite (SQLiteOpenHelper) |
| Design | Material Components |
| Navigation | Intents entre Activities |
| Build | Gradle (AGP 9.2.1) |
| Min SDK | API 24 (Android 7.0) |
| Target SDK | API 35 (Android 15) |

---

## Installation

### Prérequis
- Android Studio Hedgehog ou plus récent
- JDK 11+
- Android SDK API 35

### Étapes

1. Cloner ou extraire le projet
2. Ouvrir le dossier `LeanMassCalculator_v1` dans Android Studio
3. Laisser Gradle synchroniser les dépendances
4. Lancer sur un émulateur ou un appareil physique (API 24+)

### APK debug (après build)
```
app/build/outputs/apk/debug/app-debug.apk
```

---

## Sécurité

- Les mots de passe ne sont **jamais stockés en clair** — ils sont hashés en SHA-256 avant insertion en base
- Chaque utilisateur ne voit que **ses propres calculs**
- La session est stockée dans `SharedPreferences` et effacée à la déconnexion

---

## Auteur

Projet Android développé en Kotlin avec SQLite, ViewBinding et Material Design.
