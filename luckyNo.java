import java.util.Scanner;

public class luckyNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 4 digit number");
        double number = sc.nextDouble();
        int sum = 0;
        while(number > 0){
            double temp = number%10;
            if(temp <=0){
                System.out.println("Invalid number");
                return ;
            }
            sum+=temp;
            number = number/10;
        }
         
        if(sum%3 == 0 || sum%5 == 0 || sum%7 == 0){
            System.out.println("Its a lucky number");
           
        }else{
            System.out.println("Not a lucky number");
        }


    }
}
