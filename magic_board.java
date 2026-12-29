import java.util.Scanner;

public class magic_board {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        for(int i = 0;i<input.length(); i+=2){
            int num = Integer.parseInt(input.substring(i, i+2));
            System.out.println(num + "-" + (char)num);

        }
        sc.close();
    }
}
