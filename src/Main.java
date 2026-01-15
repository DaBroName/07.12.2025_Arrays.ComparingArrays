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
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = inputArray2[i] * 0.13;
        }
        System.out.print("inputArray2: ");
        for (int arr : inputArray2) {
            System.out.printf(arr + " ");
        }
        System.out.println(" ");
        System.out.print("outputArray2: ");
        for (double arr : outputArray2) {
            System.out.printf(arr + " ");
        }
        System.out.println(" ");

        System.out.println("Задание 3");
        int[] inputArray3 = {7800, 6000, 4000, 5000, 6000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        for (int i = 0; i < inputArray3.length; i++) {
            outputArray3[i] = inputArray3[i] > 5000;
        }
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));

        System.out.println("Задание 4");
        int[] inputArray4 = {1500, 3000, -500, 2300, 2100};
        boolean outputArray4 = true;

        // просрочка
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4 = false;
                break; // Прекращаем проверку при первом отрицательном значении
            }
        }
        System.out.print("inputArray4: ");

        for (int i = 0; i < inputArray4.length; i++) {
            System.out.print(inputArray4[i]);
            if (i < inputArray4.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ");
        System.out.println("outputArray4: " + outputArray4);

        System.out.println("Задание 5");

        int[] inputArray5 = {2000000, -50000, 0, 3100000, -110000};
        int outputArray5 = 0;
        for (int r : inputArray5) {
            if (r > 0) {
                outputArray5++;
            }
        }
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + outputArray5);
    }
}