package Basics;

/*
--------------------------------------
JAVA OOP – LEETCODE REVISION CHEATSHEET
--------------------------------------
✔ Access Modifiers:
    - default → same package
    - private → same class only
    - protected → same package + subclasses
    - public → accessible everywhere
✔ Keywords:
    - static → class-level member
    - final → constant / prevent override / inheritance
    - abstract → class/method cannot be instantiated
    - interface → only constants + method signatures (implicitly public static final)
✔ Important Notes:
    - Garbage collection calls finalize()
    - AutoCloseable → try-with-resources for resource management
    - Singleton → only one instance allowed
    - Enums → type-safe constants
    - Anonymous class → override behavior quickly
    - Wrapper classes → immutable objects, used for reference passing
*/

// Default - is available to any other class in the same package
// Private - Methods, variables, and constructors that are declared private can only be accessed within the declared class itself.
// public - The class, method, constructor, or variable is accessible from any other class.
// Protected - The method or variable can be accessed within the same package and also by subclasses in other packages.
// Static - The static keyword in Java is used for memory management primarily. It can be applied to variables, methods, blocks, and nested classes. A static member
// belongs to the class rather than to any specific instance, meaning there is only one copy of the static member shared among all instances of the class.
// Final - The final keyword in Java is used to restrict the user. The final class cannot be inherited, the final method cannot be overridden, and the final variable's value cannot be changed once assigned.
// Abstract - The abstract keyword is used to declare a class as abstract, which means it cannot be instantiated directly. Abstract classes can contain abstract methods (without implementation) that must be implemented by subclasses.
// Interface - An interface in Java is a reference type that can contain only constants, method signatures, default methods, static methods, and nested types. The fields in an 
// interface are implicitly public static final and the methods in an interface are by default public.

//------------------------------------class 1----------------------------------------
class Employee {
    String name;
    int id;
    double salary;

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void incrementSalary(double increment) {
        this.salary += increment;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", ID: " + id + ", Salary: " + salary);
    }

    public static void staticMethodExample() {
        System.out.println("This is a static method in Employee class.");
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Employee object is being garbage collected: " + name);
    }
}


//------------------------------------class 2----------------------------------------
class MyResource implements AutoCloseable {
    public MyResource() {
        System.out.println("Resource opened");
    }

    @Override
    public void close() {
        System.out.println("Resource closed");
    }

    public void doSomething() {
        System.out.println("Working with resource");
    }
}


//------------------------------------class 3----------------------------------------
class IntWrapper {
    int value;

    IntWrapper(int value) {
        this.value = value;
    }
}


//------------------------------------class 4----------------------------------------
class Calculation {
    int z;

    public void addition(int x, int y) {
        z = x + y;
        System.out.println("Addition: " + z);
    }

    public void subtraction(int x, int y) {
        z = x - y;
        System.out.println("Subtraction: " + z);
    }
}

class My_Calculation extends Calculation {
    public void multiplication(int x, int y) {
        z = x * y;
        System.out.println("Multiplication: " + z);
    }

    public void division(int x, int y) {
        z = x / y;
        System.out.println("Division: " + z);
    }
}


//------------------------------Super class -- Sub class----------------------------------
class GodFather {
    int num = 20;

    GodFather(int num) {
        this.num = num;
    }

    public void display() {
        System.out.println("This is the display method of GodFather class");
    }
}

class GodSon extends GodFather {
    int num = 10;

    GodSon(int num) {
        super(num);
    }

    @Override
    public void display() {
        System.out.println("This is the display method of GodSon class");
    }

    public void myMethod() {
        GodSon son = new GodSon(num);
        son.display();         // GodSon display
        super.display();       // GodFather display
        System.out.println("num in GodSon: " + son.num);       // 10
        System.out.println("num in GodFather: " + super.num);  // 20
    }
}


//------------------------------------abstract class example----------------------------------------
abstract class AbstractCalculation {
    abstract void performCalculation(int x, int y);
    abstract void showResult();
}

class SimpleCalculation extends AbstractCalculation {
    private int result;

    @Override
    void performCalculation(int x, int y) {
        result = x + y;
    }

    @Override
    void showResult() {
        System.out.println("The result of the calculation is: " + result);
    }
}


//------------------------------------Singleton Class Example----------------------------------------
class Singleton {
    private static Singleton instance;

    private Singleton() {} // private constructor

    public static Singleton getInstance() {
        if (instance == null) instance = new Singleton();
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from Singleton class!");
    }
}


//------------------------------------main class----------------------------------------
public class New_Class_13 {

    // Instance initializer block
    { System.out.println("Instance initializer block executed"); }

    // Enum examples
    public enum Day { SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY }

    public enum Level {
        LOW(1), MEDIUM(2), HIGH(3);
        private int levelCode;
        private Level(int levelCode) { this.levelCode = levelCode; }
        public int getLevelCode() { return levelCode; }
    }

    public static void main(String[] args) {

        //----------------------- Employee examples -----------------------
        Employee emp1 = new Employee("Alice", 101, 50000);
        Employee emp2 = new Employee("Bob", 102, 60000);
        emp1.displayInfo();
        emp2.displayInfo();
        emp1.incrementSalary(5000);
        emp1.displayInfo();
        Employee.staticMethodExample();
        System.gc();

        //----------------------- AutoCloseable example -----------------------
        try (MyResource r = new MyResource()) { r.doSomething(); } 
        catch (Exception e) { e.printStackTrace(); }

        //----------------------- Wrapper swap example -----------------------
        IntWrapper x = new IntWrapper(10);
        IntWrapper y = new IntWrapper(20);
        System.out.println("Before swapping(Outside), x = " + x.value + " y = " + y.value);
        swapFunction(x, y);
        System.out.println("After swapping(Outside), x = " + x.value + " y = " + y.value);

        //----------------------- Calculation examples -----------------------
        My_Calculation calc = new My_Calculation();
        calc.addition(10, 5);
        calc.subtraction(10, 5);
        calc.multiplication(10, 5);
        calc.division(10, 5);

        //----------------------- Super/Sub class examples -----------------------
        GodSon son = new GodSon(0);
        son.myMethod();
        GodFather father = new GodFather(0);
        System.out.println(father);
        System.out.println(son instanceof GodFather); // true

        //----------------------- Anonymous object/class examples -----------------------
        new Calculation().addition(15, 10);
        Calculation anonCalc = new Calculation() {
            @Override
            public void addition(int x, int y) {
                z = x + y + 10;
                System.out.println("Anonymous Addition: " + z);
            }
        };
        anonCalc.addition(5, 5);

        //----------------------- Anonymous interface example -----------------------
        AutoCloseable anonResource = new AutoCloseable() {
            @Override
            public void close() { System.out.println("Anonymous Resource closed"); }
        };
        System.out.println(anonResource);

        //----------------------- Singleton example -----------------------
        Singleton singleton = Singleton.getInstance();
        singleton.showMessage();

        //----------------------- Wrapper object example -----------------------
        Integer a = 5, b = 10;
        System.out.println("Before swapping(Outside), a = " + a + " b = " + b);
        swapFunction(new IntWrapper(a), new IntWrapper(b));
        System.out.println("After swapping(Outside), a = " + a + " b = " + b);
        a = b + 5;
        System.out.println("After modifying a(Outside), a = " + a + " b = " + b);

        //----------------------- Primitive & Wrapper conversions -----------------------
        float f = 5.5f;
        double d = 10.99;
        System.out.println("Float value: " + f + ", Double value: " + d);
        System.out.println("Float Object: " + Float.valueOf(f) + ", Double Object: " + Double.valueOf(d));
        System.out.println("Byte Object: " + Byte.valueOf((byte)100));

        //----------------------- Enum usage -----------------------
        Day today = Day.WEDNESDAY;
        System.out.println("Today is: " + today);
        Level level = Level.HIGH;
        System.out.println("Level: " + level + ", Level Code: " + level.getLevelCode());
    }

    //----------------------- Swap function (pass by reference using wrapper) -----------------------
    public static void swapFunction(IntWrapper a, IntWrapper b) {
        System.out.println("Before swapping(Inside), a = " + a.value + " b = " + b.value);
        int temp = a.value;
        a.value = b.value;
        b.value = temp;
        System.out.println("After swapping(Inside), a = " + a.value + " b = " + b.value);
    }
}
