package initial;

/*
 * This class uses UserHelper directly.
 * The dependency on UserHelper is unnecessary,
 * since UserHelper does not provide meaningful abstraction.
 */

public class UserManager {

    private UserHelper helper = new UserHelper();

    public void printUser(String name) {
        String formattedName = helper.formatUserName(name);
        System.out.println("User: " + formattedName);
    }

}

