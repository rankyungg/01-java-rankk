package hw01;

import java.util.Scanner;

//## [문제 2] 숫자 맞히기 게임 (while + break + Math.random)
//
//- 파일
//  - 문제: `homework/hw01/UpDownGameQuiz.java`
//        - 완성: `homework/hw01/UpDownGameSolve.java`
//
//        1부터 50 사이의 랜덤 정답 숫자를 생성하고 사용자가 맞힐 때까지 반복하는 프로그램을 작성하세요.
//
//- 요구사항
//  - `(int) (Math.random() * 50) + 1` 로 정답 숫자를 만듭니다.
//        - 입력한 숫자가 정답보다 크면 "DOWN", 작으면 "UP"을 출력합니다.
//        - 정답을 맞히면 시도 횟수를 포함해 "정답입니다! N번 만에 맞혔습니다."를 출력하고 `break`로 종료합니다.
//        - 입력 범위를 벗어나면(1~50 외) 안내 문구 출력 후 시도 횟수에 포함하지 않고 다시 입력받습니다.
//
//        - 실행 결과 예시 (정답이 32인 경우)
//
//```text
//1~50 사이 숫자 입력: 25
//UP
//1~50 사이 숫자 입력: 40
//DOWN
//1~50 사이 숫자 입력: 60
//        1부터 50 사이의 숫자를 입력해 주세요.
//        1~50 사이 숫자 입력: 32
//정답입니다! 3번 만에 맞혔습니다.
//```
public class UpDownGameQuiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.

    }
}
