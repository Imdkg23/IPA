import java.util.*;

public class Solution11 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        String arr[]=str.split(" ");
        
        String max_len="";

        for(int i=0; i<arr.length; i++){
            if(arr[i].length()>arr[0].length()){
                max_len=arr[i];
            }
        }

    System.out.println(max_len);    
        
    }
}
