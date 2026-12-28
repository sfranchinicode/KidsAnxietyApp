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

        // Times 5 logins in a row. Run 1 inlcudes java warm-up
        for (int i = 1; i <= 5; i++) {
            long start = System.nanoTime();
            AuthenticationService.authenticate("child1", "childpass1");
            System.out.println("Run " + i + ": " + (System.nanoTime() - start) / 1_000_000 + " ms");
        }

        // Scale Test to add 1,000 mood rows then re-time the reads
        long insertStart = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            MoodDAO.saveMood(AppState.currentChildId, 3);
        }
        System.out.println("1,000 inserts: " + (System.nanoTime() - insertStart) / 1_000_000 + " ms");

        for (int i = 1; i <= 5; i++) {
            long start = System.nanoTime();
            MoodDAO.getRecentMoods(AppState.currentChildId);
            System.out.println("Read after 1000 " + i + ": " + (System.nanoTime() - start) / 1_000_000 + " ms");
        }

        for (int i = 1; i <= 5; i++) {
            long start = System.nanoTime();
            MoodDAO.getAverageMood(AppState.currentChildId);
            System.out.println("Average after 1000 " + i + ": " + (System.nanoTime() - start) / 1_000_000 + " ms");
        }
        
        // Test 1 valid child login and parent login should succeed
        check("UC1 child login", AuthenticationService.authenticate("child1", "childpass1") != null, true);
        check("UC2 parent login", AuthenticationService.authenticate("parent1", "parentpass1") != null, true);

        // Test 2 invalid child login password, should fail
        check("F1 child login", AuthenticationService.authenticate("child1", "wrongPassword") != null, false);

        // Test 3 SQL style username should fail
        check("F2 SQL style", AuthenticationService.authenticate("' OR '1'='1", "x") != null, false);

        // Test 4 blank username and blank password should fail
        check("F3 blank fields", AuthenticationService.authenticate("", "") != null, false);

        // Test 5 an unknown username and known password should fail
        check("F4 unknown username", AuthenticationService.authenticate("nobody", "childpass1") != null, false);

        System.out.println(passed + " passed, " + failed + " failed");

    }
}
