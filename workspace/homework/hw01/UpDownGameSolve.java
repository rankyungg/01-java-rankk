package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int correct = (int) (Math.random() * 50) + 1;
        int num = 0;
        int count = 1;  //첫번째도 횟수로 세어야 하므로 1부터 시작

        while(true){
            System.out.print("1~50 사이 숫자 입력: ");
            num = scanner.nextInt();

            if(num < 1 || num > 50){
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }

            if(num == correct){
                break;
            }

            if (num > correct) {
                System.out.println("DOWN");
            } else {
                System.out.println("UP");
            }
            count ++;   //입력 시 마다 횟수 +1
        }
        System.out.printf("정답입니다! %d번 만에 맞혔습니다.", count);
    }
}
