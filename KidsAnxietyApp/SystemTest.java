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
        
        // Test 1 valid child login and parent login should succeed
        check("UC1 child login", AuthenticationService.authenticate("child1", "childpass1") != null, true);
        check("UC2 parent login", AuthenticationService.authenticate("parent1", "parentpass1") != null, true);

        // Test 2 invalid child login password, should fail
        check("F1 child login", AuthenticationService.authenticate("child1", "wrongPassword") != null, false);

        // Test 3 SQL style username should fail
        check("F2 child login", AuthenticationService.authenticate("' OR '1'='1", "x") != null, false);

        // Test 4 blank username and blank password should fail
        check("F3 child login", AuthenticationService.authenticate("", "") != null, false);

        // Test 5 an unknown username and known password should fail
        check("F4 child login", AuthenticationService.authenticate("nobody", "childpass1") != null, false);

        System.out.println(passed + " passed, " + failed + " failed");

        // Times one action and prints how long it took in milliseconds
        long start = System.nanoTime();
        AuthenticationService.authenticate("child1", "childpass1");
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.println("Login took " + ms + " ms");
    }
}
