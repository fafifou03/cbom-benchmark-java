import java.security.KeyStore;
final class CT01 extends Base {
    static void run() throws Exception {
        if (2 + 2 != 4)
            throw new IllegalStateException();
    }
}
