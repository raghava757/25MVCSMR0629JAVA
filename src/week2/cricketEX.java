package week2;

class cricket{
    int over;

    void bowling(){
        System.out.println("bumrah is bowling");
    }
}
public class cricketEX {
    public static void main(String[] args) {
        cricket obj = new cricket();
        obj.over = 20;
        obj.bowling();
    }
}
