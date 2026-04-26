$MANAGER_IP = "192.168.0.9"

# Docker VM IP 가져오기 (컨테이너 host 네트워크로)
$DOCKER_VM_IP = docker run --rm --net=host alpine ip addr show eth0 2>$null |
    Select-String "inet (\d+\.\d+\.\d+\.\d+)" |
    ForEach-Object { $_.Matches[0].Groups[1].Value } |
    Select-Object -First 1

Write-Host "Docker VM IP: $DOCKER_VM_IP"

if (-not $DOCKER_VM_IP) {
    Write-Host "Docker VM IP를 찾지 못했습니다. Docker Desktop이 실행 중인지 확인하세요."
    exit 1
}

# 기존 포트포워딩 제거 후 재등록
netsh interface portproxy delete v4tov4 listenport=2377 listenaddress=$MANAGER_IP 2>$null
netsh interface portproxy delete v4tov4 listenport=7946 listenaddress=$MANAGER_IP 2>$null
netsh interface portproxy add v4tov4 listenport=2377 listenaddress=$MANAGER_IP connectport=2377 connectaddress=$DOCKER_VM_IP
netsh interface portproxy add v4tov4 listenport=7946 listenaddress=$MANAGER_IP connectport=7946 connectaddress=$DOCKER_VM_IP

# 방화벽 규칙
netsh advfirewall firewall add rule name="Docker Swarm 2377" dir=in action=allow protocol=TCP localport=2377 2>$null
netsh advfirewall firewall add rule name="Docker Swarm 7946" dir=in action=allow protocol=TCP localport=7946 2>$null

# 기존 Swarm 정리 후 초기화
docker swarm leave --force 2>$null
docker swarm init --advertise-addr $MANAGER_IP --listen-addr "${DOCKER_VM_IP}:2377"

Write-Host ""
Write-Host "조원에게 전달할 토큰:"
docker swarm join-token worker
