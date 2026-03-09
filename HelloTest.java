public class HelloTest {
    public static void main(String[] args) {
        String result = Hello.greet("World");
        if ("Hello, World!".equals(result)) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
            System.exit(1);
        }
    }
}
