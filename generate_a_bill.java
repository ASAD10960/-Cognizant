// import java.util.Scanner;

// public class generate_a_bill {
//     public static void main(String[] args){
//      Scanner sc = new Scanner(System.in);
//       System.out.println("Enter no of pizza");
//       double no_of_pizza = sc.nextDouble();
//       System.out.println("Enter no of puff");
//       double no_of_puff = sc.nextDouble();
//       System.out.println("Enter no of cold drink");
//       double no_of_cd = sc.nextDouble();

//      double total = (no_of_pizza*100) + (no_of_puff*20) + (no_of_cd*10);
//      System.out.println("no_of_pizza : " + no_of_pizza);
//      System.out.println("no_of_puff: " + no_of_puff);
//      System.out.println("no_of_cd: " + no_of_cd);
//      System.out.println("Total price: "+ total);
//     }
// }

import java.util.Scanner;

public class generate_a_bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] items = {"pizza", "puff", "cold drink"};
        int[] prices = {100, 20, 10};
        int[] qty = new int[items.length];
        int total = 0;

        for (int i = 0; i < items.length; i++) {
            System.out.print("Enter no of " + items[i] + ": ");
            qty[i] = sc.nextInt();
            total += qty[i] * prices[i];
        }

        for (int i = 0; i < items.length; i++) {
            System.out.println(items[i] + " : " + qty[i]);
        }
        System.out.println("Total price: " + total);
        sc.close();
    }
}