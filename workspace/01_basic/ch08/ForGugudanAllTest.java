package ch08;

//구구단 2단부터 9단까지 출력
public class ForGugudanAllTest {
    public static void main(String[] args){
        for(int i = 1;i<=9;i++){
            for(int j=2;j<=9;j++){
                System.out.printf("%d x %d = %d\t", i, j, i*j); //\t:tab키
            }
            System.out.println();
        }
    }
}
