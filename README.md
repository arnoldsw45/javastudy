# Java Study

Java 문법과 GUI, 이벤트 처리, 네트워크 및 데이터베이스 연결을 연습하는 프로젝트입니다. Eclipse Java 프로젝트 형식으로 구성되어 있습니다.

## 개발 환경

- JDK 21
- Eclipse IDE (Java 개발 도구)
- JDBC 예제 실행 시 MySQL 및 MySQL Connector/J

## 프로젝트 구조

```text
javaStudy/
├── src/javaStudy/   # Java 예제 소스
├── images/          # 예제에서 사용하는 이미지
├── .settings/       # Eclipse 프로젝트 설정
├── .classpath       # Eclipse 빌드 경로
└── .project         # Eclipse 프로젝트 정보
```

컴파일 결과물은 `bin/`에 생성되며 Git에서 제외됩니다.

## 예제 주제

- Swing 컴포넌트와 화면 구성
- 마우스·키보드·버튼 이벤트 처리
- 람다식과 함수형 인터페이스
- 스레드와 타이머
- 소켓 통신
- JDBC를 이용한 MySQL 연결

각 예제는 `src/javaStudy/` 아래의 Java 파일에 있으며, 파일별 `main` 메서드를 Eclipse에서 실행할 수 있습니다.

## Eclipse에서 실행

1. Eclipse에서 **File → Import → Existing Projects into Workspace**를 선택합니다.
2. 이 저장소의 폴더를 프로젝트로 가져옵니다.
3. 실행할 Java 파일을 열고 `main` 메서드를 **Run As → Java Application**으로 실행합니다.

## 명령줄에서 실행

PowerShell에서 프로젝트 루트 폴더를 현재 위치로 둔 뒤, 예를 들어 `LambdaEx`를 컴파일하고 실행할 수 있습니다.

```powershell
javac -encoding UTF-8 -d bin src\javaStudy\LambdaEx.java
java -cp bin javaStudy.LambdaEx
```

다른 예제를 실행하려면 파일명과 클래스명을 해당 예제에 맞게 바꾸세요.

## JDBC 예제 참고

`JDBC_Ex1.java`는 로컬 MySQL 데이터베이스 연결 예제입니다. 실행 전에 MySQL Connector/J를 빌드 경로에 추가하고, 데이터베이스 연결 설정을 본인의 환경에 맞게 수정해야 합니다. 현재 소스에 연결 정보가 포함되어 있으므로 저장소에 공유하기 전에 비밀번호 등 민감한 값을 제거하거나 안전한 로컬 설정으로 옮기세요.
