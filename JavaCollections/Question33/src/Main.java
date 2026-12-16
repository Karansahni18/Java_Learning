import java.util.EnumMap;
import java.util.EnumSet;

enum Permission {
    READ, WRITE, DELETE, ADMIN
}

enum Role {
    VIEWER, EDITOR, ADMIN
}

public class Main {

    public static EnumMap<Role, EnumSet<Permission>> createPermissions() {
        EnumMap<Role, EnumSet<Permission>> permissionsMap = new EnumMap<>(Role.class);

        // Safely initialize independent EnumSets for each role to prevent shared references
        permissionsMap.put(Role.VIEWER, EnumSet.of(Permission.READ));
        permissionsMap.put(Role.EDITOR, EnumSet.of(Permission.READ, Permission.WRITE));

        // ADMIN gets all permissions
        permissionsMap.put(Role.ADMIN, EnumSet.allOf(Permission.class));

        return permissionsMap;
    }

    public static boolean hasPermission(
            EnumMap<Role, EnumSet<Permission>> permissions,
            Role role,
            Permission permission
    ) {
        EnumSet<Permission> rolePermissions = permissions.get(role);
        return rolePermissions != null && rolePermissions.contains(permission);
    }

    public static void main(String[] args) {
        EnumMap<Role, EnumSet<Permission>> permissions = createPermissions();

        // Test permitted and denied actions
        System.out.println("--- Testing Permissions ---");
        System.out.println("Viewer can READ?   " + hasPermission(permissions, Role.VIEWER, Permission.READ));   // true
        System.out.println("Viewer can WRITE?  " + hasPermission(permissions, Role.VIEWER, Permission.WRITE));  // false
        System.out.println("Editor can WRITE?  " + hasPermission(permissions, Role.EDITOR, Permission.WRITE));  // true
        System.out.println("Editor can DELETE? " + hasPermission(permissions, Role.EDITOR, Permission.DELETE)); // false
        System.out.println("Admin can DELETE?  " + hasPermission(permissions, Role.ADMIN, Permission.DELETE));   // true

        // Demonstrate safety against shared reference mutations
        System.out.println("\n--- Safety & Independence Demonstration ---");
        EnumSet<Permission> viewerPerms = permissions.get(Role.VIEWER);

        // If we tried to modify viewerPerms, it won't affect EDITOR because they are independent instances
        try {
            viewerPerms.add(Permission.WRITE);
            System.out.println("Modified Viewer permissions locally.");
        } catch (UnsupportedOperationException e) {
            // Note: EnumSet.of() returns a modifiable set by default, but instances are isolated.
        }

        System.out.println("Editor still can WRITE? " + hasPermission(permissions, Role.EDITOR, Permission.WRITE)); // true
        System.out.println("Viewer now can WRITE?   " + hasPermission(permissions, Role.VIEWER, Permission.WRITE)); // true (only viewer changed)
    }
}