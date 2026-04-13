/*Example : 
Input String : DeeP
Output : 2 (number of lowercase letters) */

import java.util.*;

public class Solution3 {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();

        int count=0;

        for(int i=0; i<str.length();i++){
            if(str.charAt(i)>='a' && str.charAt(i)<='z'){
                count++;
            }
        }

        System.out.print(count);

    }
}
