package refactored;

/*
 * Refactoring applied: Inline Class
 *
 * The former Lazy Class (UserHelper) has been removed.
 * Its logic has been inlined directly into UserManager.
 *
 * Benefits:
 * - Reduced unnecessary abstraction
 * - Simpler and cleaner design
 * - Same functional behavior
 */

public class UserManager {

    public void printUser(String name) {
        String formattedName = formatUserName(name);
        System.out.println("User: " + formattedName);
    }

    // Method inlined from UserHelper
    private String formatUserName(String name) {
        return name.toUpperCase();
    }
}
