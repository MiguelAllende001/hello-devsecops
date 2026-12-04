
public class HelloWorldTest {
    public static void main(String[] args) {
        String result = HelloWorld.greet("Mundo");
        if (!"Hola, Mundo!".equals(result)) {
            System.err.println("TEST FALLIDO: " + result);
            System.exit(1);
        }
        System.out.println("TEST OK: " + result);
    }
}