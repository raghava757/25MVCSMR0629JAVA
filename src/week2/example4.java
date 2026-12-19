package week2;

public class example4 {
    public static void main(String[] args) {
        math obj =new math();
        int result = obj.add(10,20);
        System.out.print(result);

    }
}
class math{
    int add(int a,int b){
        return a+b;
    }

}
