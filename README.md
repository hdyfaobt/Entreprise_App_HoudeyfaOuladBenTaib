# Enterprise Apps Houdeyfa.OuladBenTaib

| | |
|---|---|
| **Auteur** | Houdeyfa Oulad Ben Taib |
| **Opleiding** | Erasmushogeschool Brussel |
| **Vak** | Enterprise Apps |
| **Academiejaar** | 2025–2026 |

Werkend prototype van de vernieuwde website voor een Anderlechtse NGO ("Samen Anderlecht vzw") die zich inzet voor gemeenschapsbouwen en hulp aan mensen die het minder breed hebben.

## Overzicht van de applicatie

| Pagina | URL | Beschrijving |
|---|---|---|
| Index | `/` | Tabel met de 10 laatste evenementen (titel + organisatie), kolom met link naar details, knop naar New |
| New | `/events/new` | Formulier om een nieuw evenement toe te voegen, met validatie (alle velden verplicht, geldig e-mailadres) |
| Details | `/events/{id}` | Alle details van een specifiek evenement (niet in de navigatie, bereikbaar via de tabel) |
| About | `/about` | Algemene info over de NGO: adres (campus Kaai), contactgegevens en omschrijving (lorem ipsum) |
| Contact | `/contact` | Contactformulier dat een e-mail naar de administrators verstuurt via Mailtrap |

### Schema / architectuur

```
Browser
   |
   v
Controllers (Spring MVC)
   EventController  -> index, new (GET/POST), details
   PageController   -> about
   ContactController-> contact (GET/POST) -> MailService -> Mailtrap (SMTP)
   |
   v
Repositories (Spring Data JPA)
   EventRepository, LocationRepository
   |
   v
H2 in-memory database
   Event (tijdstip, titel, omschrijving, organisatie, mail contactpersoon, location_id)
   Location (id, naam, adres, capaciteit)        [Event N --> 1 Location]
```

Bij het opstarten vult `DataSeeder` de database met enkele locaties en voorbeeldevenementen.

## Gebruikte frameworks en externe libraries

- **Spring Boot 4.1.0** (Maven)
  - `spring-boot-starter-webmvc` – Spring MVC webapplicatie
  - `spring-boot-starter-thymeleaf` – Thymeleaf templates
  - `spring-boot-starter-data-jpa` – JPA / Hibernate
  - `spring-boot-starter-validation` – Bean Validation (Jakarta Validation)
  - `spring-boot-starter-mail` – e-mails versturen (JavaMailSender)
- **H2 Database** – in-memory database voor het prototype
- **Tailwind CSS** – via CDN (`https://cdn.tailwindcss.com`) voor de layout
- **Mailtrap** – fictieve SMTP-server voor het contactformulier (sandbox.smtp.mailtrap.io)

## Gebruikte tutorials en documentatie

- Spring Boot referentiedocumentatie: https://docs.spring.io/spring-boot/index.html
- Spring guide "Serving Web Content with Spring MVC": https://spring.io/guides/gs/serving-web-content
- Spring guide "Accessing Data with JPA": https://spring.io/guides/gs/accessing-data-jpa
- Spring guide "Validating Form Input": https://spring.io/guides/gs/validating-form-input
- Thymeleaf documentatie ("Using Thymeleaf"): https://www.thymeleaf.org/doc/tutorials/3.1/usingthymeleaf.html
- Baeldung "Spring Email": https://www.baeldung.com/spring-email
- Mailtrap documentatie (SMTP setup): https://help.mailtrap.io/article/12-getting-started-guide
- Tailwind CSS documentatie: https://tailwindcss.com/docs
- H2 Database documentatie: https://www.h2database.com/html/main.html

## Gebruik van AI (geschiedenis chats)

Tijdens dit project werd **Claude AI** gebruikt voor:

- uitleg krijgen bij foutmeldingen (o.a. een Thymeleaf `TemplateProcessingException` doordat de fragmentnaam `head` botste met de HTML-tag `<head>`);
- hulp bij de layout van de pagina's (Tailwind CSS klassen en gedeelde fragments voor menu en footer);
- commentaar toevoegen doorheen de code zodat de structuur en de werking van elk onderdeel duidelijk blijven.

## Manual: project uitvoeren

### Vereisten

- Java 17 of hoger (JDK)
- Geen aparte Maven-installatie nodig (Maven wrapper zit in het project)

### Stappen

1. Clone de repository en open de map:
   ```bash
   git clone https://github.com/hdyfaobt/Entreprise_App_HoudeyfaOuladBenTaib.git
   cd Entreprise_App_HoudeyfaOuladBenTaib
   ```
2. (Optioneel, enkel voor het contactformulier) Maak een gratis account op https://mailtrap.io, ga naar *Email Testing > Inboxes > SMTP Settings* en vul je eigen credentials in in `src/main/resources/application.properties`:
   ```properties
   spring.mail.username=JOUW_MAILTRAP_USERNAME
   spring.mail.password=JOUW_MAILTRAP_PASSWORD
   ```
3. Start de applicatie:
   ```bash
   ./mvnw spring-boot:run        # macOS / Linux
   mvnw.cmd spring-boot:run      # Windows
   ```
   Of open het project in IntelliJ IDEA / VS Code en run `EntrepriseAppHoudeyfaOuladBenTaibApplication`.
4. Wacht tot je in de console `Tomcat started on port 8080` ziet en surf naar **http://localhost:8080**

### Extra

- H2-console (database bekijken): http://localhost:8080/h2-console — JDBC URL `jdbc:h2:mem:ngodb`, user `sa`, geen wachtwoord
- De database is in-memory: bij elke herstart wordt ze opnieuw aangemaakt en gevuld met voorbeelddata
- Verstuurde contactberichten verschijnen in je Mailtrap-inbox (er worden geen echte mails verzonden)
- Probleem "Port 8080 already in use"? Stop de vorige instantie van de app en start opnieuw
