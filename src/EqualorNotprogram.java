public class EqualorNotprogram {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int[] arr2 = {10, 20, 30, 40};
        boolean equal = true;

        if (arr.length == arr2.length) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != arr2[i]) {
                    equal = false;
                }
            }

            if (equal) {
                System.out.println(" arrays are equal");
            } else {
                System.out.println("two arrays are not equal");
            }
        }
    }
}
