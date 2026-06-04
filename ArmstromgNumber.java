public class ArmstromgNumber {
    public static void main(String [] args){
        int num = 13;
        int temp = num;
        int n = num;
        int sum = 0;
        int count = 0;
        while (temp > 0){
            temp = temp / 10;
            count++;
        }
       while (n > 0){
           int rem = n % 10;
           sum = (int) (sum + Math.pow(rem,count));
           n = n / 10;
       }
       if (num == sum){
           System.out.println("Amstrong Number ");
       }else {
           System.out.println("Not a Armstrong Number");
       }
        System.out.println(sum);
    }
}
