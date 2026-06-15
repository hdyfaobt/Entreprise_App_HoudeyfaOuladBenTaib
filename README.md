# Enterprise Apps Houdeyfa.OuladBenTaib

| | |
|---|---|
| **Auteur** | Houdeyfa Oulad Ben Taib |
| **Opleiding** | Erasmushogeschool Brussel |
| **Vak** | Enterprise Apps |
| **Academiejaar** | 2025–2026 |

Werkend prototype van de vernieuwde website voor een Anderlechtse NGO ("We Are 1070 vzw") die zich inzet voor gemeenschapsbouwen en hulp aan mensen die het minder breed hebben.


## Gebruikte YOUTUBE tutorials

https://youtu.be/M2U4_t_PSRM?si=Y296s30ZlJwfgfQS
https://youtu.be/slTUtTSwRKU?si=4ECSWS2h7eDvb990 
https://youtu.be/1993zSY5UBI?si=McysCNMdkjb741ns  

## Gebruik van AI 

Tijdens dit project werd **Claude AI** gebruikt voor:

- uitleg krijgen bij foutmeldingen
- hulp bij de layout van de pagina's (Tailwind CSS klassen)
- commentaar toevoegen doorheen de code zodat de structuur en de werking van elk onderdeel duidelijk blijven.
- schrijven van README voor de layout
- stappenplan voor installatie


### Vereisten

- Java 17 of hoger (JDK)
- Geen aparte Maven-installatie nodig (Maven wrapper zit in het project)

### Stappen

1. Clone de repository en open de map:
   ```bash
   git clone https://github.com/hdyfaobt/Entreprise_App_HoudeyfaOuladBenTaib.git
   cd Entreprise_App_HoudeyfaOuladBenTaib
   ```
   
2. Maak een gratis account op https://mailtrap.io, ga naar *Email Testing > Inboxes > SMTP Settings* en vul je eigen credentials in in `src/main/resources/application.properties`:
   ```properties
   spring.mail.username=JOUW_MAILTRAP_USERNAME
   spring.mail.password=JOUW_MAILTRAP_PASSWORD
   ```
4. Start de applicatie:
   ```bash
   ./mvnw spring-boot:run        # macOS / Linux
   mvnw.cmd spring-boot:run      # Windows
   ```
   Of open het project in IntelliJ IDEA / VS Code en run `EntrepriseAppHoudeyfaOuladBenTaibApplication`.
5. Wacht tot je in de console `Tomcat started on port 8080` ziet en surf naar **http://localhost:8080**

### Extra

- H2-console (database bekijken): http://localhost:8080/h2-console — JDBC URL `jdbc:h2:mem:ngodb`, user `sa`, geen wachtwoord
- De database is in-memory: bij elke herstart wordt ze opnieuw aangemaakt en gevuld met voorbeelddata
- Verstuurde contactberichten verschijnen in je Mailtrap-inbox (er worden geen echte mails verzonden)
- Probleem "Port 8080 already in use"? Stop de vorige instantie van de app en start opnieuw
