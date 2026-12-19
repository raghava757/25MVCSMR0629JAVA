package week2;

class baby{
    String name;
    int age;

    baby(String name){
        this.name = name;
    }
    void cry(){
        System.out.println("baby crying");
    }
}

public class babyEX {
    public static void main(String[] args) {
        baby obj =  new baby("chimtu");
        System.out.println(obj.name);
    }
}
