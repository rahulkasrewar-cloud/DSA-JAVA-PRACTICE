
public class Innerclass {   // Static inner class.

    static class Test {
        String name;
        public Test(String name) {
            this.name = name;
        }
    }
    public static void main(String[] args) {
        Test a = new Test("Kunal");
        Test b = new Test("Rahul");

        System.out.println(a.name);
        System.out.println(b.name);
    }
}

// Because `Test` is a `static` nested class, it doesn't require an instance of `InnerClasses`
//  to be instantiated inside `main`, while its `name` field is an instance variable
//   so `a.name` (`"Kunal"`) and `b.name` (`"Rahul"`) stay separate for each object.

// if you put static on int salary which means in world all are have same salary.
// this is the actual mean of static.
