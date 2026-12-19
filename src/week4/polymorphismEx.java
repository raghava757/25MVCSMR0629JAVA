package week4;

class r_dad {
    void laddu(){
        System.out.println("r_dad won");
    }
}

class r extends r_dad{
    void laddu(){
        System.out.println("r won");
    }
    void jumka(){
        System.out.println("jumka");
    }
}

public class polymorphismEx {
    public static void main(String[] args) {
        r obj = new r();
        obj.jumka();

    }
}
/*
r_dad obj = new r();
reference    actual objact
Compiletime  polymorphism (method overloading)
runtime Polymorphsim (method over ridding )
 */