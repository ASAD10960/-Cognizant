import java.util.Scanner;

public class High_Speed_Test_Track {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long arr[] = new long[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextLong();
        }
        int x = sc.nextInt();
        double s = sc.nextDouble();
        
        long second = Math.round(s*60);
        long acc = arr[x-1];

        long distance = acc *(second*(second + 1)/2);

        System.out.println(distance);
        sc.close();


    }
}
