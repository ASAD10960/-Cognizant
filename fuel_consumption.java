import java.util.Scanner;

public class fuel_consumption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of litter to fill the tank:");
        int desiel = sc.nextInt();
        System.out.print("Enter the distance covered:");
        int distance = sc.nextInt();
        if(desiel == 0 || distance==0){
           System.out.println("is invalid input");
           return;
        }
        double liter_per100 = ((double)desiel/distance)*100;
        double miles_perGallon = (distance*0.6214)/(desiel*0.2642) ;
         System.out.printf("Liters/100KM: %.2f%n", liter_per100);
         System.out.printf("miles_perGallon: %.2f%n", miles_perGallon);

    }
}
