package week5;

class sherni{
    void eatingGame(){
        System.out.println("sherni won");
    }
}

class puliBidda extends sherni{
    void eatingGame(){
        System.out.println("pullibidda won");
    }
    void ludoGame(){
        System.out.println("pullibidda won");
    }

}

public class RuntimePolymorphismEX {
    public static void main(String[] args) {
        sherni obj = new puliBidda();
        obj.eatingGame();

        puliBidda obj1 = new puliBidda();
        obj1.ludoGame();
    }
}
