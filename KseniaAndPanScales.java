import java.util.Scanner;

public class KseniaAndPanScales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String syntax = sc.next();
        String syntax2 = sc.next();
        int index = syntax.indexOf("|");
        String left = syntax.substring(0, index);// important
        String right = syntax.substring(index + 1);// important
        int diff = Math.abs(left.length() - right.length());

        if (diff > syntax2.length()) {
            System.out.println("Impossible");
            return;
        }

        int i = 0;

        if (left.length() < right.length()) {// important
            while (left.length() < right.length()) {
                left += syntax2.charAt(i++);
            }
        } else if (right.length() < left.length()) {// important
            while (right.length() < left.length()) {
                right += syntax2.charAt(i++);
            }
        }
        int remin=syntax2.length()-i;// important

        if(remin%2!=0){
            System.out.println("Impossible");
            return;
        }
        while(i<syntax2.length()) {// important
            left += syntax2.charAt(i++);
            right += syntax2.charAt(i++);
        }

            System.out.println(left+"|"+right);

    }

}
