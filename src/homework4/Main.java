package homework4;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        int elements;
//        System.out.println("Введите количество элементов массива: ");
//        elements = scanner.nextInt();
//        int[] mass = new int[elements];
//
//        System.out.println("Заполнить массив случайными числами? 1. Да 2. Нет");
//        int choice = scanner.nextInt();
//        switch (choice) {
//            case 1 -> fillWithRandom();
//            case 2 -> fillInManually();
//        }

        System.out.println("Номер задания: ");
        int number = scanner.nextInt();

        switch (number) {
            case 1 -> task1();
            case 2 -> task2();
            case 3 -> task3();
            case 4 -> task4();
            case 5 -> task5();
            case 6 -> task6();
            case 7 -> task7();
        }

    }

//    private static void fillWithRandom() {
//
//        for (int i; i < mass.lenght; i++) {
//
//        }
//    }
//
//    private static void fillInManually() {
//
//    }

    private static void task1() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        for (int i = 0; i < elements; i++) {
            mass[i] = (int) (Math.random() * 100) ;
            System.out.println(mass[i]);
        }

        System.out.println("Массив выведен в прямом порядке.");

        for (int i = elements-1; i >= 0; i--) {
            System.out.println(mass[i]);
        }

        System.out.println("Массив выведен в обратном порядке.");
    }



    private static void task2() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        for (int i = 0; i < elements; i++) {
            mass[i] = (int) (Math.random() * 100) ;
            System.out.println(mass[i]);
        }

        int min = mass[0];
        for (int x: mass) {
            if (x < min) {
                min = x;
            }
        }

        System.out.println("Минимальный элемент: " + min);

        int max = mass[0];
        for (int y: mass) {
            if (y > max) {
                max = y;
            }
        }

        System.out.println("Максимальный элемент: " + max);
    }



    private static void task3() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        for (int i = 0; i < elements; i++) {
            mass[i] = (int) (Math.random() * 100) ;
            System.out.println(mass[i]);
        }

        int indexOfMin = 0;
        for (int pos1 = 0; pos1 < elements; pos1++) {
            if (mass[pos1] < mass[indexOfMin]) {
                indexOfMin = pos1;
            }
        }

        System.out.println("Индекс минимального элемента: " + indexOfMin);

        int indexOfMax = 0;
        for (int pos2 = 0; pos2 < elements; pos2++) {
            if (mass[pos2] > mass[indexOfMax]) {
                indexOfMax = pos2;
            }
        }

        System.out.println("Максимальный элемент: " + indexOfMax);
    }



    private static void task4() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < elements; i++) {
            mass[i] = input.nextInt();
        }
        System.out.println("Массив: " + Arrays.toString(mass));

        int zeroElements = 0;
        for (int x: mass) {
            if (x == 0) {
                zeroElements++;
            }
        }

        if (zeroElements > 0) {
            System.out.println("Количество нулевых элементов: " + zeroElements);
        } else {
            System.out.println("Нулевых элементов нет.");
        }

    }



    private static void task5() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < elements; i++) {
            mass[i] = input.nextInt();
        }
        System.out.println("Массив: " + Arrays.toString(mass));


        for (int i = 0; i < elements/2; i++) {
            int tempPos = mass[i];
            mass[i] = mass[elements - 1 - i];
            mass[elements - 1 - i] = tempPos;
        }
        System.out.println("Измененный массив: " + Arrays.toString(mass));

    }



    private static void task6() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < elements; i++) {
            mass[i] = input.nextInt();
        }
        System.out.println("Массив: " + Arrays.toString(mass));


        boolean flag = true;
        for (int i = 0; i < elements - 1; i++) {
            if (mass[i] >= mass[i + 1]) {
                flag = false;
                break;
            }
        }
        if (flag == true) {
            System.out.println("Массив является строго возрастающей последовательностью");
        } else {
            System.out.println("Массив не является строго возрастающей последовательностью");
        }

    }



    private static void task7() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число элементов массива: ");
        int elements = input.nextInt();

        int[] mass = new int[elements];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < elements; i++) {
            mass[i] = input.nextInt();
        }
        System.out.println("Массив: " + Arrays.toString(mass));

        StringBuilder sb = new StringBuilder();
        for (int x : mass) {
            sb.append(x);
        }
        String result = sb.toString();
        int number = Integer.parseInt(result) + 1;

        System.out.println("Получившееся число, а не массив " + number);
    }
}
