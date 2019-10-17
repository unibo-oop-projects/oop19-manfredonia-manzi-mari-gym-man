package gymman.auth;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public interface AuthService {

    void login(String username, String password);

    void logout();

    boolean isLoggedIn();

    User getLoggedInUser();

    Set<Permission> getUserPermissions();

    boolean userHasPermission(Permission permission);

    boolean userHasPermission(String permissionId);

    void registerPermission(Permission permission);

    List<Permission> getRegisteredPermissions();

    void addOnLoginHandler(Consumer<User> handler);

    void addOnLogoutHandler(Consumer<User> handler);
}