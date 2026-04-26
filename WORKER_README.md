# Worker PC (192.168.0.39) 실행 가이드

## 1. 사전 준비
- Git 설치 확인
- Docker Desktop 설치 확인
- Docker가 실행 중인지 확인: `docker --version`, `docker compose version`
- 프로젝트 clone:
```bash
git clone https://github.com/BWJ6814/swarm-test.git
cd swarm-test
```

## 2. 추가 설치 정보
- Worker는 주로 Docker로 실행됩니다.
- `ai` 이미지를 빌드하고 Swarm에 참여하기 위해 Docker만 있으면 됩니다.
- 로컬 디버깅용으로 직접 실행하려면 Python 3.11+가 필요합니다.

## 3. ai 이미지 빌드
```bash
docker build -t swarm-ai ./ai
```

## 4. Swarm 참여
- Manager에게 join 토큰을 받습니다.
```bash
docker swarm join --token [Manager가 준 토큰] 192.168.0.9:2377
```
- 성공 메시지: "This node joined a swarm as a worker."

## 5. Worker 노드 확인
- Manager PC에서 다음 명령어로 확인합니다:
```bash
docker node ls
```

## 6. 확인
- Manager PC 브라우저에서 http://192.168.0.9:3000 접속
- AI 진단 요청을 눌러 `worker_ai` 항목 응답이 돌아오면 성공입니다.

## 7. 종료 방법
```bash
docker swarm leave
```