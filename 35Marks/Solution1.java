import java.util.*;

public class Solution1 {
    public static void main(String [] args){

        Scanner sc= new Scanner(System.in);

        TravelAgencies arr[]= new TravelAgencies[4];

        for(int i=0; i<4; i++){
            int a=sc.nextInt(); sc.nextLine();
            String b=sc.nextLine();
            String c=sc.nextLine();
            int d=sc.nextInt(); sc.nextLine();
            boolean e=sc.nextBoolean();

            arr[i]=new TravelAgencies(a,b,c,d,e);

        }

    }
}

class TravelAgencies{
    int regNo;
    String agencyName;
    String pakageType;
    int price;
    boolean flightFacility;

    public TravelAgencies(int regNo,String agencyName,String pakageType,int price,boolean flightFacility){
        this.regNo=regNo;
        this.agencyName=agencyName;
        this.pakageType=pakageType;
        this.price=price;
        this.flightFacility=flightFacility;
    }

    public int getRegNo(){
        return regNo;
    }

    public String getAgencyName(){
        return agencyName;
    }

    public String getPackageType(){
        return pakageType;
    }

    public int getPrice(){
        return price;
    }

    public boolean getFlightFacility(){
        return flightFacility;
    }
}
