package homework1;

import java.util.Scanner;

public class Main {
    public static void main (String[] argv) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Номер задания: ");
        int number = scanner.nextInt();
        switch (number) {
            case 1 -> task1();
            case 2 -> task2();
            case 3 -> task3();
            case 4 -> task4();
            case 5 -> task5();
            case 6 -> task6();
        }
    }



    private static void task1() {
        int a;
        int b = 10;
        int c = 1;
        System.out.println("a = " + (b+c-1)/2);
    }

    private static void task2() {
        int n = 13;
        int n1 = n/10;
        int n0 = n - n1*10;
        int res = n0 + n1;
        System.out.println("Сумма цифр " + res);
    }

    private static void task3() {
        int n = 114;
        int n2 = n/100;
        int n1 = (n-n2*100)/10 ;
        int n0 = n-n2*100-n1*10 ;
        int res = n1+n2+n0;
        System.out.print("Результат " + res);
    }

    private static void task4() {
        double n = 13.6;
        int res = (int)n;
        System.out.print("n = " + res);
    }

    private static void task5() {
        int q = 100;
        int w = 7;
        int res = q/w;
        int ost = q%w;
        System.out.print("Результат деления = " + res );
        System.out.print(" остаток = " + ost );
    }

    private static void task6() {
        int a = 10;
        int b = 20;
        int x = a;
        int y = b;
        b = x;
        a = y;
        System.out.println(a);
        System.out.println(b);
    }
}