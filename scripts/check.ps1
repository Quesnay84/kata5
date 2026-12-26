
param([string]$BaseUrl = "http://localhost:9060", [int]$Requests = 12, [int]$DelayMs = 550)

foreach ($version in "v1", "v2") {
    Write-Output "== /api/$version/primes?n=5"
    for ($i = 1; $i -le $Requests; $i++) {
        try {
            $response = Invoke-WebRequest -UseBasicParsing "$BaseUrl/api/$version/primes?n=5"
            Write-Output ("  {0} -> {1}  {2}" -f $i, $response.Headers["X-Node"], $response.Content)
        } catch {
            Write-Output ("  {0} -> error: {1}" -f $i, $_.Exception.Message)
        }
        Start-Sleep -Milliseconds $DelayMs
    }
}