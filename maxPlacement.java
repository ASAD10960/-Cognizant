import java.util.Scanner;

public class maxPlacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of student placed in cse: ");
        int CSE = sc.nextInt();
        System.out.print("Enter the no of student placed in ECE: ");
        int ECE = sc.nextInt();
        System.out.print("Enter the no of student placed in MECH: ");
        int MECH = sc.nextInt();
        if(CSE < 0 || ECE < 0 || MECH < 0){
            System.out.println("INVALID INPUT");
            return;
        }else if(CSE==ECE && ECE== MECH){
              System.out.println("No department get highest placement");
              return;
        }else{
            int max = Math.max(CSE, Math.max(ECE, MECH));
            System.out.println("Highest placement");
            if(CSE == max){
               System.out.println("CSE:" + max);
            }
            if(ECE == max){
               System.out.println("ECE:" + max);
            }
            if(MECH == max){
               System.out.println("MECH:" + max);
            }

        }


    }
}
