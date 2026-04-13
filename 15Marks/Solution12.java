import java.util.*;

public class Solution12 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isroot = false;
        for (int i = 1; i <= n; i++) {
            if (i * i == n) {
                isroot = true;
            } else {
                continue;
            }
        }
        if (isroot) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}