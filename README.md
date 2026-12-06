# ManaForge

Advertentievrije Magic: The Gathering companion voor Android.

## Status
Fase 1 — projectbasis en designfundament. Dit is een vroege ontwikkelbasis, geen releaseklare app.

## Technologie
- Kotlin
- Jetpack Compose + Material 3
- MVVM / repository-architectuur (wordt gefaseerd ingericht)
- Room voor lokale opslag
- CameraX voor live camera
- ML Kit OCR en beeldmatching als scannerbouwstenen
- Scryfall voor kaartmetadata, onder voorbehoud van API-voorwaarden

## Principes
- Geen advertentie-SDK's of advertenties.
- Counterfuncties moeten offline werken.
- Geen verplichte accountregistratie voor kernfuncties.
- Geen officiële Wizards of the Coast-branding of onrechtmatig hergebruik van kaartafbeeldingen.
- Onzekere scans worden niet als zekere matches gepresenteerd.
- Prijzen tonen altijd bron en laatste update.

## Openen
Open de map in Android Studio (JDK 17 vereist) en synchroniseer Gradle.

## Fasen
1. Projectbasis en designfundament
2. Life counter
3. Commander Pro
4. Live scanner
5. Kaartgegevens en prijzen
6. Collectiebeheer
7. Deck builder
8. Extra spelfuncties
9. Statistieken en toernooimodus
10. Testen en optimaliseren
11. Google Play-release
