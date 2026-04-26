# Worker PC (192.168.0.39) 실행 가이드

---

## 1. 필수 소프트웨어 설치 순서

### 1-1. Git
- https://git-scm.com 에서 설치
- 확인: `git --version`

### 1-2. Docker Desktop
- https://www.docker.com/products/docker-desktop 에서 설치
- 설치 후 Docker Desktop 실행 (반드시 켜져 있어야 함)
- 확인: `docker --version`

### 1-3. Python 3.11+ (로컬 디버깅 시 필요, 선택사항)
- https://www.python.org/downloads 에서 설치
- 설치 시 **"Add Python to PATH"** 체크 필수
- 확인: `python --version`

> Worker는 주로 `ai` 서비스만 담당합니다.
> Docker만 있으면 기본 실행 가능, Python은 로컬 디버깅 시에만 필요합니다.

---

## 2. 프로젝트 클론

```cmd
git clone https://github.com/BWJ6814/swarm-test.git
cd swarm-test
```

---

## 3. (선택) ai 로컬 직접 실행 - 디버깅 용도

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

---

## 4. ai 이미지 빌드 (Docker)

```cmd
docker build -t swarm-ai ./ai
```

---

## 5. Swarm 참여

Manager(192.168.0.9)에게 join 토큰을 받은 후 실행:

```cmd
docker swarm join --token [Manager가 준 토큰] 192.168.0.9:2377
```

성공 시 메시지: `This node joined a swarm as a worker.`

---

## 6. 참여 확인

Manager PC에서 확인 (Manager가 실행):
```cmd
docker node ls
```

---

## 7. 동작 확인

- Manager PC 브라우저에서 http://192.168.0.9:3000 접속
- AI 진단 요청 → `worker_ai` 항목 응답이 오면 성공

---

## 8. 종료

```cmd
docker swarm leave
```
