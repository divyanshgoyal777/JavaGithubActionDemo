public class MainTest {
    public static void main(String[] args) {
        assert Main.factorial(5) == 120 : "Test 1 Failed";
        assert Main.factorial(0) == 1 : "Test 2 Failed";
        assert Main.factorial(1) == 1 : "Test 3 Failed";

        System.out.println("All tests passed!");
    }
}
