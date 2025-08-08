import java.util.ArrayList;

class Solution {
    public static ArrayList<Integer> fillArrayList(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int values : arr) {
            list.add(values);
        }
        return list;
    }
}

class Solution2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        ArrayList<Integer> list2 = Solution.fillArrayList(arr);

        for (int number : list2) {
            System.out.print(number);
        }
    }
}
