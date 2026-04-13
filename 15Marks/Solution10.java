import java.util.*;

public class Solution10 {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      
      int n=sc.nextInt();

      int temp=n;
      int sum=0;
      int digit;

      while(temp>0){
        digit=temp%10;
        sum=sum+digit;
        temp=temp/10;
      }

      if(sum%3==0){
        System.out.println("True");
      }else{
        System.out.println("False");
      }

      
    }
}
