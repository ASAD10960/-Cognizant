import java.util.Scanner;

public class discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of ticket: ");
        int ticket = sc.nextInt();
        if(ticket < 5 || ticket > 40){
            System.out.println("Ticket is min of 5 and max of 40");
            return ;
        }

        System.out.println("Do you have coupan :");
        char coupan = sc.next().toLowerCase().charAt(0);

        System.out.println("Do you have refreshment :");
        char refreshment = sc.next().toLowerCase().charAt(0);

        System.out.println("Do you have circle :");
        char circle = sc.next().toLowerCase().charAt(0);

        double cost = 0;

        if(circle == 'k'){
            cost = ticket*75;
        }else if(circle == 'q'){
            cost = ticket*150;
        }else{
            System.out.println("Invalid input");
            return;
        }

        if(ticket > 20){
            cost = cost - (cost*0.10);
        }
        if(coupan == 'y'){
            cost = cost - (cost*0.02);
        }
        if(refreshment == 'y'){
            cost =cost + ticket*50;
        }

        System.out.printf("Ticket cost:%.2f%n", cost);
        sc.close();
    }
}
