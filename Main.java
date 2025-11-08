import java.util.Scanner;
import Parent.Parents;
import Parent.Child;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Parents obj = defaultPerson(0);
        obj.print();

        Parents obj1 = defaultPerson(1);
        obj1.print();

        if (obj1 instanceof Child) {
            Child childObj = (Child) obj1;
            System.out.println("Сумма a и b: " + childObj.sumProperties());
        }

        printPerson(obj);
        printPerson(obj1);

        in.close();
    }

    static void printPerson(Parents person) {
        person.print();
    }

    static Parents defaultPerson(int type) {
        if (type == 0) {
            return new Parents(10);
        } else {
            return new Child(20, 30);
        }
    }

    public static void print(String msg) {
        System.out.println(msg);
    }

    public static void print(int mgs) {
        System.out.println(mgs);
    }

    public static void print(double mgs) {
        System.out.println(mgs);
    }

    public static void print(float mgs) {
        System.out.println(mgs);
    }
}