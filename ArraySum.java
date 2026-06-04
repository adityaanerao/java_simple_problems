public class ArraySum {
    public static void main(String [] args){
        int [] arr = {1,5,6,9};
        int sum = 0;
        for (int i = 0;i <= arr.length - 1; i++){
            sum = sum + arr[i];
        }
        System.out.println(sum);
    }
}
