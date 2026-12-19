package week4;

class R_Dad{
    int height(){
        return 510;
    }
}
class R extends R_Dad{
    int height(){
        return 6;
    }
}




public class FamilyEx {
    public static void main(String[] args) {
        R obj = new R();
        System.out.println(obj.height());

    }
}
