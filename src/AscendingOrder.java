import java.util.Arrays;

public class AscendingOrder {

        public void sort012(int[] arr) {
            int low = 0, mid = 0, high = arr.length - 1;

            while (mid <= high) {
                switch (arr[mid]) {
                    case 0: // Swap arr[low] and arr[mid]
                        int temp0 = arr[low];
                        arr[low] = arr[mid];
                        arr[mid] = temp0;
                        low++;
                        mid++;
                        break;
                    case 1:
                        mid++;
                        break;
                    case 2: // Swap arr[mid] and arr[high]
                        int temp2 = arr[mid];
                        arr[mid] = arr[high];
                        arr[high] = temp2;
                        high--;
                        break;
                }
            }

            System.out.println(Arrays.toString(arr));
        }
    }

    class solving {
        public static void main(String[] args) {
            int[] arr = {0, 1, 2, 0, 1, 2};
            AscendingOrder   solution = new AscendingOrder();
            solution.sort012(arr);

            int[] arr2 = {0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};
            solution.sort012(arr2);
        }
    }
