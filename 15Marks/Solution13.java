import java.util.*;
public class Solution13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        if(Math.sqrt(n)*Math.sqrt(n)==n){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
