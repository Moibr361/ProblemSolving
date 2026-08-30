import java.util.Scanner;

public class GoodNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int count=0;
        int result=0;
        for(int i=0;i<n;i++){
            String value=sc.next();
            for(int x=0;x<value.length();x++){
                count=0;
                for(int j=0;j<=k;j++){
                    if(value.contains(String.valueOf(j))) {
                        count++;

                    }
                }

            }
            if(count==k+1){
                result++;
            }
        }
        System.out.println(result);
    }
}
