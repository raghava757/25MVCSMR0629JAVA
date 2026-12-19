package week4;

class Dad{
    void assest(){
        System.out.println("250000");
    }
}

class Brother extends Dad {
    void assest(){
        System.out.println("500000");
    }
}

class Sister extends Dad{
    void assest(){
        System.out.println("no assest");
    }
}

public class FamilyAsset {
    public static void main(String[] args) {

        Dad obj1 = new Dad();
        Brother obj2 = new Brother();
        Sister obj3 = new Sister();


        obj1.assest();
        obj2.assest();
        obj3.assest();
    }
}
