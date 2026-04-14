/*Static Method of Interface
Declared with the static keyword inside an interface.
Contain a complete definition and cannot be overridden.
Called using the interface name only (e.g., InterfaceName.methodName()).
The scope of the static method is limited to the interface in which it is defined. */
interface Example {
    static void display() {
        System.out.println("Hi!!");
    }
    static int sum(int a, int b) {
        return a + b;
    }
}
public class StaticMethod  {
    public static void main(String[] args) {
        System.out.println(Example.sum(5, 8));
        Example.display(); // Static method is called by taking their class/interface name
    }
}
