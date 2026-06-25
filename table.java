import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 0;
        for(int i = 1; i<=10; i++){
              temp = n * i;
              System.out.println(temp);
        }
    }
    
}
