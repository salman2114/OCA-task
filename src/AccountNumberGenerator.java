public class AccountNumberGenerator {
    private static int nextId = 1000;

    public static int generateNextId() {
        return ++nextId;
    }
}