# Git Convention

> 커밋 메시지, 브랜치 전략, PR/이슈 규칙을 다룬다.

---

## 1. 커밋 메시지

### 1-1. 형식

```
type(scope): 제목
```

- **type**: 변경 성격 접두사 (아래 표)
- **scope**: 변경이 속한 도메인/모듈 (예: `project`, `recruit`, `sms`, `ci`). 범위를 특정하기 애매하면 생략 가능
- **제목**: 한글, 명사형/동사 종결형, 마침표 없음

```
fix(project): 공개 프로젝트 목록 응답에서 비밀번호 해시 등 개인정보 제거
feat(recruit): 지원서 수정하기
refactor(user): 프로필 사진 람다 사용하지 않고 업로드
fix(ci): zsh readiness 변수 충돌 수정
chore(deps): prometheus 제거
```

### 1-2. 본문

커밋 메시지는 제목 한 줄을 기본으로 한다. 배경 설명이나 영향 범위를 더 적어야 하면 빈 줄 뒤에 본문을 덧붙인다.

### 1-3. Type 종류

| type | 설명 |
| --- | --- |
| `feat` | 새로운 기능 추가 |
| `fix` | 버그 수정 |
| `refactor` | 기능 변경 없는 코드 개선 |
| `docs` | 문서 추가·수정 |
| `test` | 테스트 코드 추가·수정 |
| `chore` | 빌드 설정, 의존성, 기타 잡무 |
| `ci` | CI/CD 파이프라인 변경 |
| `hotfix` | 운영 중 긴급 수정 |

---

## 2. 브랜치 전략

### 2-1. 형식

```
{type}/#{이슈번호}-{작업내용}
```

- **type**: 커밋 type과 동일
- **이슈번호**: `#`을 붙인다
- **작업내용**: 영문 소문자·하이픈(`-`)만

### 2-2. 브랜치 종류

| 브랜치 | 설명 |
| --- | --- |
| `develop` | 배포 기준 브랜치 (default branch) |
| `feat/#{이슈번호}-{작업내용}` | 기능 개발 |
| `fix/#{이슈번호}-{작업내용}` | 버그 수정 |
| `refactor/#{이슈번호}-{작업내용}` | 리팩토링 |
| `docs/#{이슈번호}-{작업내용}` | 문서 작업 |
| `chore/#{이슈번호}-{작업내용}` | 빌드·설정 변경 |

### 2-3. 예시

```
fix/#88-project-api-user-pii-leak
feat/#12-recruit-edit-session
refactor/#7-user-profile-upload
chore/#89-issue-pr-template-and-git-convention
```

---

## 3. PR 규칙

### 3-1. PR 제목

```
[{Type}/#{이슈번호}] {설명}
```

- **Type**: 커밋 type 첫 글자 대문자 (`Feat`, `Fix`, `Refactor`, `Docs`, `Test`, `Chore`, `Hotfix`)
- **이슈번호**: 반드시 포함
- **설명**: 한글로 간략히

```
[Fix/#88] 공개 프로젝트 목록 응답에서 비밀번호 해시 등 개인정보 제거
[Feat/#12] 지원서 수정하기 추가
```

### 3-2. PR 본문

`.github/pull_request_template.md`를 사용한다. 연관 이슈 연결, 작업 내용, 리뷰 요구사항을 기술한다.

### 3-3. Merge 전략

- `Squash and Merge`만 허용한다 (저장소 설정상 Merge/Rebase는 비활성화).
- 커밋 메시지는 PR의 커밋들을 그대로 모아 쓴다.

### 3-4. 기타 규칙

- `develop`에 직접 push하지 않는다.
- PR은 최소 1명 리뷰 승인 후 Merge한다.
- Merge 후 작업 브랜치는 삭제한다.

---

## 4. 배포 규칙

- `develop` push → `.github/workflows/deploy.yaml` → EC2로 자동 배포된다.
- 별도의 release/prod 분리 없이 `develop`이 곧 배포 기준 브랜치다.

```
PR 머지 → develop push → deploy.yaml → EC2 배포
```

---

## 5. 이슈 규칙

`.github/ISSUE_TEMPLATE/issue-template.md`를 사용한다. 구현 내용을 체크리스트로 작성하고 참고 자료를 첨부한다.

```
이슈 생성 → 브랜치 생성 (이슈번호 포함) → 작업·커밋 → PR 생성 (이슈 연결) → 리뷰 → Merge → 브랜치 삭제
```
