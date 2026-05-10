# Train Ticketing System - TrainHUB

Acesta este proiectul meu pentru aplicația de gestionare a biletelor de tren, dezvoltat ca soluție tehnică pentru procesul de selecție Siemens. M-am concentrat pe o arhitectură curată și o experiență de utilizare modernă.

---

## Cuprins

1. [Logică și Implementare](#logică-și-implementare)
2. [Funcționalități Principale](#funcționalități-principale)
3. [QA și Testare](#qa-și-testare)
4. [Stack Tehnologic](#stack-tehnologic)
5. [Instalare și Rulare](#instalare-și-rulare)
6. [Exemple de Input/Output](#exemple-de-inputoutput)

---

## Logică și Implementare

Cea mai mare provocare tehnică a fost algoritmul de **Search**, pe care l-am împărțit în două straturi:

* **Direct Routes:** O interogare simplă în baza de date pentru trenurile care circulă între stațiile A și B pe aceeași rută.
* **Connecting Journeys (Changeover):** Am implementat o logică de tip "Pathfinding" care identifică o stație comună între două rute diferite. Sistemul calculează automat unde trebuie să schimbe călătorul trenul pentru a ajunge la destinație (ex: transfer în Brașov).

---

## Funcționalități Principale

### User Interface

* **Timeline Vizual:** Pentru rutele cu transfer, am construit un timeline CSS care marchează clar punctul de schimbare.
* **Sistem de Rezervări:** Include protecție la **Overbooking**. Sistemul validează locurile disponibile înainte de a confirma tranzacția.

### Admin Panel

* **Fleet Management:** Adăugare de trenuri noi folosind un selector de rute predefinite pentru a preveni erorile de input manual.
* **Delay Alerts:** Posibilitatea de a marca un tren ca fiind întârziat, declanșând automat notificări prin e-mail către toți pasagerii care au bilete pe acel tren.

### Notificări

* **Mailtrap Integration:** Confirmări de rezervare și alerte de întârziere trimise în timp real prin protocolul SMTP.

---

## QA și Testare

Calitatea codului a fost validată prin două tipuri de teste automate folosind JUnit 5:

* **Unit Tests (Mockito):** Verifică `BookingService` izolat (folosind Mock-uri pentru baze de date), asigurându-se că logica de rezervare și validările de locuri funcționează corect.
* **Integration Tests:** Verifică fluxul complet de căutare rute direct în baza de date SQLite pentru a valida algoritmul de changeover.

```bash
# Comandă pentru rularea suitei de teste
./gradlew test
```

---

## Stack Tehnologic

| Tehnologie | Utilizare |
|------------|-----------|
| Java 17 | Limbaj de programare principal |
| Spring Boot 3.2.5 | Framework Backend și Dependency Injection |
| SQLite | Bază de date locală (file-based) |
| Thymeleaf | Engine pentru randarea paginilor HTML |
| Bootstrap 5 | Styling, Grid System și Dark Mode |
| JUnit 5 & Mockito | Framework-uri pentru testare unitară și integrare |

---

## Instalare și Rulare

### Clonează repository-ul:

```bash
git clone https://github.com/username/train-ticketing-app.git
```

## Notificări (Mailtrap Setup)

Sistemul folosește **Mailtrap** ca server SMTP pentru a simula trimiterea de e-mailuri într-un mediu sigur. 

### De ce Mailtrap?
Pentru a rula proiectul, nu este nevoie de o adresă de e-mail reală (care ar putea fi blocată sau marcată ca spam). Mailtrap interceptează toate mail-urile trimise de aplicație și le afișează într-un dashboard online.

### Pași pentru configurare:
1. Creați un cont gratuit pe [mailtrap.io](https://mailtrap.io/).
2. Mergeți la **Sandbox** -> **Projects** -> **My project** -> **My Sandbox** -> **Crendetials**.
3. Din **Credentials** copiați credențialele **user** și **password** și lipiți-le în `src/main/resources/application.properties`:

```properties
spring.mail.host=sandbox.smtp.mailtrap.io
spring.mail.port=2525
spring.mail.username=codul_tau_aici
spring.mail.password=parola_ta_aici

### Rulare aplicație:

```bash
./gradlew bootRun
```

### Accesare:

* **Interfață Client:** http://localhost:8080
* **Panou Admin:** http://localhost:8080/admin/dashboard

---

## Exemple de Input/Output

### 1. Căutare Tren (Transfer)

**Input:** From: Ploiesti, To: Sinaia.

**Output:** Sistemul afișează itinerariul complet: Ploiesti -> Brasov (R-NORTH) urmat de transfer la Brasov -> Sinaia (R-NORTH).

### 2. Rezervare Locuri

**Input:** Email: passenger@test.com, Locuri: 3.

**Output:** reserved_seats crește în DB, iar utilizatorul primește confirmarea pe e-mail.

<img width="1920" height="879" alt="image" src="https://github.com/user-attachments/assets/b459d69b-7cbc-437a-baba-4d54b79ef11e" />

<img width="1920" height="890" alt="image" src="https://github.com/user-attachments/assets/76a275c1-783a-4842-9ee9-32c93eb94bd3" />

<img width="1920" height="885" alt="image" src="https://github.com/user-attachments/assets/e0420d9e-a851-46dc-8650-7ae1d43e2bea" />

