/* Example :
input : 1234
Output : True (if no. of even digits in the number is more than 2 print true else false)
 */

import java.util.*;
public class Solution16 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int digit;
        int count=0;

        while(n!=0){
            digit=n%10;

            if(digit %2==0){
                count ++;
            }
            n=n/10;
        }
        if(count>2){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
