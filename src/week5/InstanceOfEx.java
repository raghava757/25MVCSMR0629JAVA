package week5;

class ammama{

}

class amma extends ammama{

}
class son extends amma{

}

public class InstanceOfEx {
    public static void main(String[] args) {
        son obj = new son();
        System.out.println(obj instanceof son);
        System.out.println(obj instanceof ammama);
        System.out.println(obj instanceof amma);

        ammama obj1 = new amma();
        System.out.println();
        System.out.println(obj1 instanceof son);
        System.out.println(obj1 instanceof ammama);
        System.out.println(obj1 instanceof amma);

    }
}
