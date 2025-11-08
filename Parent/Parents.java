package Parent;

public class Parents {
    protected int a;

    public Parents() {
        this.a = 0;
    }

    public Parents(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println("a: " + a);
    }
}