import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        int[] inputArray1 = {140, 450, 300, 240, 570};
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        for (int i : inputArray1) {
            sum += i;
            if (i > max) {
                max = i;
            }
            if (i < min) {
                min = i;
            }
        }
        int average = sum / inputArray1.length;
        int[] outputArray1 = {sum, max, min, average};
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));

        System.out.println("Задание 2");
        int[] inputArray2 = {80000, 85400, 120000, 73000, 87000};
        double[] outputArray2 = new double[inputArray2.length];
        int index = 0;
        for (int value : inputArray2) {
            outputArray2[index] = value * 0.13;
            index++;
        }
        System.out.println("inputArray2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));

        System.out.println("Задание 3");
        int[] inputArray3 = {7800, 6000, 4000, 5000, 6000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int index1 = 0;
        for (int value : inputArray3) {
            outputArray3[index1] = value > 5000;
            index1++;
        }
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));

        System.out.println("Задание 4");
        int[] inputArray4 = {1500, 3000, -500, 2300, 2100};
        boolean[] outputArray4 = new boolean[1];
        outputArray4[0] = true;
        // просрочка
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4[0] = false;
                break; // Прекращаем проверку при первом отрицательном значении
            }
        }
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + Arrays.toString(outputArray4));

        System.out.println("Задание 5");
        int[] inputArray5 = {2000000, -50000, 0, 3100000, -110000}; // входной массив с прибылью
        int count = 0;
        // количество месяцев с прибылью
        for (int r : inputArray5) {
            if (r > 0) {
                count++;
            }
        }
        int[] outputArray5 = {count};
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("outputArray5: " +  Arrays.toString(outputArray5));
    }
}