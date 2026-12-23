public class Classs {
    public static void main(String[] args) {
        
        // Student is a class. Also in capital letter
        // rahul is an refrence variable that is use to call with(.) operator 
        // roll, name, marks is an various object of that class which call by refrence variable
        // new is an dianamically memory allocation . use in runtime of code
        // Student() . it is an constructure use for what happens after object will be created .
        //constructure is an function that creates an object.
        // Whenever you call constructure it creates new object.........

        Student rahul = new Student();

        // rahul.roll = 52;
        // rahul.name = "Rahul Kasarewar";
        // rahul.marks = 90.10f;

         rahul.greeting();

        // System.out.println(rahul.roll);
        // System.out.println(rahul.name);
        // System.out.println(rahul.marks);

        Student uday = new Student();

        uday.roll =  10;
        uday.name = "uday gode";
        uday.marks = 90.00f;

        System.out.println(uday.roll);
        System.out.println(uday.name);
        System.out.println(uday.marks);
    }
}
// This is an Class.
// this is for every single student.
    class Student{
        int roll;
        String name;
        float marks;

        // we need a way to add the value of the above
        //we need one word to access every object

        void greeting() {
            System.out.println("Hello my name is " + name);
        }
        Student () {
            // rahul.roll = 52;
            // rahul.name = "Rahul Kasarewar";
            // rahul.marks = 90.10f;

            // rahul replace with this keyword.

             this.roll = 52;
             this.name = "Rahul Kasarewar";
             this.marks = 95.40f;
        }
    }

