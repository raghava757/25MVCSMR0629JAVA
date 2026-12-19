package week3;

class student{
    int id ;
    String name;

    public student() {
    }

    public student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    void display(){
        System.out.println(id);
        System.out.println(name);
    }
}


public class studentEX {
    public static void main(String[] args) {
        student obj1 = new student();
        student obj2 = new student(1,"raghava");


        obj1.display();
        obj2.display();

    }
}
