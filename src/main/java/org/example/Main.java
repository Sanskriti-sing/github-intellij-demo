package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();

        System.out.println(calculator.add(""));
        System.out.println(calculator.add("1"));
//
//        System.out.println(calculator.add("1,5"));
//        System.out.println(calculator.add("1\n2,3"));
        System.out.println(calculator.add("//;\n1;2"));
    }
}