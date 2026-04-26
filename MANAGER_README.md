# Manager PC (192.168.0.9) 실행 가이드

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
- `backend`는 Java 17 기반 Spring Boot 프로젝트입니다.
- `frontend`는 Vite + React 프로젝트입니다.
- `ai`는 Python FastAPI 프로젝트입니다.
- 주로 Docker로 빌드/실행하므로, 각 PC에는 Git과 Docker만 설치하면 됩니다.
- 로컬 개발용으로 직접 실행하려면 다음 소프트웨어가 필요합니다:
  - Java 17
  - Node.js 18+ (frontend 실행용)
  - Python 3.11+ (ai 실행용)

## 3. 로컬 단독 테스트 (Swarm 없이 먼저 동작 확인)
```bash
docker compose up --build
```
- 접속 URL: http://localhost:3000
- 종료: `docker compose down`

## 4. Swarm Manager 설정
```bash
docker swarm init --advertise-addr 192.168.0.9
```
- Worker join 토큰 확인:
```bash
docker swarm join-token worker
```
- 출력된 토큰을 조원에게 전달합니다.

## 5. 이미지 빌드
```bash
docker build -t swarm-frontend ./frontend
docker build -t swarm-backend ./backend
docker build -t swarm-ai ./ai
```

## 6. 조원 Worker PC 등록
- 조원이 join하면 노드 확인:
```bash
docker node ls
```
- 필요 시 라벨 추가:
```bash
docker node update --label-add role=worker [조원노드이름]
```

## 7. 스택 배포
```bash
docker stack deploy -c docker-stack.yml mytest
```

## 8. 상태 확인
```bash
docker stack ps mytest
docker service ls
```

## 9. 접속 확인
- http://192.168.0.9:3000

## 10. 종료 방법
```bash
docker stack rm mytest
```