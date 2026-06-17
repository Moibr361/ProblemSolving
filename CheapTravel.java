import java.util.Scanner;

public class CheapTravel {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n,m,a,b,an,mn,mn1,cost;

        n=sc.nextInt();
        m=sc.nextInt();
        a=sc.nextInt();
        b=sc.nextInt();

        an=n*a;
        mn=(n/m)*b+(n%m)*a;
        mn1=((n+m-1)/m)*b;

        cost=Math.min(Math.min(an,mn),mn1);

        System.out.println(cost);

    }
}
