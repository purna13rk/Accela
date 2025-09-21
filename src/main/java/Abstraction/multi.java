package Abstraction;

public class multi extends Abstract implements interfaceclass{
    @Override
    public void inter1() {
        System.out.println("Inter1");
    }

    @Override
    public void inter() {
        System.out.println("inter");
    }

    @Override
    public void hello1() {
        System.out.println("hello1");
    }

    @Override
    public void hello() {
        System.out.println("hello");
    }

    public static void main(String[] args) {
        multi m= new multi();
        m.hello();
        m.hello1();
        m.inter();
        m.inter1();
    }
}
