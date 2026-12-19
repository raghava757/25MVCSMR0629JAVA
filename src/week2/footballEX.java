package week2;

class football {
    football(){
        System.out.println("constructor is called");
    }
    int players;

    void kick(){
        System.out.println("playing");
    }
}
public class footballEX {
    public static void main(String[] args) {
        football obj = new football();
        obj.kick();

    }
}
