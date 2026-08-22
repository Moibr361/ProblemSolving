import java.util.Scanner;

public class MashaAndTheBear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x= sc.nextLong();
        long y= sc.nextLong();
        if(1<=x && x<=y){
            System.out.println(y-x);
        }

    }
}
