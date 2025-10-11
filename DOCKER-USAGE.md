# 🐳 Docker Usage Examples for Rubrica

## ⚠️ IMPORTANTE: Applicazione Interattiva

Questa applicazione Java è **interattiva** e richiede input da tastiera. 
È **OBBLIGATORIO** usare le opzioni `-it` con Docker.

## 🚀 Esempi di Utilizzo

### 1. Esecuzione Standard (CONSIGLIATO)
```bash
# Esegui l'applicazione in modalità interattiva
docker run -it --rm rubrica:latest

# Spiegazione flag:
# -i = interactive (mantiene STDIN aperto)
# -t = pseudo-TTY (emula un terminale)
# --rm = rimuove container alla fine
```

### 2. Esecuzione con Nome Container
```bash
# Con nome personalizzato per il container
docker run -it --rm --name my-rubrica rubrica:latest
```

### 3. Con Docker Compose
```bash
# Avvia con docker-compose (già configurato con stdin_open e tty)
docker-compose up

# Per fermare:
docker-compose down
```

### 4. Esecuzione in Background (NON CONSIGLIATO)
```bash
# ❌ QUESTO NON FUNZIONERÀ correttamente
docker run -d rubrica:latest

# ❌ L'app si bloccherà in attesa di input che non può ricevere
```

### 5. Debug e Troubleshooting
```bash
# Accedi al container per debug
docker run -it --rm rubrica:latest /bin/bash

# Verifica che Java sia installato
docker run --rm rubrica:latest java -version

# Controlla i file dell'applicazione
docker run --rm rubrica:latest ls -la /app
```

## 🔧 Configurazioni Avanzate

### Con Volume per Persistenza Dati
```bash
# Crea volume per salvare i dati
docker volume create rubrica-data

# Esegui con volume montato
docker run -it --rm \
  --name rubrica \
  -v rubrica-data:/app/data \
  rubrica:latest
```

### Con Limitazioni Risorse
```bash
# Limita memoria e CPU
docker run -it --rm \
  --memory=256m \
  --cpus=0.5 \
  rubrica:latest
```

### Network Personalizzato
```bash
# Crea network
docker network create rubrica-net

# Esegui nel network
docker run -it --rm \
  --network rubrica-net \
  --name rubrica \
  rubrica:latest
```

## 🚨 Errori Comuni

### Problema: Applicazione si blocca
```bash
# ❌ SBAGLIATO - senza -it
docker run rubrica:latest

# ✅ CORRETTO - con -it
docker run -it rubrica:latest
```

### Problema: "Input stream closed"
```bash
# Causa: Mancanza di pseudo-TTY
# Soluzione: Assicurati di usare -it insieme
```

### Problema: Container esce immediatamente
```bash
# Verifica che l'applicazione sia compilata correttamente
docker run --rm rubrica:latest java -jar Rubrica.jar --version || echo "Errore nell'app"
```

## 🎯 Best Practices

1. **Usa sempre `-it`** per applicazioni interattive
2. **Usa `--rm`** per pulizia automatica
3. **Limita le risorse** in produzione
4. **Usa volumes** per persistenza dati
5. **Monitora i logs** con `docker logs`

## 📊 Monitoraggio

```bash
# Visualizza container in esecuzione
docker ps

# Visualizza logs (se container ha nome)
docker logs rubrica

# Statistiche risorse
docker stats rubrica
```

## 🔍 Troubleshooting

Se l'applicazione non risponde:
1. Verifica di aver usato `-it`
2. Controlla che il container sia in esecuzione: `docker ps`
3. Verifica i logs: `docker logs <container-name>`
4. Testa manualmente: `docker exec -it <container> /bin/bash`