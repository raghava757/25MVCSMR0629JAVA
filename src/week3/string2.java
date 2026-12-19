package week3;

public class string2 {

    public static void main(String[] args) {

        String a = "Raghava";
        String d = "Raghava";
        String b = new String("Raghava");
        String c = new String("Raghava");

        System.out.println(a.equals(b));
        System.out.println(a==b);
        System.out.println(b==c);
        System.out.println(a==d);


    }
}


/*
String is immutable , it creates new object
ways to create object

1) String Literal:- SCP
2) new keyword:- HEAP

== checks address reference
.equal checks content value

when string created with  a new keyword it has 2 things
1)first it checks wheather the name is present in SEP or not
    if not it will create name in SCP then it will create in HEAP
2)has same connection with SCP

.inter()-->gives reference of a SCP address
 */