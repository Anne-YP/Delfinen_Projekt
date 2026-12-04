# Delfinen Projekt
Eksamensprojekt på 1. semester af Datamatikeruddannelsen på EK.

### Creators
| Fornavn | GitHub |
| --- | --- |
| Anne | Anne-YP |
| Ida | idabloust |
| Nikita | NikitaM2527 |

### Link til repository og board
Link to repository:

https://github.com/Anne-YP/Delfinen_Projekt.git

Link to board:

https://github.com/users/Anne-YP/projects/1/views/1

## User Stories - Funktionelle krav og ikke-funktionelle krav
| ID   | Titel                                              | Type       | Krav                                                                                                                                                                                                                                   | Status  |
|------|----------------------------------------------------|------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------|
| US1  | Formand - Opret medlem                             | Funktionel | Formanden kan oprette et medlem med navn, fødselsdato og aktivitetsform: aktivt eller passivt medlemskab, og for aktive medlemmer motionist eller konkurrencesvømmer.                                                                  | Færdig  |
| US2  | Formand - Tildel medlemsnummer automatisk          | Funktionel | Systemet giver hvert nyt medlem et unikt medlemsnummer.                                                                                                                                                                                | Færdig  |
| US3  | Formand - Se medlemsoversigt                       | Funktionel | Formanden kan se en liste over alle medlemmer med medlemsnummer, navn, alder, junior/senior og aktivitetsform (passiv, motionist eller konkurrencesvømmer).                                                                            | Færdig  |
| US4  | Formand - Opret konkurrencesvømmer med discipliner | Funktionel | Når formanden opretter en konkurrencesvømmer, vælges én eller flere af de fire discipliner. Man kan ikke oprette en konkurrencesvømmer uden disciplin.                                                                                 | Færdig  |
| US5  | Kasserer - Se et medlems kontingent                | Funktionel | Kassereren kan se hvert medlems årlige kontingent, beregnet efter reglerne ovenfor.                                                                                                                                                    | Færdig  |
| US6  | Kasserer - Se forventet samlet kontingentindtægt   | Funktionel | Kassereren kan se den forventede samlede kontingentindtægt.                                                                                                                                                                            | Færdig  |
| US7  | Kasserer - Registrer en betaling                   | Funktionel | Kassereren kan registrere, at et medlem har betalt årets kontingent.                                                                                                                                                                   | Færdig  |
| US8  | Kasserer - Se restanceliste                        | Funktionel | Kassereren kan se en liste over medlemmer i restance med medlemsnummer, navn og det beløb, de skylder.                                                                                                                                 | Færdig  |
| US9  | Træner - Se holdoversigt                           | Funktionel | Træneren kan se juniorholdet og seniorholdet hver for sig: hvilke konkurrencesvømmere der er på holdet, og hvilke discipliner de er aktive i.                                                                                          | Færdig  |
| US10 | Træner - Registrer en træningstid                  | Funktionel | Træneren kan registrere en træningstid for en konkurrencesvømmer i en disciplin med dato. Er tiden bedre end svømmerens hidtil bedste i disciplinen, bliver den ny bedste tid. Ellers beholdes den gamle, og træneren får det at vide. | Færdig  |
| US11 | Træner - Registrer et stævneresultat               | Funktionel | Træneren kan registrere et stævneresultat for en konkurrencesvømmer: stævnets navn, dato, disciplin, placering og tid.                                                                                                                 | Færdig  |
| US12 | Træner - Oversigt over træningsresultater          | Funktionel | Træneren kan se én konkurrencesvømmers resultater: bedste træningstid (med dato) i hver disciplin og alle stævneresultater.                                                                                                            | Færdig  |
| US13 | Træner - Top 5 oversigt for hver svømmedisciplin   | Funktionel | Træneren kan vælge en disciplin og se top 5 for juniorer og top 5 for seniorer, med navn, tid og dato.                                                                                                                                 | Mangler |
| US14 | Alle data gemmes                                   | Technical  | Alle data (medlemmer, betalinger og resultater) gemmes i tekstfiler og indlæses, når programmet starter. Lukker man programmet og starter det igen, er intet gået tabt.                                                                | Delvist |
| US15 | Automatiske tests                                  | Technical  | Der er automatiske tests af programmets logik, så man hurtigt kan se, om en ændring har ødelagt noget. (Færdige tests: Member, MemberAdministration)                                                                                   | Delvist |
| US16 | Lag i koden                                        | Technical  | Som udvikler vil jeg have koden delt i packages efter lag, så det er tydeligt, hvilke klasser der hører til brugerfladen, domænet og data – og så en ny udvikler hurtigt kan finde rundt.                                              | Færdig  |


## User Stories - Udvidelser
| ID   | Titel                                                                                                                | Type       | Krav                                                                                                                                    | Status  |
|------|----------------------------------------------------------------------------------------------------------------------|------------|-----------------------------------------------------------------------------------------------------------------------------------------|---------|
| U1   | Formand - Rediger medlem                                                                                             | Funktionel | Formanden kan rette et medlems oplysninger, fx skifte mellem aktiv og passiv, motionist og konkurrencesvømmer, eller ændre discipliner. | Færdig  |
| U2   | Formand - Udmeld medlem                                                                                              | Funktionel | Formanden kan melde et medlem ud.                                                                                                       | Færdig  |
| U8   | Bruger - Vælg brugerrolle                                                                                            | Funktionel | Brugeren vælger rolle ved opstart og ser kun sin egen menu.                                                                             | Færdig  |
| U8.5 | Brugerrolle - Undermenuer (én pr. brugerrolle)                                                                       | Funktionel | Hver brugerrolle har en unik menu med kun de funktioner hver enkelte brugerrolle har adgang til.                                        | Færdig  |
| U9   | Kasserer  - Se detaljer for medlemmer i restance samt samlet indbetalte beløb og samlet manglende indbetalingsbeløb. | Funktionel | Kassereren kan se, hvor meget der er indbetalt indtil nu, og hvor meget der mangler.                                                    | Mangler |

## Sådan køres programmet
Projektet kræver Java 21 eller nyere.

Programmet startes fra klassens Main.java

### Fra IntelliJ
1. Åbn projektet i IntelliJ.
2. Kontrollér, at projektets JDK er sat til JDK 21.
3. Åbn Main.java.
4. Kør programmets main()-metode ved at trykke på den grønne Run-knap.