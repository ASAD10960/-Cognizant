import java.util.Scanner;

public class palindrom {

    static boolean isPalindrom(int n){
     int current = n;  
      int rev = 0;
       while(n>0){
        int temp = n%10;
        rev = rev*10+temp;
        n =n/10;
       }
       if(rev==current){
        return true;
       }
       return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inter a number to check palindrom");
        int n = sc.nextInt();
        if(n<0){
            System.out.println("its invalid gandu");
        }
        if(isPalindrom(n)){
            System.out.println("its a palindrom");
        }else{
            System.out.println("Not a palindrom");
        }
    }
}
