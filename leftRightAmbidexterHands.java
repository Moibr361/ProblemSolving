import java.util.Scanner;

public class leftRightAmbidexterHands {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int r=sc.nextInt();
        int a=sc.nextInt();

        if (l > r) {
            int temp = l;
            l = r;
            r = temp;
        }

        int diff = r - l;

        if (a <= diff) {
            System.out.println((l + a) * 2);
        } else {
            a -= diff;
            l = r;

            l += a / 2;
            r += a / 2;

            System.out.println(l + r);
        }

    }
}



