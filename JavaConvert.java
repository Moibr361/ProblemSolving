import java.util.Scanner;

public class JavaConvert {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        String converted=Integer.toString(n);

            if(n==Integer.parseInt(converted)){
                System.out.println("Good job");
            }else{

            System.out.println("Wrong answer");

            }
    }
}
