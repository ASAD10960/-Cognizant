import java.util.*;
public class Smallest_Even_Hop{

    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for(int i = 0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int hop = -1;
    for(int h = 1;h<n;h++){
        boolean allEven = true;
        for(int i =h;i<n;i+=h){
            if(arr[i]%2!=0){
                allEven = false;
                break;
            }
        }
        if(allEven){
            hop = h;
            break;
        }
    }

    System.out.println(hop);
    sc.close();
    }
}