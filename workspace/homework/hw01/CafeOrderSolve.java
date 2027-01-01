package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu;   //메뉴 번호
        int count;  //주문 수량
        int total = 0;  //총 주문 금액
        int discount;   //할인 금액
        int charge = 0; //최종 금액

        do {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");
            menu = scanner.nextInt();

            if(menu == 0) {
                break;
            } else if(menu > 3 || menu < 0){
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            System.out.print("수량 입력: ");
            count = scanner.nextInt();

            if(count < 1){
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            if(menu == 1){
                total += 3000 * count;
            } else if(menu == 2){
                total += 3500 * count;
            } else if(menu == 3) {
                total += 4000 * count;
            }

            System.out.println();
        }while(menu != 0);  //menu가 0이 아니면 계속 반복

        if(total >= 15000){
            discount = (int) (total * (10/100.0));  //할인 금액 계산
        }else {
            discount = 0;
        }

        charge = total - discount;  //최종 금액 계산

        System.out.printf("총 주문 금액: %d원\n", total);
        System.out.printf("할인 금액: %d원\n", discount);
        System.out.printf("최종 결제 금액: %d원\n", charge);
    }
}
