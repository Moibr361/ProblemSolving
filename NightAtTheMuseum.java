import java.util.Scanner;

public class NightAtTheMuseum {

    public class test {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int start = 97;
            int count = 0;
            String exhibit = sc.next();
            for (int i = 0; i < exhibit.length(); i++) {
                int result = Math.abs(exhibit.toCharArray()[i] - start);
                if (result <= 13) {
                    count += result;
                } else {
                    count += (26 - result);
                }
                start = exhibit.toCharArray()[i];
            }
            System.out.println(count);

        }
    }
 }
