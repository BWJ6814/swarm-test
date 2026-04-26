# Manager PC (192.168.0.9) 실행 가이드

---

## 프로젝트 구조
| 폴더 | 기술 스택 |
|------|-----------|
| `frontend/` | Vite + React (Node.js 18+) |
| `backend/` | Spring Boot 3.2 + Gradle (Java 17) |
| `ai/` | FastAPI + Uvicorn (Python 3.11+) |

---

## 1. 필수 소프트웨어 설치 순서

### 1-1. Git
- https://git-scm.com 에서 설치
- 확인: `git --version`

### 1-2. Docker Desktop
- https://www.docker.com/products/docker-desktop 에서 설치
- 설치 후 Docker Desktop 실행 (반드시 켜져 있어야 함)
- 확인: `docker --version` , `docker compose version`

### 1-3. Java 17 (로컬 개발 시 필요)
- https://adoptium.net (Temurin 17 LTS) 에서 설치
- 확인: `java -version`
- JAVA_HOME 환경변수 설정 필요 (Windows: 시스템 환경변수)

### 1-4. Node.js 18+ (로컬 개발 시 필요)
- https://nodejs.org 에서 LTS 버전 설치
- 확인: `node -v` , `npm -v`

### 1-5. Python 3.11+ (로컬 개발 시 필요)
- https://www.python.org/downloads 에서 설치
- 설치 시 **"Add Python to PATH"** 체크 필수
- 확인: `python --version`

---

## 2. 프로젝트 클론

```cmd
git clone https://github.com/BWJ6814/swarm-test.git
cd swarm-test
```

---

## 3. 환경변수 파일 생성

```cmd
copy .env.example .env
```
필요 시 `.env` 파일을 열어 DB 정보 수정

---

## 4. 로컬 단독 테스트 (Docker만으로 전체 실행)

> Docker만 설치되어 있으면 Java/Node/Python 없이도 실행 가능

```cmd
docker compose up --build
```

- 접속: http://localhost:3000
- 종료: `docker compose down`

---

## 5. 로컬 개발 (각 서비스 직접 실행)

### backend (Spring Boot + Gradle)
```cmd
cd backend
gradlew.bat bootRun
```
- 포트: http://localhost:8080

### frontend (Vite + React)
```cmd
cd frontend
npm install
npm run dev
```
- 포트: http://localhost:5173

### ai (FastAPI + Python)
```cmd
cd ai

rem 가상환경 생성 (처음 한 번만)
python -m venv venv

rem 가상환경 활성화
venv\Scripts\activate

rem 패키지 설치 (처음 한 번만)
pip install -r requirements.txt

rem 서버 실행
uvicorn main:app --reload --port 8000
```
- 포트: http://localhost:8000

---

## 6. Docker Swarm Manager 설정

```cmd
docker swarm init --advertise-addr 192.168.0.9
```

Worker join 토큰 확인 (조원에게 전달):
```cmd
docker swarm join-token worker
```

---

## 7. 이미지 빌드

```cmd
docker build -t swarm-frontend ./frontend
docker build -t swarm-backend ./backend
docker build -t swarm-ai ./ai
```

---

## 8. 조원 Worker PC 등록 확인

```cmd
docker node ls
```

라벨 추가 (필요 시):
```cmd
docker node update --label-add role=worker [조원노드이름]
```

---

## 9. 스택 배포

```cmd
docker stack deploy -c docker-stack.yml mytest
```

---

## 10. 상태 확인

```cmd
docker stack ps mytest
docker service ls
```

---

## 11. 접속 확인

- http://192.168.0.9:3000

---

## 12. 종료

```cmd
docker stack rm mytest
```
