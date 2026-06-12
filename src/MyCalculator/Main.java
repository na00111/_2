package MyCalculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator cal = new Calculator();

     while (true) {
         int num1 = 0;
         int num2 = 0;

         while (true) {
             System.out.println("숫자를 입력하세요 정수만 가능");
             if (sc.hasNextInt()) {
                 num1 = sc.nextInt();
                 if (num1 >= 0) {
                     break;
                 }
                 System.out.println("음수 게산 안됩니다 양의 정수만 입력해주세요");
                 sc.next();
             }
             System.out.println("사칙연산을 입력하세요");
             char operator = sc.next().charAt(0);

             while (true) {
                 System.out.println("숫자를 입력하세요 정수만 가능");
                 if (sc.hasNextInt()) {
                     num2 = sc.nextInt();
                     if (num2 >= 0) {
                         break;
                     }
                     System.out.println("음수 게산 안됩니다 양의 정수만 입력해주세요");
                     sc.next();
                 }
                 int result = cal.calculate(num1, operator, num2);
                 System.out.println("계산 결과 : " + result);
                 System.out.println("지금까지 저장된 연산 결과 리스트 : " + cal.getResults());

                 System.out.print("더 게산을 진행하고 싶으면 아무키나 누르세요 \n 계산기를 종료하고 싶으면 exit를 입력하세요");
                 if (sc.next().equals("exit")) {
                     System.out.println("bye");
                     break;
                 }
             }
             sc.close();
         }
     }
    }
}
