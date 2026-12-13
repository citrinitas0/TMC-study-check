package homework5;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Номер задания: ");
        int number = scanner.nextInt();
        switch (number) {
            case 1 -> task1();
            case 2 -> task2();
            case 3 -> task3();

        }
    }



    private static void task1() {
        Random random = new Random();

        int[][] array = new int[5][4];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = random.nextInt(100);
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        Scanner input = new Scanner(System.in);

        System.out.println("Введите число для добавления: ");
        int addNumber = input.nextInt();

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] += addNumber;
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static void task2() {
        char[][] array = new char[8][8];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
//                if ((i + j) % 2 == 0) {
//                    array[i][j] = 'W';
//                } else {
//                    array[i][j] = 'B';
//                }
                array[i][j] = ((i + j) % 2 == 0) ? 'W' : 'B';
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        //System.out.println(Arrays.deepToString(array));
    }

    private static void task3() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число n: ");
        int n = input.nextInt();

        System.out.println("Введите число n: ");
        int m = input.nextInt();

        int[][] twoDimArray = new int[n][m];

        int value = 0;
        for (int i = 0; i < twoDimArray.length; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < twoDimArray[i].length; j++) {
                    twoDimArray[i][j] = value++;
                }
            } else {
                for (int j = twoDimArray[i].length - 1; j >= 0; j--) {
                    twoDimArray[i][j] = value++;
                }
            }
        }

        for (int i = 0; i < twoDimArray.length; i++) {
            for (int j = 0; j < twoDimArray[i].length; j++) {
                System.out.print(twoDimArray[i][j] + " ");
            }
            System.out.println();
        }
        
    }

}
