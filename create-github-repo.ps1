# GitHub Repository Creation Script
# Per utilizzare questo script, avrai bisogno di un Personal Access Token

Write-Host "=== GitHub Repository Creation ==="
Write-Host ""
Write-Host "Per creare automaticamente il repository GitHub, avrai bisogno di:"
Write-Host "1. Un Personal Access Token di GitHub"
Write-Host "2. Permissions: 'repo' scope"
Write-Host ""
Write-Host "Passi da seguire:"
Write-Host ""
Write-Host "1. Vai su: https://github.com/settings/tokens"
Write-Host "2. Clicca 'Generate new token (classic)'"
Write-Host "3. Seleziona scope 'repo'"
Write-Host "4. Copia il token generato"
Write-Host ""
Write-Host "Oppure puoi creare manualmente il repository:"
Write-Host "1. Vai su: https://github.com/new"
Write-Host "2. Nome repository: 'Rubrica'"
Write-Host "3. Descrizione: 'Java console contact manager with Docker support'"
Write-Host "4. NON inizializzare con README"
Write-Host "5. Clicca 'Create repository'"
Write-Host ""
Write-Host "Dopo aver creato il repository, esegui:"
Write-Host "git remote add origin https://github.com/RicAnn/Rubrica.git"
Write-Host "git branch -M main"
Write-Host "git push -u origin main"
Write-Host ""

# Se hai un token, rimuovi il commento e inseriscilo qui
# $token = "your_github_token_here"
# $headers = @{ "Authorization" = "token $token"; "Accept" = "application/vnd.github.v3+json" }
# $body = @{
#     name = "Rubrica"
#     description = "Java console contact manager with Docker support"
#     private = $false
#     has_issues = $true
#     has_projects = $true
#     has_wiki = $true
# } | ConvertTo-Json

# try {
#     $response = Invoke-RestMethod -Uri "https://api.github.com/user/repos" -Method Post -Headers $headers -Body $body -ContentType "application/json"
#     Write-Host "✅ Repository creato con successo!"
#     Write-Host "URL: $($response.html_url)"
#     
#     # Aggiungi remote e push
#     git remote add origin $response.clone_url
#     git branch -M main
#     git push -u origin main
#     
#     Write-Host "✅ Codice pushato su GitHub!"
# }
# catch {
#     Write-Host "❌ Errore nella creazione del repository:"
#     Write-Host $_.Exception.Message
# }