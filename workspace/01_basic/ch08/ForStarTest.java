package ch08;

public class ForStarTest {
    public static void main(String[] args) {
        star1();
        System.out.println();
        star2();
        star3();
        System.out.println();
        star4();    //거꾸로 출력
        star5();    //별 오른쪽 정렬
    }
        /*
        //*****
        //*****
        //*****
        //*****
        //*****
        for(int i=0;i<5;i++){
            for(int k=0;k<5;k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        */

        //*
        //**
        //***
        //****
        //*****
        static void star1(){
            for(int i=0;i<5;i++){
                for(int k=0;k<5;k++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        static void star2() {
            for (int i = 0; i < 1; i++) {
                System.out.print("*");
            }
            System.out.println();

            for (int i = 0; i < 2; i++) {
                System.out.print("*");
            }
            System.out.println();

            for (int i = 0; i < 3; i++) {
                System.out.print("*");
            }
            System.out.println();

            for (int i = 0; i < 4; i++) {
                System.out.print("*");
            }
            System.out.println();

            for (int i = 0; i < 5; i++) {
                System.out.print("*");
            }
        }

        static void star3() {
            for (int i = 0; i < 5; i++) {
                for (int k = 0; k < i + 1; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        static void star4() {
            for (int i = 0; i < 5; i++) {
                for (int k = 0; k < 5 - i; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        static void star5(){
            for (int i = 0; i < 5; i++) {
                for (int k = 0; k < 4 - i; k++) {
                    System.out.print(" ");
                }
                for (int k = 0; k < i + 1; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
}
