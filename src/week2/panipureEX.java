package week2;

class chatbandar{
    chatbandar(){
        System.out.println("constructor is called");
    }
    int puri;
    int katlet;

    void katletMaking(){
        System.out.println(katlet);
    }
    void puriMaking(){
        System.out.println(puri);
    }
}
public class panipureEX {
    public static void main(String[] args) {
        chatbandar obj = new chatbandar();
        obj.puri = 10;
        obj.katlet = 15;

        obj.katletMaking();
        obj.puriMaking();
    }
}
