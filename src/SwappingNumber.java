import java.util.Arrays;

public class SwappingNumber {
    public void Swap(int [] arr){
        int left =0; int right =0; int n = arr.length-1;




        while (right<n){
            int tempt =arr[right];
            arr[right]=arr[n];
            arr[n] =tempt;
          right++;


        }
        System.out.println(Arrays.toString(arr));

    }

}
class SolvingPrg{
    public static void main(String[] args) {
        int[] arr={0,3,2,5,7};
        SwappingNumber swappingNumber = new SwappingNumber();
        swappingNumber.Swap(arr);
    }
}
