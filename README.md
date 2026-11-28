# Avent Sportif

Application Android hors ligne : du 1er au 24 décembre, un exercice différent
est proposé chaque jour, avec autant de répétitions que le numéro du jour.
La date et le fuseau horaire locaux du téléphone déterminent le défi affiché.
En dehors de cette période, l'application affiche un message ; les défis futurs
ne sont pas accessibles. Aucun compte, accès réseau ou collecte de données.

Les 24 exercices et leurs illustrations embarquées sont **provisoires** : l'annexe
de contenu validée mentionnée dans les spécifications n'était pas disponible.
Les descriptions précisent le décompte pour les exercices alternés et le gainage.

## Compilation

Prérequis : JDK 17, Gradle 8.9 et SDK Android avec la plateforme API 35.
Depuis la racine :

```sh
gradle testDebugUnitTest assembleDebug lintDebug
```

L'APK de débogage est produit dans `app/build/outputs/apk/debug/`.
L'application prend en charge Android 8.0 (API 26) et les versions ultérieures.
Les chaînes et les couleurs sont séparées du code pour faciliter la traduction
et le respect du thème système.

Les exigences fonctionnelles sont dans
[`docs/specifications-fonctionnelles.md`](docs/specifications-fonctionnelles.md).
