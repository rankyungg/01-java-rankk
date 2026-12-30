package ch07;

public class SwitchSolve {
    public static void main(String[] args){
        //ADMIN일 경우 "관리자 권한" 출력 USER일 경우 "일반 사용자" 출력 둘 다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN";  //"ADMIN" 또는 "USER"
        switch(role){
            case "ADMIN":
                System.out.println("관리자 권한");
                break;
            case "USER":
                System.out.println("일반 사용자");
                break;
            default:
                System.out.println("권한 없음");
        }

        //Switch Expression으로 구현
        switch(role){
            case "ADMIN" -> System.out.println("관리자 권한");
            case "USER" -> System.out.println("일반 사용자");
            default -> System.out.println("권한 없음");

        }

        //SUN, SAT일 경우 "주말" 출력 나머지는 "평일" 출력 그 밖의 경우 "알 수 없음" 출력
        String day = "SUN"; //SUN, MON, TUE, WED, THU, FRI, SAT
        switch(day){
            case "SUN":
            case "SAT":
                System.out.println("주말");
                break;
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                System.out.println("평일");
                break;
            default:
                System.out.println("알 수 없음");
        }

        //Switch Expression으로 구현
        switch(day){
            case "SUN", "SAT" -> System.out.println("주말");
            case "MON", "TUE", "WED", "THU", "FRI" -> System.out.println("평일");
            default -> System.out.println("알 수 없음");
        }

        //1이면 "하나" 2이면 "둘" 나머지는 "기타" 출력
        int number = 2; //1 or 2
        String result ="";
        switch(number){
            case 1:
                System.out.println("하나");
                break;
            case 2:
                System.out.println("둘");
                break;
            default:
                System.out.println("기타");
        }
        System.out.println(result);

        //Switch Expression으로 구현
        switch(number){
            case 1 -> System.out.println("하나");
            case 2 -> System.out.println("둘");
            default -> System.out.println("기타");
        }
    }
}
