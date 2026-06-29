<div align="center">
  <h1>Musik App</h1>
  <p>
    Eine kleine Android Musik App für Woche 4.
    Die App zeigt Songs als Liste und als Gitter.
  </p>
</div>

<hr>

<h2>Was die App kann</h2>

<ul>
  <li>Songs mit Titel, Künstler, Album, Dauer, Genre und Cover speichern</li>
  <li>Songs über ein ViewModel bereitstellen</li>
  <li>Songliste mit <code>StateFlow</code> automatisch aktualisieren</li>
  <li>Songs in einer Listenansicht anzeigen</li>
  <li>Songs in einer Gridansicht anzeigen</li>
  <li>Zwischen Liste und Gitter wechseln</li>
  <li>Songs über ein Drei-Punkte-Menü löschen</li>
</ul>

<h2>Projektstruktur</h2>

<table>
  <tr>
    <th>Ordner</th>
    <th>Inhalt</th>
  </tr>
  <tr>
    <td><code>data</code></td>
    <td>Song Modell und feste Song Daten</td>
  </tr>
  <tr>
    <td><code>ui</code></td>
    <td>ViewModel für UI Daten und Logik</td>
  </tr>
  <tr>
    <td><code>ui/components</code></td>
    <td>Composable Bausteine für Liste, Grid und Song Einträge</td>
  </tr>
  <tr>
    <td><code>res/drawable</code></td>
    <td>Cover Bilder für Songs</td>
  </tr>
</table>

<h2>Technik</h2>

<ul>
  <li>Kotlin</li>
  <li>Jetpack Compose</li>
  <li>Material 3</li>
  <li>ViewModel</li>
  <li>StateFlow</li>
  <li>LazyColumn</li>
  <li>LazyVerticalGrid</li>
</ul>

<h2>Aktueller Stand</h2>

<p>
  Die App startet direkt auf der Startseite.
  Dort sieht man alle Songs.
  Oben kann zwischen Liste und Gitter gewechselt werden.
  Jeder Song hat ein Menü mit der Aktion <strong>Löschen</strong>.
</p>

<h2>Starten</h2>

<pre><code>./gradlew :app:installDebug</code></pre>

<p>
  Oder Projekt in Android Studio öffnen und auf Run drücken.
</p>

<h2>Hinweis</h2>

<p>
  Das Projekt ist bewusst einfach gehalten.
  Der Fokus liegt auf sauberer Trennung zwischen UI und Logik.
</p>
