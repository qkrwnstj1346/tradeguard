# TradeGuard

코인 투자자를 위한 리스크 계산, 매매일지, 월별 손익 리포트 플랫폼입니다.

TradeGuard는 사용자가 거래에 진입하기 전 예상 손실액과 손익비를 계산하고, 거래 후에는 매매일지를 기록하여 자신의 반복적인 실수와 손익 흐름을 확인할 수 있도록 돕는 웹 서비스입니다.

본 프로젝트는 투자 추천, 매수·매도 신호 제공, 자동매매, 가상자산 입출금 기능을 제공하지 않습니다.
사용자가 입력한 값을 기준으로 리스크와 손익을 계산하고, 개인 매매 기록을 관리하는 것을 목적으로 합니다.

---

## 프로젝트 목적

이 프로젝트는 단순 CRUD를 넘어, 사용자별 거래 기록과 계산 결과를 기반으로 리스크 관리 흐름을 구현하는 것을 목표로 합니다.

주요 목표는 다음과 같습니다.

* 회원별 매매 기록 관리
* 포지션 진입 전 예상 손실액 계산
* 손절가, 목표가 기준 손익비 계산
* 수수료를 포함한 실제 손익 계산
* 매매일지 작성 및 실수 태그 관리
* 월별 손익 리포트 제공
* 관리자 페이지를 통한 사용자 및 데이터 관리
* Docker 기반 로컬 개발 환경 구성
* GitHub Actions 기반 빌드/배포 자동화 예정

---

## 주요 기능

### 1. 회원 기능

* 회원가입
* 로그인
* JWT 기반 인증
* 내 정보 조회

### 2. 리스크 계산기

* 진입가, 손절가, 목표가 입력
* 포지션 방향 선택
* 레버리지 입력
* 예상 손실액 계산
* 예상 수익액 계산
* 손익비 계산
* 수수료 포함 손익 계산

### 3. 매매일지

* 거래 기록 작성
* 진입 이유 기록
* 종료 이유 기록
* 감정 상태 기록
* 실수 태그 선택
* 손익 기록
* 복기 메모 작성

### 4. 월별 리포트

* 월별 총 거래 수
* 월별 총 손익
* 승률
* 평균 손익비
* 총 수수료
* 자주 반복한 실수 태그
* 가장 손실이 컸던 종목

### 5. 관리자 기능

* 회원 목록 조회
* 회원 상세 조회
* 매매일지 통계 확인
* 서비스 운영 데이터 확인

---

## 기술 스택

### Backend

| 기술                | 용도               |
| ----------------- | ---------------- |
| Java 21           | 백엔드 애플리케이션 개발 언어 |
| Spring Boot 3.5.x | REST API 서버 구축   |
| Spring Web        | API 개발           |
| Spring Data JPA   | 데이터베이스 접근        |
| Querydsl          | 동적 검색 조건 처리      |
| Spring Security   | 인증/인가 처리         |
| JWT               | 토큰 기반 인증         |
| MySQL 8.4         | 관계형 데이터 저장       |
| Gradle            | 빌드 및 의존성 관리      |
| Lombok            | 반복 코드 감소         |
| springdoc-openapi | API 문서화          |
| JUnit / Mockito   | 테스트              |

### Frontend

| 기술             | 용도               |
| -------------- | ---------------- |
| React          | 화면 개발            |
| TypeScript     | 타입 안정성 확보        |
| Vite           | 프론트엔드 개발 서버 및 빌드 |
| pnpm           | 패키지 관리           |
| Axios          | API 통신           |
| TanStack Query | 서버 상태 관리         |
| React Router   | 페이지 라우팅          |
| Recharts       | 차트 시각화           |

### Infra / Tools

| 기술             | 용도                    |
| -------------- | --------------------- |
| Docker         | 실행 환경 컨테이너화           |
| Docker Compose | MySQL 등 개발 환경 실행      |
| DBeaver        | DB 조회 및 쿼리 실행         |
| GitHub Actions | CI/CD 자동화 예정          |
| AWS EC2        | 배포 서버 예정              |
| Nginx          | 정적 파일 제공 및 리버스 프록시 예정 |

---

## 프로젝트 구조

```text
tradeguard/
├── backend/
│   ├── src/
│   ├── build.gradle
│   ├── gradlew
│   └── settings.gradle
│
├── frontend/
│   ├── src/
│   ├── package.json
│   ├── pnpm-lock.yaml
│   └── vite.config.ts
│
├── docker-compose.yml
├── README.md
└── .gitignore
```

---

## 로컬 실행 방법

### 1. 프로젝트 클론

```bash
git clone https://github.com/본인계정/tradeguard.git
cd tradeguard
```

---

## MySQL 실행

이 프로젝트는 로컬 MySQL을 직접 설치하지 않고 Docker Compose로 실행합니다.

```bash
docker compose up -d
```

MySQL 접속 정보는 다음과 같습니다.

| 항목       | 값                   |
| -------- | ------------------- |
| Host     | localhost           |
| Port     | 3306                |
| Database | tradeguard          |
| Username | tradeguard_user     |
| Password | tradeguard_password |

MySQL 종료:

```bash
docker compose down
```

DB 데이터까지 삭제:

```bash
docker compose down -v
```

`-v` 옵션은 데이터까지 삭제하므로 주의해야 합니다.

---

## Backend 실행

```bash
cd backend
./gradlew bootRun
```

Windows PowerShell에서는 다음 명령어를 사용합니다.

```powershell
cd backend
.\gradlew bootRun
```

백엔드 기본 주소:

```text
http://localhost:8080
```

Swagger UI 주소:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Frontend 실행

```bash
cd frontend
pnpm install
pnpm dev
```

프론트엔드 기본 주소:

```text
http://localhost:5173
```

---

## Frontend 환경변수

`frontend/.env` 파일을 생성하고 아래 값을 설정합니다.

```env
VITE_API_BASE_URL=http://localhost:8080
```

`.env` 파일은 로컬 환경 설정 파일이므로 Git에 커밋하지 않습니다.

---

## 개발 진행 상태

현재 진행 상태는 다음과 같습니다.

* [x] 프로젝트 주제 선정
* [x] Monorepo 구조 생성
* [x] Spring Boot 백엔드 프로젝트 생성
* [x] React TypeScript 프론트엔드 프로젝트 생성
* [x] Docker 기반 MySQL 개발 환경 구성
* [x] GitHub Repository 연결
* [ ] 백엔드 기본 패키지 구조 설계
* [ ] 공통 응답 구조 설계
* [ ] 예외 처리 구조 설계
* [ ] 회원가입 API 구현
* [ ] 로그인 API 구현
* [ ] JWT 인증 구조 구현
* [ ] 리스크 계산기 구현
* [ ] 매매일지 구현
* [ ] 월별 리포트 구현
* [ ] 관리자 기능 구현
* [ ] GitHub Actions CI 구성
* [ ] AWS EC2 배포

---

## 향후 확장 계획

1차 MVP 이후 다음 기능을 단계적으로 확장할 예정입니다.

* 거래소 CSV 업로드
* 수수료 포함 손익 자동 계산
* TradingView Webhook 알림 기록
* 거래소별 수수료 및 펀딩비 비교
* 모의 선물 거래 훈련 기능
* 손실 복기 커뮤니티

---

## 서비스 고지

본 서비스는 투자 권유, 매수·매도 추천, 자동매매, 가상자산 입출금 기능을 제공하지 않습니다.
계산 결과는 사용자가 입력한 값에 따른 단순 산출 결과이며, 투자 판단과 그 결과에 대한 책임은 사용자 본인에게 있습니다.

---

## 작성자

* Backend / Frontend / Infra: 준서
* Project: TradeGuard
