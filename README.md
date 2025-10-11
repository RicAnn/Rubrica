# 📖 Rubrica - Java Console Contact Manager

[![CI/CD Pipeline](https://github.com/RicAnn/Rubrica/actions/workflows/ci-cd.yml/badge.svg)](https://github.com/RicAnn/Rubrica/actions/workflows/ci-cd.yml)
[![Docker Image](https://img.shields.io/docker/image-size/ricann/rubrica/latest)](https://hub.docker.com/r/ricann/rubrica)
[![Java Version](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/projects/jdk/21/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

Una semplice ma potente applicazione Java console per la gestione di una rubrica telefonica. 
Sviluppata con architettura Object-Oriented e best practices per la sicurezza e il deployment.

## ✨ Caratteristiche

- 📋 **Gestione Completa Contatti**: Aggiungi, visualizza, cerca e rimuovi contatti
- 🔍 **Ricerca Avanzata**: Cerca per nome, cognome o numero di telefono
- 💾 **Persistenza Dati**: I contatti vengono salvati automaticamente
- 🏗️ **Architettura MVC**: Separazione chiara tra Model, View e Controller
- 🐳 **Docker Ready**: Containerizzazione completa per deployment
- 🔐 **Sicurezza**: Best practices di sicurezza implementate
- 🚀 **CI/CD**: Pipeline automatizzata con GitHub Actions

## 🏗️ Architettura

```
src/
├── App.java       # Controller principale e UI
├── Contatto.java  # Modello dati per singolo contatto
└── Rubrica.java   # Business logic e gestione collezione
```

### Modello Dati
- **Contatto**: Nome, Cognome, Telefono, Indirizzo
- **Rubrica**: Collezione di contatti con operazioni CRUD

## 🚀 Quick Start

### Prerequisiti
- Java 21+ installato
- Docker (opzionale, per containerizzazione)

### Esecuzione Locale

```bash
# Clona il repository
git clone https://github.com/RicAnn/Rubrica.git
cd Rubrica

# Compila l'applicazione
mkdir bin
javac -d bin src/*.java

# Crea il JAR
jar cfm Rubrica.jar MANIFEST.MF -C bin .

# Esegui l'applicazione
java -jar Rubrica.jar
```

### Esecuzione con Docker

⚠️ **IMPORTANTE**: Questa è un'applicazione **interattiva** che richiede input da tastiera.
È **OBBLIGATORIO** usare le opzioni `-it` con Docker.

```bash
# Build dell'immagine
docker build -t rubrica:latest .

# ✅ CORRETTO: Esegui con modalità interattiva (OBBLIGATORIO)
docker run -it --rm rubrica:latest

# ❌ SBAGLIATO: Senza -it l'app si bloccherà
docker run rubrica:latest

# Con docker-compose (già configurato correttamente)
docker-compose up
```

**Spiegazione opzioni Docker:**
- `-i` = Interactive (mantiene STDIN aperto per input)
- `-t` = pseudo-TTY (emula un terminale)  
- `--rm` = Rimuove container automaticamente alla fine

## 🎯 Utilizzo

L'applicazione presenta un menu interattivo:

```
=== RUBRICA TELEFONICA ===
1. Aggiungi contatto
2. Visualizza tutti i contatti
3. Cerca contatto
4. Rimuovi contatto
5. Esci
```

### Esempi di Utilizzo

1. **Aggiungere un contatto**:
   - Seleziona opzione 1
   - Inserisci nome, cognome, telefono e indirizzo

2. **Cercare un contatto**:
   - Seleziona opzione 3
   - Inserisci termine di ricerca (cerca in nome, cognome o telefono)

3. **Rimuovere un contatto**:
   - Seleziona opzione 4
   - Inserisci il numero del contatto da rimuovere

## 🐳 Docker

### Build Multi-stage
Il Dockerfile utilizza Eclipse Temurin per massima sicurezza:

```dockerfile
FROM eclipse-temurin:21-jdk-jammy
# Build process con utente non-root
# Health checks implementati
```

### Configurazione Produzione
```bash
# Deployment con docker-compose
docker-compose -f docker-compose.yml up -d

# Monitoraggio logs
docker-compose logs -f rubrica
```

## 🔧 Sviluppo

### Setup Ambiente
```bash
# Installa dipendenze di sviluppo
sudo apt-get update
sudo apt-get install openjdk-21-jdk

# Setup VS Code
code . # Aprire il progetto in VS Code
```

### Build e Test
```bash
# Compile
javac -d bin src/*.java

# Test
java -cp bin App

# Package
jar cfm Rubrica.jar MANIFEST.MF -C bin .
```

## 🚦 CI/CD Pipeline

La pipeline GitHub Actions include:

- ✅ **Test**: Compilazione e test su Java 11, 17, 21
- 🔐 **Security**: CodeQL analysis e Trivy scanning
- 🐳 **Docker**: Build multi-platform e push automatico
- 📦 **Release**: Gestione automatica delle release

### Branch Strategy
- `main`: Produzione (deployment automatico)
- `develop`: Sviluppo (test automatici)
- `feature/*`: Nuove funzionalità

## 📁 Struttura Progetto

```
Rubrica/
├── .github/
│   ├── workflows/ci-cd.yml    # Pipeline CI/CD
│   └── dependabot.yml         # Aggiornamenti automatici
├── src/
│   ├── App.java              # Entry point
│   ├── Contatto.java         # Modello dati
│   └── Rubrica.java          # Business logic
├── Dockerfile                # Containerizzazione
├── docker-compose.yml        # Orchestrazione
├── MANIFEST.MF              # JAR manifest
├── .gitignore               # Git ignore rules
└── README.md                # Documentazione
```

## 🔐 Sicurezza

- **Non-root Docker user**: Esecuzione sicura in container
- **Input validation**: Validazione di tutti gli input utente
- **CodeQL Analysis**: Analisi statica del codice
- **Trivy Scanning**: Scansione vulnerabilità Docker
- **Dependabot**: Aggiornamenti automatici dipendenze

## 📈 Roadmap

- [ ] Interfaccia web con Spring Boot
- [ ] Database persistence (PostgreSQL)
- [ ] API REST
- [ ] Autenticazione utenti
- [ ] Import/Export CSV
- [ ] Backup automatico
- [ ] Interfaccia mobile

## 🤝 Contribuire

1. Fork del progetto
2. Crea feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit delle modifiche (`git commit -m 'Add AmazingFeature'`)
4. Push al branch (`git push origin feature/AmazingFeature`)
5. Apri una Pull Request

## 📄 Licenza

Distribuito sotto licenza MIT. Vedi `LICENSE` per maggiori informazioni.

## 👨‍💻 Autore

**RicAnn**
- GitHub: [@RicAnn](https://github.com/RicAnn)

## 🙏 Ringraziamenti

- Oracle per Java
- Eclipse Foundation per Temurin
- Docker per la containerizzazione
- GitHub per CI/CD