<div align="center">

# 🛠️ paperutils

**Eine leichtgewichtige Utility-Bibliothek für Minecraft Paper/Spigot Plugins**

[![Version](https://img.shields.io/badge/Version-1.2.0-blue.svg?style=for-the-badge)]()
[![Platform](https://img.shields.io/badge/Platform-Paper%20%7C%20Spigot-orange.svg?style=for-the-badge)]()
[![Java](https://img.shields.io/badge/Java-17%2B-red.svg?style=for-the-badge)]()

</div>

---

## ✨ Features & Module

`paperutils` bündelt die wichtigsten Hilfsklassen für die tägliche Plugin-Entwicklung in einer einzigen, schlanken `.jar`-Datei (`dev.wap.utils`).

| Paket | Klasse(n) | Beschreibung |
| :--- | :--- | :--- |
| **`block`** | `BlockRegion` | Definiert 3D-Bereiche aus Blöcken (z. B. für Zonen-Checks & Iterationen). |
| **`configuration`** | `PaperFile`, `LocationUtil` | Einfaches YAML-Handling & Serialisierung von `Location`-Objekten. |
| **`item`** | `ItemBuilder` | Schnelles Erstellen von `ItemStack`-Objekten per Builder-Pattern. |
| **`library`** | `PaperLibraryLoader` | Dynamisches Nachladen von Dependencies zur Laufzeit. |
| **`math`** | `MyNumberUtils` | Statische Hilfsmethoden für Zahlen, Validierungen & Formatierungen. |
| **`player`** | `UUIDFetcher` | Abfragen von Spieler-UUIDs (z. B. über die Mojang-API). |
| **`scoreboard`** | `PlayerScoreboard`, `PlayerList` | Verwaltung von flackerfreien Scoreboards und der Tabliste. |
| **`sql`** | `MySQL`, `HikariUtils` | Performante Datenbankanbindung mit **HikariCP** Connection-Pooling. |

---

## 🚀 Installation

Implementiere die Utils über das [Nexus-Repository](https://repo.prankgo.de/#browse/browse:prankgo-releases:dev%2Fwap%2Fpaperutils).

<details>
<summary><b>Gradle (Kotlin DSL)</b></summary>

```kotlin
dependencies {
    implementation("dev.wap:paperutils:1.2.0")
}
```
</details>

<details>
<summary><b>Gradle (Groovy)</b></summary>

```groovy
dependencies {
    implementation 'dev.wap:paperutils:1.2.0'
}
```
</details>

<details>
<summary><b>Maven</b></summary>

```xml
<dependency>
    <groupId>dev.wap</groupId>
    <artifactId>paperutils</artifactId>
    <version>1.2.0</version>
</dependency>
```
</details>

---

## 📖 Quick-Reference (Wiki)

> **Hinweis:** Diese Dokumentation wurde teils mit KI generiert, deshalb können die exakten Methodennamen und Parameter abweichen.

### 🧱 Blöcke & Regionen
* **`BlockRegion`** – Speichert zwei Eckpunkte und ermöglicht Abfragen, ob sich ein Block oder Spieler innerhalb dieser Region befindet.

### ⚙️ Konfiguration
* **`PaperFile`** – Erstellt, lädt und speichert `.yml`-Dateien ohne großen Boilerplate-Code.
* **`LocationUtil`** – Wandelt Bukkit/Paper `Location`-Objekte sauber in Strings um (und umgekehrt), ideal für Datenbanken und Configs.

### ⚔️ Items
* **`ItemBuilder`** – Baut komplexe `ItemStack`-Objekte in einer einzigen Code-Kette:
  ```java
  // Beispiel-Struktur
  ItemStack sword = new ItemBuilder(Material.DIAMOND_SWORD)
      // .setName("§bSchwert")
      // .addEnchant(...)
      .build();
  ```

### 📚 Bibliotheken & Mathe
* **`PaperLibraryLoader`** – Lädt externe Maven-Dependencies über [Maven Central](https://repo.maven.apache.org/maven2/) zur Startzeit in den Classpath.

    1. In `src/main/resources/paper-plugin.yml` eintragen (siehe [Paper Docs](https://docs.papermc.io/paper/dev/getting-started/paper-plugins#loaders)):
       ```yaml
       loader: dev.wap.utils.library.PaperLibraryLoader
       ```
    2. `libraries.yml` (in `src/main/resources/` oder im Plugin-Datenordner) anlegen:
       ```yaml
       libraries:
         - com.zaxxer:HikariCP:5.1.0
         - com.mysql:mysql-connector-j:8.4.0
       ```
  *(Wird beim ersten Start automatisch ins Datenverzeichnis kopiert; ohne Datei wird eine leere `libraries.yml` erstellt.)* zu laden (hält die eigene Plugin-JAR klein).
* **`MyNumberUtils`** – Prüft Strings auf gültige Zahlen, formatiert Werte oder generiert Zufallszahlen.

### 👤 Spieler & UI
* **`UUIDFetcher`** – Löst Spielernamen in UUIDs auf (und umgekehrt).
* **`PlayerScoreboard`** – Verwaltet das Sidebar-Scoreboard eines Spielers.
* **`PlayerList`** – Steuert Header, Footer und Darstellung der Tabliste.

### 🗄️ Datenbank (SQL)
* **`HikariUtils`** – Erstellt und konfiguriert einen **HikariCP** Connection-Pool.
* **`MySQL`** – Verwaltet die Verbindung und stellt Methoden für SQL-Abfragen (`SELECT`, `UPDATE`, `INSERT`) bereit.

---

<div align="center">
  <sub>Entwickelt von <b>dev.wap</b> • Version 1.2.0</sub>
</div>