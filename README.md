JWT Decode - JavaFX minimal (Maven)

But du projet
- Montrer, de façon simple et pédagogique, comment décoder en Java le contenu d’un token JWT (header et payload) encodé en Base64URL, sans dépendance externe dédiée JWT.
- L’application N’INFIRME PAS la signature et ne vérifie aucune revendication (exp, aud, iss…). Elle sert uniquement à visualiser le contenu d’un JWT.

Ce que fait l’application
- Affiche une fenêtre avec un TextArea et un bouton « Décoder ».
- Vous collez un token JWT au format header.payload.signature, puis cliquez sur « Décoder ».
- Le header et le payload sont décodés (Base64URL) et affichés de manière lisible (petit "pretty print" JSON maison). La signature est affichée telle quelle.

Prérequis
- JDK 17 (recommandé) configuré dans JAVA_HOME
- Maven 3.8+

Lancer l'application
- mvn -q clean javafx:run

Comment tester rapidement
1) Lancez l’application (voir ci-dessus ou section « Lancer depuis l’IDE »).
2) Ouvrez le fichier token_examples.txt à la racine du projet et copiez le token d’exemple fourni.
3) Collez le token dans la zone de texte de l’application.
4) Cliquez sur « Décoder » :
   - La zone affichera « Header: » suivi du JSON décodé du header.
   - Puis « Payload: » suivi du JSON décodé du payload.
   - Et, si présent, « Signature (base64url): » contenant la partie signature telle quelle.

Remarques pour les tests
- Un JWT expiré (exp passé) se décode tout de même : le décodage n’est pas une validation.
- Si votre texte ne contient pas au moins deux parties séparées par des points (header.payload), l’app signalera un format invalide.
- Vous pouvez tester avec n’importe quel JWT (HS256/RS256, etc.) : seule la structure et l’encodage Base64URL des deux premières parties sont utilisés pour l’affichage.

Lancer depuis l'IDE
- IntelliJ IDEA (recommandé) :
  - Ouvrez le dossier du projet. IntelliJ va importer le projet Maven automatiquement.
  - Utilisez la configuration partagée « Run Main (JWT Decode) » (dossier .run). Elle exécute la classe Launcher qui démarre correctement JavaFX.
  - À défaut, exécutez la classe src/main/java/com/example/jwtdecode/Launcher.java (et non directement Main).
  - Assurez-vous que le JDK du projet est bien en version 17 (ou 21). Évitez les JDK EA (ex. 26-ea) pour JavaFX.
- VS Code / Eclipse :
  - Importez le projet Maven, puis exécutez la classe com.example.jwtdecode.Main. Si besoin, utilisez l’alternative Maven: « mvn javafx:run ».

Structure
- src/main/java/com/example/jwtdecode/Main.java : point d'entrée JavaFX, UI et décodage
- pom.xml : dépendances JavaFX et plugin javafx-maven-plugin
- token_examples.txt : un token JWT d’exemple à copier-coller pour vos tests

Notes
- Le décodage n'effectue aucune validation de signature. C'est un simple affichage du contenu.
- Le formatage JSON est volontairement simple pour rester sans dépendances supplémentaires.
 - Si l’exécution directe de Main échoue à cause de JavaFX dans votre IDE, exécutez via Maven (« mvn javafx:run ») ou vérifiez que les dépendances Maven sont bien résolues et que le JDK 17 est sélectionné.

Dépannage
- Erreur « JavaFX runtime components are missing » au lancement depuis l’IDE :
  - Lancez la classe Launcher (com.example.jwtdecode.Launcher) plutôt que Main. Certains IDE posent problème quand la classe main étend Application.
  - Sélectionnez un JDK stable (17 ou 21) pour la configuration d’exécution. Les builds EA (ex. 26-ea) peuvent provoquer cette erreur.
  - N’ajoutez PAS de paramètre VM « --add-modules=javafx.controls » si vous lancez depuis l’IDE sans module-path explicite. L’application fonctionne sur le classpath via les dépendances Maven.
  - Alternative fiable: « mvn -q clean javafx:run ».

- Erreur « Module javafx.controls not found » :
  - Retirez le paramètre VM « --add-modules=javafx.controls » de la configuration Run (ou fournissez un --module-path correct vers les libs JavaFX). La configuration partagée n’utilise pas de modules pour éviter ce problème.