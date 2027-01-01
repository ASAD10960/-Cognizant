import java.util.HashSet;
import java.util.Scanner;

public class courseSelection {
    public static void main(String[] args) {
        Scanner sc  =  new Scanner(System.in);
        System.out.println("Enter number of cources :");
        int n = sc.nextInt();
        if(n<=0){
            System.out.println("Invaid number: ");
            return;
        }
        System.out.println("Enter course name :");
        HashSet<String>set = new HashSet<>();
        for(int i=0;i<=n;i++){
            set.add(sc.nextLine());
        }
        System.out.println("Enter the cource to be searched :");
        String course = sc.nextLine();
        if(set.contains(course)){
            System.out.println(course + ": this is avlaible here");
        }else{
            System.out.println("It doest contains this cource:");
        }
       
    }
}
