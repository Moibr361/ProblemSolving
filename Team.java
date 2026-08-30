import java.util.Scanner;

public class Team {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            int c=sc.nextInt();
            int r=sc.nextInt();

            if(x==1 && c==1 && r==1){
                count++;
            }else if(x==1 && c==1){
                count++;
            }else if(x==1 && r==1){
                count++;
            }else if(r==1 && c==1){
                count++;
            }
        }
        System.out.println(count);
    }
}
