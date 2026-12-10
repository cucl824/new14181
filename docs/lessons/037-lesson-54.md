# 037 · 54강: 샘플 키 고정을 운영 환경에서 제외

## 이전 상태 → 이번 변경

53강에서는 초기 샘플 키를 항상 username으로 바꿨습니다. AppConfig가 현재 프로필을 판별하고, BaseInitData는 isNotProd일 때만 키를 바꾸도록 제한합니다.

## 왜 필요한가 / 흐름

실습 편의용으로 예측 가능한 키를 운영에서 사용하면 안 됩니다. Spring Environment → AppConfig.setEnvironment → static 판별 함수 → 초기화 조건 순서입니다. setter 자체는 인스턴스 메서드이며 Spring이 호출합니다. static 필드에 @Autowired만 붙이는 방식과 다릅니다.

static 접근은 강의의 편의 설계입니다. 애플리케이션 전체 상태가 되므로 테스트에서는 원래 Environment를 복원하고, 샘플 생성 검증은 범위를 한정한 static mock을 사용합니다.

## 원본과 다른 보완

원본 054-2에는 조건 밖의 modifyApiKey 호출이 일부 남아 있었습니다. 이를 제거하여 샘플 5명 모두 운영에서는 UUID를 유지합니다. 원본 isTest의 부정 조건도 실제 test 프로필을 판별하도록 수정했습니다. 이 두 차이는 강의 의도를 충족하기 위한 보완입니다.

## 확인

test/prod 판별과 비운영/운영 샘플 초기화를 각각 검증합니다. 전체 테스트로 샘플 키의 개발 편의와 신규 회원 UUID도 확인합니다. 이 변경은 이미 존재하는 회원 키를 교체하는 마이그레이션이 아닙니다.

출처: [원본 054~054-2](https://github.com/jhs512/p-14181-2/tree/054-2), [강의 목차](https://www.slog.gg/p/14181).
