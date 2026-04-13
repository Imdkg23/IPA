import java.util.*;

public class Solution2 {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        Course arr[]=new Course[4];

        for(int i=0; i<4; i++ ){

        int a= sc.nextInt(); sc.nextLine();
        String b=sc.nextLine();
        String c=sc.nextLine();
        int d=sc.nextInt(); sc.nextLine();
        int e=sc.nextInt(); sc.nextLine();

        arr[i]=new Course(a,b,c,d,e);

        }

        

        




    }

    public static int findAvgOfQuizByAdmin(Course arr[],String courseAdmin ){

        int sum=0, count=0;
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i].getCourseAdmin().equalsIgnoreCase(courseAdmin))
			{
				sum = sum+arr[i].getQuiz();
				count++;
			}
		}
		if(count>0)
		{
			int avg = sum/count;
			return avg;
		}
		else
		{
			return 0;
		}
    }

    public static Course [] sortCourseByHandsOn(){

        return null;
    }
}

class Course{
    int courseId;
    String courseName;
    String courseAdmin;
    int quiz;
    int handson;

    public Course(int courseId,String courseName,String courseAdmin,int quiz,int handson){
        this.courseId=courseId;
        this.courseName=courseName;
        this.courseAdmin=courseAdmin;
        this.quiz=quiz;
        this.handson=handson;
    }

    public int getCourseId(){
        return courseId;
    }
    public void setCourseId(int courseId){
        this.courseId=courseId;
    }

    public String getCourseName(){
        return courseName;
    }
    public void setCourseName(String courseName){
        this.courseName=courseName;
    }

    public String getCourseAdmin(){
        return courseAdmin;
    }
    public void setCourseAdmin(String courseAdmin){
        this.courseAdmin=courseAdmin;
    }

    public int getQuiz(){
        return quiz;
    }
    public void setQuiz(int quiz){
        this.quiz=quiz;
    }

    public int getHandson(){
        return handson;
    }
    public void setHandson(int handson){
        this.handson=handson;
    }

    
}
