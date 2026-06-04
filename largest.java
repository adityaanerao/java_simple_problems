public class largest {
    public static void main(String [] args){
        int[] arr = {20,21,44,46,57};
        int max = arr[0];
        for (int i = 1;i <= arr.length - 1;i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
