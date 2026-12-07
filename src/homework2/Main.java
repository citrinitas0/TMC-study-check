package homework2;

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
        }
    }



    private static void task1() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число: ");
        int n = input.nextInt();
        if (n%2 != 0) {
            System.out.println("Число нечетное.");
        } else if (n == 0) {
            System.out.println("Число ноль.");
        } else
            System.out.println("Число четное.");
    }

    private static void task2() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число t: ");
        int t = input.nextInt();
        if (t>-5) {
            System.out.println("Warm");
        } else if (t <= -5 && t > -20) {
            System.out.println("Normal");
        } else if (t <= -20) {
            System.out.println("Cold");
        }
    }

    private static void task3() {
        for (int x = 10; x <= 20; x++) {
            System.out.println(Math.pow(x, 2));
        }
    }

    private static void task4() {
        int y = 0;
        do {
            y+=7;
            System.out.print(y + " ");
        } while (y < 98);
    }

    private static void task5() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите положительное число: ");
        int z = input.nextInt();
        if (z < 1) {
            System.out.println("Число не положительное."); //Необходима проверка!
        } else {
            int z2 = z;
            for (int i = 0; i < z2; i++){
                z+=i;
            }
            System.out.println(z);
        }

    }
}

