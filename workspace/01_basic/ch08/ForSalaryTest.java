package ch08;

//첫달에 1원을 받고 매달 두배씩 받을 때
//몇달이 지나야 급여가 1억을 넘기는가?
public class ForSalaryTest {
    public static void main(String[] args){
        long salary = 1;
        for(int month = 1; month < 36; month++){
            salary *= 2;
            System.out.println(month+ "개월차 급여: " + salary);
        }
        System.out.println("3년째의 급여: " + salary);
    }
}
