package week4;

class maths{
    int add(int a,int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a+ b + c;
    }
}

public class compiletime {
    public static void main(String[] args) {
        maths obj = new maths();
        System.out.println(obj.add(10,20)); //30
        System.out.println(obj.add(10,20,30)); //60
    }
}
