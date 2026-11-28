---

# Spécifications Fonctionnelles — Calendrier de l'Avent Sportif

**Application Android**
Version 1.0 — Document de référence fonctionnel

---

## 1. Présentation du projet

### 1.1 Contexte

L'application propose un **calendrier de l'avent sportif** : du **1er au 24 décembre**, chaque jour dévoile un défi sportif à réaliser. Le concept repose sur un principe simple : **le nombre de répétitions de l'exercice correspond au numéro du jour** (1er décembre = 1 répétition, 2 décembre = 2 répétitions, … 24 décembre = 24 répétitions).

### 1.2 Objectifs

- Encourager une activité physique quotidienne pendant la période de l'Avent.
- Offrir une expérience simple, ludique et immédiate : **une seule page, un défi par jour**.
- Proposer un exercice avec ses explications, illustré par une image ludique.

### 1.3 Périmètre

| Inclus | Exclus |
|---|---|
| Affichage du défi du jour (exercice + explications + image + nombre de répétitions) | Authentification / création de compte |
| Calcul automatique des répétitions selon le jour | Suivi des performances / statistiques |
| Génération des 24 défis sportifs | Notifications push |
| Navigation entre les jours ouverts | Paiement, achats intégrés |
| — | Réseaux sociaux, partage |

---

## 2. Utilisateurs

| Profil | Description | Droits |
|---|---|---|
| Utilisateur | Toute personne installant l'application | Accès complet à l'application, sans compte ni connexion |

Aucune authentification n'est requise : l'application est accessible dès son lancement.

---

## 3. Exigences fonctionnelles

### 3.1 EF-01 — Écran principal unique

L'application ne comporte qu'**une seule page principale**, affichée au lancement, qui présente le défi du jour.

**Informations affichées :**

1. **La date du jour** (ex. : « 8 décembre »).
2. **Le nombre de répétitions** du jour, mis en avant visuellement (ex. : « **8 répétitions** »).
3. **L'exercice à effectuer** : nom du défi (ex. : « Squats »).
4. **Les explications** : description de la manière de réaliser l'exercice correctement.
5. **Une image ludique** illustrant le défi ou l'exercice.

**Règles :**

- RG-01 : L'écran principal est l'écran par défaut au lancement de l'application.
- RG-02 : Les données affichées correspondent **toujours à la date du jour** du terminal (fuseau horaire local).

### 3.2 EF-02 — Génération du calendrier

L'application génère un calendrier de 24 jours, du **1er au 24 décembre**.

**Règles :**

- RG-03 : À chaque jour de décembre compris entre le 1 et le 24 correspond un défi unique.
- RG-04 : Le nombre de répétitions est **égal au numéro du jour** : 1er décembre → 1 répétition … 24 décembre → 24 répétitions.
- RG-05 : L'exercice du jour est déterminé de façon déterministe (une liste prédéfinie de 24 exercices, indexée par le jour).

### 3.3 EF-03 — Affichage hors période

- RG-06 : **Avant le 1er décembre** : l'écran indique que le calendrier n'est pas encore ouvert, avec un compte à rebours ou le message « Revenez le 1er décembre ».
- RG-07 : **Après le 24 décembre** : l'application propose de revisiter les 24 défis de l'édition écoulée, ou affiche un message « L'avent est terminé, à l'année prochaine ».

### 3.4 EF-04 — Consultation des jours précédents (option V1.1)

- Navigation possible vers les jours déjà ouverts (du 1er décembre à la date du jour).
- Les jours futurs restent **masqués** (l'utilisateur ne peut pas consulter un défi à l'avance).

---

## 4. Contenu : les 24 défis

Chaque jour est défini par : un **exercice**, une **image ludique**, et une **explication** du mouvement. Le nombre de répétitions s'ajuste automatiquement au jour.

| Jour | Répétitions | Exemple d'exercice |
|---|---|---|
| 1 déc. | 1 | Burpee |
| 2 déc. | 2 | Squat sauté |
| 3 déc. | 3 | Pompes |
| 4 déc. | 4 | Fentes alternées (par jambe) |
| 5 déc. | 5 | Gainage planche (durée en unités) |
| … | … | … |
| 24 déc. | 24 | Squats de fin d'année |

> La liste définitive des 24 exercices et des images associées est fournie en annexe du projet et validée avant le développement. Les exercices sont classés par difficulté croissante et sélectionnés pour être réalisables **sans matériel**, à domicile.

**Structure d'un défi :**

```
Défi
├── jour            : entier (1 à 24)
├── exercice        : chaîne (nom de l'exercice)
├── explications    : texte (description du mouvement, erreurs à éviter)
├── image           : ressource graphique ludique
└── répétitions     : entier = jour
```

---

## 5. Interface utilisateur

### 5.1 Maquette fonctionnelle de l'écran principal

```
┌─────────────────────────────────┐
│        🎄 Avent Sportif 🎄       │
│                                 │
│         8 décembre              │
│                                 │
│      ┌───────────────┐          │
│      │               │          │
│      │  Image ludique │          │
│      │   du défi      │          │
│      └───────────────┘          │
│                                 │
│       8 répétitions             │
│                                 │
│          Squats                 │
│                                 │
│  Tenez-vous debout, pieds       │
│  écartés à la largeur des       │
│  épaules. Descendez en          │
│  fléchissant les genoux,        │
│  dos droit, puis remontez.      │
│                                 │
└─────────────────────────────────┘
```

### 5.2 Règles d'affichage

- RG-08 : Le **nombre de répétitions** est l'élément le plus visible de l'écran.
- RG-09 : L'image est affichée en plein centre, au format paysage ou carré, optimisée pour mobile.
- RG-10 : L'interface est utilisable en mode portrait.
- RG-11 : L'interface est responsive sur tous les formats d'écran Android courants (téléphone et tablette).

---

## 6. Exigences non fonctionnelles

| Réf. | Exigence |
|---|---|
| ENF-01 | **Plateforme** : Android 8.0 (API 26) et supérieur. |
| ENF-02 | **Langue** : français (V1). Architecture prête pour l'internationalisation. |
| ENF-03 | **Performance** : écran principal affiché en moins de 2 secondes au démarrage à froid. |
| ENF-04 | **Hors ligne** : l'application fonctionne **entièrement hors ligne** (contenu embarqué, aucune API obligatoire). |
| ENF-05 | **Mode sombre** : respect du thème système (jour/nuit). |
| ENF-06 | **Accessibilité** : textes à taille ajustable, contrastes conformes WCAG AA, description des images pour lecteurs d'écran. |
| ENF-07 | **Données personnelles** : l'application ne collecte aucune donnée utilisateur. |
| ENF-08 | **Taille** : APK inférieur à 30 Mo (images optimisées). |

---

## 7. Cycle de vie et cas d'usage

### 7.1 Cas d'usage principal

```
Acteur : Utilisateur

1. L'utilisateur lance l'application.
2. Le système détermine la date du jour.
3. SI la date est entre le 1er et le 24 décembre :
     a. Le système sélectionne le défi correspondant au jour.
     b. Le système calcule le nombre de répétitions (= numéro du jour).
     c. Le système affiche : date, image, exercice, explications, répétitions.
   SINON :
     a. Le système affiche le message hors période (EF-03).
4. Fin.
```

### 7.2 Cas limites

| Cas | Comportement attendu |
|---|---|
| Lancement le 25 décembre ou après | Message de fin d'édition (RG-07) |
| Lancement avant le 1er décembre | Message « calendrier non ouvert » (RG-06) |
| Changement de date pendant que l'app est ouverte | Actualisation du défi au retour au premier plan |
| Changement de fuseau horaire | La date locale du terminal fait foi (RG-02) |

---

## 8. Critères d'acceptation

- [ ] L'application s'ouvre directement sur l'écran principal, **sans écran de connexion**.
- [ ] Le 1er décembre, l'écran affiche « 1 répétition » ; le 24 décembre, « 24 répétitions ».
- [ ] Chaque jour affiche un exercice différent avec son explication et son image.
- [ ] Aucun défi d'un jour futur n'est accessible avant sa date.
- [ ] L'application fonctionne sans connexion réseau.
- [ ] Aucune donnée personnelle n'est collectée.

---

## 9. Glossaire

| Terme | Définition |
|---|---|
| **Avent** | Période du 1er au 24 décembre précédant Noël. |
| **Défi** | Exercice sportif proposé pour un jour donné. |
| **Répétition** | Exécution complète d'un mouvement d'un exercice. |
| **Déterministe** | Le même jour affiche toujours le même exercice. |

---

*Fin du document — Spécifications fonctionnelles, Calendrier de l'Avent Sportif, V1.0*

---

Souhaitez-vous que j'adapte ce document (ajout de maquettes plus détaillées, liste complète des 24 exercices, version anglaise) ou que je le dépose dans un dépôt GitHub ?
