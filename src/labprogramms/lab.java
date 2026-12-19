package labprogramms;
class student_info{
    int Id;
    String Name;
    String Course;
    int fee;

    student_info(int id,String Name,String Course,int fee){
        this.Id=id;
        this.Name=Name;
        this.Course=Course;
        this.fee=fee;
    }

    void display(){
        System.out.println("Id : "+Id);
        System.out.println("Name : "+Name);
        System.out.println("Course : "+Course);
        System.out.println("fee : "+fee);
        System.out.println("-----------------------------");

    }
}

public class lab {
    public static void main(String[] args) {
        student_info s1= new student_info(1,"Raghava","AIML",500000);
        student_info s2= new student_info(2,"Mahi","DS",79000);
        student_info s3= new student_info(3,"Remo","ECE",65000);

        s1.display();
        s2.display();
        s3.display();
    }
}