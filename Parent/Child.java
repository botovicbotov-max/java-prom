package Parent;

public class Child extends Parents {
    private int b;

    public Child(int a, int b) {
        super(a);
        this.b = b;
    }

    public int sumProperties() {
        return this.a + this.b;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("b: " + b);
    }
}