import java.util.Scanner;

public class season {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Month: ");
        int month = sc.nextInt();
        if(month < 0 || month > 12){
            System.out.println("Invalid input");
            return;
        }
        if(month>= 3 && month <=5){
            System.out.println("Spring");
        }
        else if(month>= 6 && month <=8){
            System.out.println("Summer");
        }
        else if(month>= 9 && month <=11){
            System.out.println("Autmn");
        }
        else{
            System.out.println("Winter");
        }
        
    }
}
