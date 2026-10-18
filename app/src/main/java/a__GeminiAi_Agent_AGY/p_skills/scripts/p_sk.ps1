$sources = @("C:\Users\Abou Mohamed\.gemini\config\skills", "C:\Users\Abou Mohamed\.gemini\antigravity-cli\skills")
$dest    = "D:\AndroidStudioProjects\ClientJetPack\app\src\main\java\a__GeminiAi_Agent_AGY"

if (-not (Test-Path $dest)) { New-Item -ItemType Directory -Path $dest -Force | Out-Null }

foreach ($source in $sources) {
    if (Test-Path $source) {
        $sections = Get-ChildItem -Path $source -Directory
        foreach ($sec in $sections) {
            $targetSec = Join-Path $dest $sec.Name
            if (Test-Path $targetSec) {
                Get-ChildItem -Path $targetSec | Remove-Item -Recurse -Force -ErrorAction SilentlyContinue
            } else {
                New-Item -ItemType Directory -Path $targetSec -Force | Out-Null
            }
            Get-ChildItem -Path $sec.FullName | ForEach-Object {
                Copy-Item -Path $_.FullName -Destination (Join-Path $targetSec $_.Name) -Recurse -Force
            }
            Write-Host "✅ $($sec.Name) depuis $($source.Split('\')[-1]) → Android"
        }
    }
}
Write-Host ""
Write-Host "🎉 Synchronisation Directe terminée vers : $dest"
