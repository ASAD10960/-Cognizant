import java.util.Scanner;

public class primeInRange {

    static boolean checkPrime(int n){
            if(n<2){
                return false;
            }
            for(int i = 2;i*i<=n;i++){
                if(n%i==0){
                    return false;
                }
            }
            return true;
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int n1 = sc.nextInt();
        System.out.println("Enter 2nd number");
        int n2 = sc.nextInt();
        if(n1>n2 || n2-n1==0 ){
            System.out.println("Plz provide valid input");
            return;
        }
        for(int i = n1;i<=n2;i++){
            if(checkPrime(i)){
                System.out.print(i + " ");
            }
        }

}
}
