<div align="center">
  <h1>Songify</h1>
  <p>
    Eine kleine Musik App in Kotlin und Jetpack Compose.
    Gebaut fuer die Musik-App Aufgaben aus Woche 4.
  </p>
</div>

<hr>

<h2>Was fertig ist</h2>

<p>
  Die App ist jetzt mehr als nur eine Songliste.
  Es gibt mehrere Screens, Navigation, Suche, Player und einen Mini Player.
  Die UI reagiert auf helle und dunkle Darstellung.
</p>

<ul>
  <li>Songs haben ein eigenes Modell mit ID, Titel, Kuenstler, Album, Dauer, Genre und Cover</li>
  <li>Die Songdaten liegen gesammelt in einer <code>DataSource</code></li>
  <li>Das <code>MusicViewModel</code> stellt Songs per <code>StateFlow</code> bereit</li>
  <li>Die Songliste aktualisiert sich automatisch, wenn Songs geloescht werden</li>
  <li>Home Screen mit Listenansicht und Gridansicht</li>
  <li>Drei-Punkte-Menue pro Song mit Loeschen Aktion</li>
  <li>Profil Screen mit eigenem Bild, Statistiken und Genres</li>
  <li>Suchscreen mit Eingabefeld, Kategorien und Suchergebnissen</li>
  <li>Abspiel Screen mit Cover, Slider und Player Buttons</li>
  <li>Mini Player direkt ueber der Bottom Navigation</li>
  <li>Bottom Navigation fuer Home und Suche</li>
  <li>Typed Navigation mit serialisierbaren Routen</li>
  <li>Eigenes Theme fuer Light Mode und Dark Mode</li>
</ul>

<h2>Screens</h2>

<table>
  <tr>
    <th>Screen</th>
    <th>Beschreibung</th>
  </tr>
  <tr>
    <td><code>HomeScreen</code></td>
    <td>Startseite mit Songs, Listenansicht, Gridansicht, Profil Button und Mini Player</td>
  </tr>
  <tr>
    <td><code>ProfileScreen</code></td>
    <td>Profilansicht mit Zurueckbutton, Headerbild, Zahlen und Lieblingsgenres</td>
  </tr>
  <tr>
    <td><code>SearchScreen</code></td>
    <td>Suchseite mit Texteingabe, Kategorien und gefilterten Song Ergebnissen</td>
  </tr>
  <tr>
    <td><code>PlayScreen</code></td>
    <td>Fullscreen Player mit Dismiss Button, Cover, Songdaten, Slider und Player Controls</td>
  </tr>
</table>

<h2>Projektstruktur</h2>

<table>
  <tr>
    <th>Ordner</th>
    <th>Inhalt</th>
  </tr>
  <tr>
    <td><code>data</code></td>
    <td>Song Modell und feste Beispieldaten</td>
  </tr>
  <tr>
    <td><code>ui</code></td>
    <td>ViewModels fuer Songliste und Player</td>
  </tr>
  <tr>
    <td><code>ui/components</code></td>
    <td>Wiederverwendbare Composables wie Songliste, Song Grid und Mini Player</td>
  </tr>
  <tr>
    <td><code>ui/navigation</code></td>
    <td>AppStart, NavHost, Routen und Bottom Navigation</td>
  </tr>
  <tr>
    <td><code>ui/screens</code></td>
    <td>Profil, Suche und Player Screens</td>
  </tr>
  <tr>
    <td><code>ui/theme</code></td>
    <td>Farben, Theme und Dark Mode Anpassungen</td>
  </tr>
  <tr>
    <td><code>res/drawable</code></td>
    <td>Coverbilder und Profilbild</td>
  </tr>
</table>

<h2>Technik</h2>

<ul>
  <li>Kotlin</li>
  <li>Jetpack Compose</li>
  <li>Material 3</li>
  <li>ViewModel</li>
  <li>StateFlow</li>
  <li>Navigation Compose</li>
  <li>Kotlin Serialization</li>
  <li>LazyColumn</li>
  <li>LazyVerticalGrid</li>
</ul>

<h2>Starten</h2>

<p>
  Projekt in Android Studio oeffnen und mit Run starten.
  Falls Gradle ueber Terminal gestartet wird, am besten Java 21 benutzen.
</p>

<pre><code>JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home ./gradlew :app:installDebug</code></pre>

<h2>Status</h2>

<p>
  Projekt ist fertig fuer diese Woche.
  Die wichtigsten App Bereiche sind gebaut und miteinander verbunden.
</p>
