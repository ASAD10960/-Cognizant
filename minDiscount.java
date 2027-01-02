import java.util.ArrayList;
import java.util.Scanner;

public class minDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of product");
        int n = sc.nextInt();
        System.out.println("Enter product details :");
        sc.nextLine();
        int minDis = Integer.MAX_VALUE;
        ArrayList<String>product = new ArrayList<>();
        for(int i = 0;i<n;i++){
            String[]item = sc.nextLine().split(",");

            String name = item[0].trim();
            int price = Integer.parseInt(item[1].trim());
            int persentage = Integer.parseInt(item[1].trim());

            int discount = (price*persentage)/100;
            if(discount < minDis){
                minDis = discount;
                product.clear();
                product.add(name);
            }else if(discount==minDis){
                product.add(name);
            }
        }
        for(String name : product ){
            System.out.println(name);
        }
    }
}
