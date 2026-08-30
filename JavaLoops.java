import java.util.Scanner;

public class JavaLoops {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0;i<t ;i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            int result = a ; // every time it adds (dont initialize it zero)

            for (int j = 0 ; j < n ; j++) {

                result += Math.pow(2, j) * b ;

                System.out.print(result+ " ");
            }
            System.out.println();

        }
        sc.close();
    }

}

