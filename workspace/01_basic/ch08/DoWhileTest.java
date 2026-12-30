package ch08;

import java.util.Scanner;

//카페 메뉴 주문
public class DoWhileTest {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int menu;

       do{
            System.out.println("=== 메뉴 ===");
            System.out.println("1. Americano");
            System.out.println("2. CafeLatte");
            System.out.println("0. exit");
            System.out.print("Select menu: ");
            menu = scanner.nextInt();

            switch(menu){
                case 1 -> System.out.println("Order Americano");
                case 2 -> System.out.println("Order CafeLatte");
                case 0 -> System.out.println("Exit Program");
                default -> System.out.println("Error. Please reselect");
            }
            System.out.println();
        } while(menu != 0);
    }
}
