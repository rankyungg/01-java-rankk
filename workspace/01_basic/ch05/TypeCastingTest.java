package ch05;

public class TypeCastingTest {
    public static void main(String[] args){
        int a = 2100000000;
//        double b = (double) a;  //명시적 형변환이 필요 없음(a를 double로 변환, int->double)
        double b = a;   //자동 형변환(a가 double로 변환)

        System.out.println(a + " -> "+b);

        double pi = 3.14;
//        int p = pi; //명시적 형변환 필요(double->int)
        int p = (int)pi;
        System.out.println(pi + " -> " + p);
    }
}
