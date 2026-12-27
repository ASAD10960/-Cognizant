import java.util.Scanner;

public class palindrom_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(isPalindrom(x));

    }
    public static boolean isPalindrom(int x){
        if(x<0 || (x%10==0 && x!=0)) {
             return false;
        }
           
          int original = x;
          int reverse = 0;
          while(x>0){
            int digit = x%10;
            reverse = reverse*10+digit;
            x/=10;
          }
          return original==reverse;
    }
}
