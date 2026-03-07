package service;

public class Calculator {
private int answer;
    //add
    //subtract
    //division
    //multiplication

    public void add(int a, int b){
        answer = a + b;
    }

    public void subtraction(int a, int b) {
        answer = a - b;
    }

    public void multiplication(int a, int b){
        answer = a * b;
    }

    public void division(int a, int b){
        answer = a / b;
    }

    public int getAnswer(){
        return answer;
    }
}
