/*Example : MyNameIsDeep
Output: MNmIDe
 */

import java.util.*;

public class Solution9 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        String nstr="";

        for(int i=0; i<str.length();i=i+2){
            nstr=nstr+str.charAt(i);
        }
        System.out.println(nstr);
    }
}
