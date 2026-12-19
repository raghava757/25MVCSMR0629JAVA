package week4;

class HOD{
    void event(){
        System.out.println("no event");
    }
}
class Principal extends HOD{
    void event(){
        System.out.println("event grant");
    }
}

public class polymorphisimEX2 {
    public static void main(String[] args) {
        HOD obj = new Principal();
        obj.event();
    }
}
