import java.util.Scanner;

public class YaroslavAndPermutations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int array[] = new int [n];
        for(int i=0; i<n ;i++){
            array[i]=sc.nextInt();
        }
        int result=0;

        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(array[i]==array[j]){
                    count++;
                }

                if(count>result){
                    result =count;
                }
            }

        }
        if( n%2 == 0){
            if(result<=n/2){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }else{
            if(result<=(n/2)+1){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
    }
}
