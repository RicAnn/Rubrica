# Comandi per collegare il repository a GitHub
# Esegui questi comandi dopo aver creato il repository su GitHub

echo "🚀 Setup Repository GitHub per Rubrica"
echo ""

# Aggiungi remote GitHub
git remote add origin https://github.com/RicAnn/Rubrica.git

# Rinomina branch principale
git branch -M main

# Push iniziale
git push -u origin main

echo ""
echo "✅ Repository pubblicato su GitHub!"
echo "🌐 URL: https://github.com/RicAnn/Rubrica"
echo ""
echo "🔧 Per configurare Docker Hub (opzionale):"
echo "1. Vai su Repository Settings > Secrets and variables > Actions"
echo "2. Aggiungi secrets:"
echo "   - DOCKER_USERNAME: il tuo username Docker Hub"
echo "   - DOCKER_PASSWORD: il tuo password/token Docker Hub"
echo ""
echo "🚀 CI/CD Pipeline si attiverà automaticamente al prossimo push!"