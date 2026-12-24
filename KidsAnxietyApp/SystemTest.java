public class SystemTest {
    
    static int passed = 0;
    static int failed = 0;

    // Compares what happened to what should happen then prints pass or fail
    static void check(String name, boolean loginSucceeded, boolean shouldSucceed) {
        if (loginSucceeded == shouldSucceed) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        
        // Test 1 valid child login should succeed
        check("UC1 child login", AuthenticationService.authenticate("child1", "childpass1") != null, true);

        // Test 2 invalid child login password, should fail
        check("UC1 child login", AuthenticationService.authenticate("child1", "wrongPassword") != null, false);

        // Test 3 SQL style username should fail
        check("UC1 child login", AuthenticationService.authenticate("'1'='1", "x") != null, false);

        System.out.println(passed + " passed, " + failed + " failed");
    }
}
