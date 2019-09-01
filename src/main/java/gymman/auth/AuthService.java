package gymman.auth;

import java.util.List;
import java.util.Set;

public interface AuthService {

    void login(String username, String password) throws LoginException;

    void logout();

    boolean isLoggedIn();

    User getLoggedInUser() throws NotLoggedInException;

    Set<Permission> getUserPermissions();

    boolean userHasPermission(Permission permission);

    void registerPermission(Permission permission) throws DuplicatePermissionException;

    List<Permission> getRegisteredPermissions();
}