public class Reverse {
    public static void main(String[] args) {
        int num = 25547;

        int temp = 0;
        while(num>0){
          int rem  = num % 10;
           num/=10;
           temp =temp * 10 + rem;


        }
        System.out.println(temp);

    }
    
}
