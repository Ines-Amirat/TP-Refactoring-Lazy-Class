package initial;

/*
 * Code smell: Lazy Class
 *
 * This class has too little responsibility to justify its existence.
 * It only contains a simple method without any real logic.
 *
 * Expected refactoring:
 * - Inline Class (merge this class into UserManager)
 */

public class UserHelper {

    public String formatUserName(String name) {
        return name.toUpperCase();
    }
}
