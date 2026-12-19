package week2;

class vishwa{
    vishwa(){
        System.out.println("constructor is called ");
    }

    int students;
    int teachers;

    void teaching(){
        System.out.println(teachers);
    }

}
public class mallareddyEX {
    public static void main(String[] args) {
        vishwa clg = new vishwa();
        clg.teachers = 55;
        clg.teaching();
    }
}
