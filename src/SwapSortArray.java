import java.util.Arrays;

public class SwapSortArray {
    public static void main(String[] args) {
        int[] arr = {0, 4, 5, 1, 2, 3};

        // Bubble sort using swapping
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        // Print the sorted array
        System.out.println(Arrays.toString(arr));
    }
}
