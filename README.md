# Arcade Vault - Backend REST (Spring Boot 3 + Java 21)

Backend REST per l'applicazione **Arcade Vault / Nexus Guild** (Frontend Angular).

---

## 🚀 Funzionalità e Architettura

- **Spring Boot 3.3.5 & Java 21**
- **Spring Data JPA** per la persistenza su database relazionale.
- **Lombok** per la riduzione del boilerplate.
- **H2 Database (In-Memory)**: configurato di default per avvio istantaneo e zero-configuration con console web su `http://localhost:8080/h2-console`.
- **Compatibilità MySQL / JawsDB**: pronto per collegarsi al database MySQL semplicemente abilitando le proprietà nel file `application.properties`.
- **CORS abilitato**: configurato su `CorsConfig` per consentire chiamate da `http://localhost:4200` (Angular).
- **DataInitializer automatico**: al primo avvio popola automaticamente:
  - 11 Missioni epiche con tutti i dettagli e ricompense.
  - 10+ Cacciatori nell'Albo e 3 cacciatori arruolati.
  - Il Party iniziale *"I Lupi della Notte"*.
  - I Comandanti della roccaforte (*Valerius* e *Kaelen*).

---

## 🛠 Come Avviare il Progetto

### 1. Avviare il Backend (Spring Boot)

Da terminale all'interno della cartella `arcade-vault-backend`:
```powershell
mvn spring-boot:run
```
L'API sarà disponibile all'indirizzo: `http://localhost:8080`  
Console H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:arcadedb`, utente: `sa`, password vuota).

### 2. Avviare il Frontend (Angular)

Da terminale all'interno della cartella `angular-arcade-vault`:
```powershell
npm start
```
L'interfaccia utente sarà accessibile su `http://localhost:4200`.

---

## 📡 Endpoint REST Disponibili

### Missioni (`/api/missioni`)
- `GET /api/missioni`: Elenco completo di tutte le missioni.
- `GET /api/missioni/{id}`: Dettaglio di una missione per ID.
- `POST /api/missioni`: Crea e pubblica un nuovo contratto di caccia.
- `PUT /api/missioni/{id}`: Aggiorna un contratto esistente.
- `PATCH /api/missioni/{id}/toggle-completata`: Inverte lo stato completata / attiva.
- `PATCH /api/missioni/{id}/assegna`: Assegna una squadra (Party o cacciatori singoli).
- `PATCH /api/missioni/{id}/rilascia`: Rilascia l'incarico togliendo la squadra assegnata.
- `DELETE /api/missioni/{id}`: Elimina la missione dal registro.

### Cacciatori (`/api/cacciatori`)
- `GET /api/cacciatori`: Elenco di tutti i cacciatori registrati.
- `GET /api/cacciatori?arruolato=true`: Elenco cacciatori già arruolati nella gilda.
- `GET /api/cacciatori?arruolato=false`: Elenco cacciatori disponibili nell'Albo.
- `POST /api/cacciatori`: Registra un nuovo mercenario esterno.
- `PATCH /api/cacciatori/{id}/arruola`: Arruola un mercenario nei ranghi.
- `PATCH /api/cacciatori/{id}/congeda`: Congeda con onore un cacciatore.
- `DELETE /api/cacciatori/{id}`: Rimuove un cacciatore dall'Albo.

### Party (`/api/parties`)
- `GET /api/parties`: Elenco di tutti i party fondati.
- `POST /api/parties`: Fonda un nuovo party con i membri selezionati.
- `DELETE /api/parties/{id}`: Scioglie il party.

### Comandanti (`/api/comandanti`)
- `GET /api/comandanti`: Elenco dei comandanti autorizzati al Bastione.
- `POST /api/comandanti`: Registra un nuovo ufficiale comandante.
