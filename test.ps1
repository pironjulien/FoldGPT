# Contrôle complet du projet FoldGPT, hors ligne et sans effet de bord (convention Nexus : test.ps1 à la racine).
$ErrorActionPreference = 'Stop'
$repoRoot = $PSScriptRoot
Write-Host "Vérification de l'intégrité des sources FoldGPT..." -ForegroundColor Cyan
python (Join-Path $repoRoot "tools\ci\check-source-integrity.py")
# Un programme externe qui échoue ne lève rien sous PowerShell : son code de retour décide (y compris le faux python.exe
# du Microsoft Store, qui sort en 9009 quand Python n'est pas installé).
if ($LASTEXITCODE) { Write-Host "Contrôle échoué (code $LASTEXITCODE)." -ForegroundColor Red; exit $LASTEXITCODE }
Write-Host "Contrôle réussi (code 0)." -ForegroundColor Green
