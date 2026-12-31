import java.util.Scanner;

public class incrementSalary {
    static double incrementedSalary(long salary, float rating){
        double newSalary = salary;
        if(rating >=1 && rating <= 3 ){
            newSalary = salary+(salary*0.10);
        }else if(rating >= 3.1f && rating <= 4){
            newSalary = salary+(salary*0.25);
        }else if(rating >= 4.1f && rating <=5){
            newSalary = salary+(salary*0.30);
        }else{
            System.out.println("eror occured");
        }
        return newSalary;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the salary");
        long salary = sc.nextLong();
        System.out.println("Enter the apprisal rating");
        float rating =  sc.nextFloat();
        if(salary < 0 || rating < 0 || rating > 5){
            System.out.println("Invalid input");
            return;
        }
        double newSalary = incrementedSalary(salary, rating);
        System.out.println(newSalary);


    }
}
