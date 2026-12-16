public enum UserRole {

    ADMIN ,

    USER ,

    GUEST;

    public int getPermissionLevel() {
        return switch (this) {
            case ADMIN -> 3;
            case USER -> 2;
            case GUEST -> 1;
        };
    }
}
