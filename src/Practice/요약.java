
		/* # 자바 기초 문법 완벽 정리

## 1. 데이터 타입 (자료형)

### boolean (불린형)
**용도**: 참(true) 또는 거짓(false) 두 가지 값만 저장
```java
boolean isMember = true;
boolean isAdult = false;
boolean canBuy = age >= 18;  // 조건식 결과 저장

// 주로 사용하는 곳
if (isMember) { }  // 조건문
while (isRunning) { }  // 반복문
```

### double (실수형)
**용도**: 소수점이 있는 숫자 저장 (가격, 평균, 비율 등)
```java
double price = 10000.5;
double average = 85.7;
double pi = 3.14159;

// 계산
double discount = price * 0.9;  // 10% 할인
double total = price1 + price2 + price3;
```

### char (문자형)
**용도**: 단일 문자 하나만 저장 (작은따옴표 사용)
```java
char grade = 'A';
char initial = '김';
char symbol = '@';

// 문자 비교
if (grade == 'A') {
    System.out.println("최고 등급");
}
```

### var (타입 추론)
**용도**: 타입을 자동으로 추론 (Java 10 이상, 지역 변수만 가능)
```java
var name = "홍길동";      // String으로 추론
var age = 25;            // int로 추론
var price = 99.9;        // double로 추론
var isMember = true;     // boolean으로 추론

// ❌ 불가능한 경우
var x;  // 오류! 초기값 필요
var y = null;  // 오류! 타입을 알 수 없음
```

### binary (이진수)
**용도**: 2진수로 숫자 표현 (0b 접두사 사용)
```java
int binary1 = 0b1010;  // 10 (십진수)
int binary2 = 0b1111;  // 15 (십진수)
int flags = 0b00000001;  // 비트 플래그

// 이진수 출력
System.out.println(Integer.toBinaryString(10));  // "1010"
```

---

## 2. 연산자 (Operators)

### Logic Test (논리 연산자)
**용도**: boolean 값들을 조합하여 새로운 boolean 만들기
```java
boolean isMember = true;
boolean isPremium = false;
int age = 25;

// && (AND): 둘 다 true여야 true
boolean result1 = isMember && (age >= 18);  // true

// || (OR): 하나라도 true면 true
boolean result2 = isMember || isPremium;  // true

// ! (NOT): true/false 반대로
boolean result3 = !isMember;  // false

// 실전 예제
if (isMember && age >= 18) {
    System.out.println("성인 회원 혜택");
}

if (!isMember || age < 18) {
    System.out.println("제한된 접근");
}
```

### Bit Test (비트 연산자)
**용도**: 이진수의 각 비트를 직접 조작 (권한, 플래그 관리)
```java
int a = 0b1010;  // 10
int b = 0b1100;  // 12

// & (AND): 둘 다 1이면 1
int and = a & b;  // 0b1000 = 8

// | (OR): 하나라도 1이면 1
int or = a | b;  // 0b1110 = 14

// ^ (XOR): 다르면 1
int xor = a ^ b;  // 0b0110 = 6

// ~ (NOT): 반대로
int not = ~a;

// << (왼쪽 시프트): 2배씩 증가
int left = a << 1;  // 0b10100 = 20

// >> (오른쪽 시프트): 2로 나누기
int right = a >> 1;  // 0b0101 = 5

// 권한 시스템 예제
int READ = 0b001;     // 1
int WRITE = 0b010;    // 2
int EXECUTE = 0b100;  // 4

int myPermission = READ | WRITE;  // 읽기 + 쓰기

if ((myPermission & READ) != 0) {
    System.out.println("읽기 권한 있음");
}
```

### Arith Test (산술 연산자)
**용도**: 수학 계산
```java
int a = 10;
int b = 3;

int sum = a + b;        // 13 (더하기)
int diff = a - b;       // 7  (빼기)
int product = a * b;    // 30 (곱하기)
int quotient = a / b;   // 3  (나누기, 정수)
int remainder = a % b;  // 1  (나머지)

// 실수 계산
double x = 10.0;
double y = 3.0;
double result = x / y;  // 3.333...

// 복합 연산
int price = 10000;
price += 5000;  // price = price + 5000
price *= 0.9;   // price = price * 0.9

// 증감 연산자
int count = 5;
count++;  // count = 6 (1 증가)
count--;  // count = 5 (1 감소)
```

### Rela Test (관계 연산자)
**용도**: 두 값을 비교하여 boolean 결과 생성
```java
int a = 10;
int b = 20;

boolean result1 = a == b;  // false (같다)
boolean result2 = a != b;  // true  (다르다)
boolean result3 = a > b;   // false (크다)
boolean result4 = a < b;   // true  (작다)
boolean result5 = a >= b;  // false (크거나 같다)
boolean result6 = a <= b;  // true  (작거나 같다)

// 문자열 비교 (특별한 방법)
String name1 = "홍길동";
String name2 = "홍길동";
boolean same = name1.equals(name2);  // true

// 실전 예제
int age = 25;
if (age >= 18) {
    System.out.println("성인");
}

int score = 85;
if (score >= 90) {
    System.out.println("A");
} else if (score >= 80) {
    System.out.println("B");
}
```

---

## 3. 제어문 (Control Flow)

### if문 (조건문)
**용도**: 조건에 따라 다른 코드 실행
```java
// 기본 형태
if (조건) {
    // 조건이 true일 때 실행
}

// if-else
if (조건) {
    // true일 때
} else {
    // false일 때
}

// if-else if-else
if (조건1) {
    // 조건1이 true
} else if (조건2) {
    // 조건2가 true
} else {
    // 모두 false
}

// 실전 예제
int score = 85;
char grade;

if (score >= 90) {
    grade = 'A';
} else if (score >= 80) {
    grade = 'B';
} else if (score >= 70) {
    grade = 'C';
} else {
    grade = 'F';
}

// 중첩 if문
if (isMember) {
    if (price >= 100000) {
        System.out.println("회원 특별 할인");
    }
}
```

### switch문 (선택문)
**용도**: 여러 경우의 수 중 하나를 선택 (if-else if 대체)
```java
// 기본 형태
switch (변수) {
    case 값1:
        // 실행 코드
        break;
    case 값2:
        // 실행 코드
        break;
    default:
        // 위의 모든 case에 해당 안될 때
        break;
}

// 실전 예제 1: 요일
int day = 3;
String dayName;

switch (day) {
    case 1:
        dayName = "월요일";
        break;
    case 2:
        dayName = "화요일";
        break;
    case 3:
        dayName = "수요일";
        break;
    default:
        dayName = "잘못된 입력";
        break;
}

// 실전 예제 2: 등급
char grade = 'B';

switch (grade) {
    case 'A':
        System.out.println("우수");
        break;
    case 'B':
    case 'C':
        System.out.println("보통");
        break;
    case 'D':
    case 'F':
        System.out.println("미흡");
        break;
    default:
        System.out.println("잘못된 등급");
        break;
}

// break 없으면 다음 case도 실행됨 (fall-through)
```

### while문 (반복문)
**용도**: 조건이 true인 동안 계속 반복
```java
// 기본 형태
while (조건) {
    // 반복할 코드
}

// 실전 예제 1: 카운트
int count = 1;
while (count <= 5) {
    System.out.println(count);
    count++;
}
// 출력: 1 2 3 4 5

// 실전 예제 2: 입력 받기
Scanner scan = new Scanner(System.in);
int sum = 0;
int num = 0;

while (num != -1) {
    System.out.print("숫자 입력 (-1 종료): ");
    num = scan.nextInt();
    if (num != -1) {
        sum += num;
    }
}
System.out.println("합계: " + sum);

// do-while: 최소 1번은 실행
int password;
do {
    System.out.print("비밀번호: ");
    password = scan.nextInt();
} while (password != 1234);

// 무한 루프
while (true) {
    // 계속 반복
    if (조건) {
        break;  // 탈출
    }
}
```

### for문 (반복문)
**용도**: 정해진 횟수만큼 반복
```java
// 기본 형태
for (초기화; 조건; 증감) {
    // 반복할 코드
}

// 실전 예제 1: 1부터 10까지
for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}

// 실전 예제 2: 구구단
int dan = 5;
for (int i = 1; i <= 9; i++) {
    System.out.println(dan + " x " + i + " = " + (dan * i));
}

// 실전 예제 3: 배열 순회
int[] scores = {85, 90, 78, 92, 88};
int sum = 0;

for (int i = 0; i < scores.length; i++) {
    sum += scores[i];
}
double average = (double)sum / scores.length;

// 향상된 for문 (for-each)
for (int score : scores) {
    System.out.println(score);
}

// 중첩 for문
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 3; j++) {
        System.out.println(i + ", " + j);
    }
}

// break와 continue
for (int i = 1; i <= 10; i++) {
    if (i == 5) {
        continue;  // 5는 건너뛰기
    }
    if (i == 8) {
        break;  // 8에서 종료
    }
    System.out.println(i);
}
// 출력: 1 2 3 4 6 7
```

---

## 4. 실전 종합 예제

### 예제 1: 로그인 시스템
```java
Scanner scan = new Scanner(System.in);
String correctId = "admin";
String correctPw = "1234";
int attempts = 0;
boolean isLoggedIn = false;

while (attempts < 3 && !isLoggedIn) {
    System.out.print("아이디: ");
    String id = scan.next();
    System.out.print("비밀번호: ");
    String pw = scan.next();
    
    if (id.equals(correctId) && pw.equals(correctPw)) {
        System.out.println("로그인 성공!");
        isLoggedIn = true;
    } else {
        attempts++;
        System.out.println("로그인 실패 (" + attempts + "/3)");
    }
}

if (!isLoggedIn) {
    System.out.println("계정 잠김");
}
```

### 예제 2: 쇼핑몰 할인 계산
```java
Scanner scan = new Scanner(System.in);

System.out.print("회원입니까? (true/false): ");
boolean isMember = scan.nextBoolean();

System.out.print("구매 금액: ");
double price = scan.nextDouble();

double finalPrice = price;
double discountRate = 0;

if (isMember && price >= 100000) {
    discountRate = 0.1;  // 10% 할인
    finalPrice = price * 0.9;
} else if (!isMember && price >= 100000) {
    discountRate = 0.05;  // 5% 할인
    finalPrice = price * 0.95;
}

if (finalPrice < 50000) {
    finalPrice += 3000;
    System.out.println("배송비 3,000원 추가");
}

System.out.println("할인율: " + (discountRate * 100) + "%");
System.out.println("최종 가격: " + finalPrice + "원");
```

### 예제 3: 성적 처리 시스템
```java
Scanner scan = new Scanner(System.in);
int totalScore = 0;
int count = 0;

for (int i = 1; i <= 5; i++) {
    System.out.print("과목 " + i + " 점수: ");
    int score = scan.nextInt();
    
    if (score < 0 || score > 100) {
        System.out.println("잘못된 점수입니다.");
        i--;  // 다시 입력받기
        continue;
    }
    
    totalScore += score;
    count++;
}

double average = (double)totalScore / count;
char grade;

if (average >= 90) {
    grade = 'A';
} else if (average >= 80) {
    grade = 'B';
} else if (average >= 70) {
    grade = 'C';
} else if (average >= 60) {
    grade = 'D';
} else {
    grade = 'F';
}

System.out.println("평균: " + average);
System.out.println("학점: " + grade);
```

---

## 5. 빠른 참조표

| 분류 | 항목 | 용도 | 예시 |
|------|------|------|------|
| **데이터 타입** | boolean | 참/거짓 | `boolean isTrue = true;` |
| | double | 실수 | `double price = 99.9;` |
| | char | 문자 | `char grade = 'A';` |
| | var | 타입 추론 | `var name = "김철수";` |
| | binary | 이진수 | `int x = 0b1010;` |
| **논리 연산** | && | AND | `if (a && b)` |
| | \|\| | OR | `if (a \|\| b)` |
| | ! | NOT | `if (!a)` |
| **비트 연산** | & | 비트 AND | `int x = a & b;` |
| | \| | 비트 OR | `int x = a \| b;` |
| | ^ | 비트 XOR | `int x = a ^ b;` |
| **산술 연산** | +, -, *, / | 사칙연산 | `int x = a + b;` |
| | % | 나머지 | `int x = a % b;` |
| | ++, -- | 증감 | `count++;` |
| **관계 연산** | ==, != | 같음/다름 | `if (a == b)` |
| | >, <, >=, <= | 크기 비교 | `if (a > b)` |
| **제어문** | if | 조건 분기 | `if (조건) { }` |
| | switch | 다중 선택 | `switch (변수) { }` |
| | while | 조건 반복 | `while (조건) { }` |
| | for | 횟수 반복 | `for (int i=0; i<10; i++)` |

---

## 6. 자주 하는 실수

```java
// ❌ 실수 1: = 와 == 혼동
if (x = 10) { }  // 오류! == 를 써야 함

// ❌ 실수 2: 세미콜론 위치
if (x > 10);  // 세미콜론 때문에 아래 코드 항상 실행
{
    System.out.println("항상 출력됨");
}

// ❌ 실수 3: 문자열 비교
if (name == "홍길동") { }  // 잘못된 비교
if (name.equals("홍길동")) { }  // 올바른 비교

// ❌ 실수 4: 나누기 정수
int result = 5 / 2;  // 2 (소수점 버림)
double result = 5.0 / 2;  // 2.5 (올바름)

// ❌ 실수 5: break 없는 switch
switch (x) {
    case 1:
        System.out.println("1");
        // break 없으면 case 2도 실행됨!
    case 2:
        System.out.println("2");
        break;
}
*/
