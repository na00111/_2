package MyCalculator;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private  List<Integer> results;

    public Calculator() {
        this.results = new ArrayList<>();
    }
    public Integer calculate(int num1 , char operator, int num2) {
        int result = 0;

            switch (operator) {
                case '+' :
                    result = num1 + num2;
                    break;
                case '-' :
                    result = num1 - num2;
                    break;
                case '*' :
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        System.out.println("0으로 나눌 수 없습니다 다시 입력해주세요");
                    } result =num1 / num2;
                    break;
                default:
                    System.out.println("사칙연산을 적어주세여");
            }

            results.add(result); //리스트에 결과 저장
            return result; //결과 반환
        }
        public List<Integer> getResults() {
        return this.results;
        //private 접근제어자인 reaults의 값을 외부에서 읽기만 가능하게 ,저장된 연상 결과 리스트 전체 보여줌
        }
        public  void setResults(List<Integer> results){
        this.results = results;
        }
}