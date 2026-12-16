import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT16 extends Base {
    static void run() throws Exception {
        byte[] first = MessageDigest.getInstance("SHA-256").digest(message);
        check(MessageDigest.getInstance("SHA-512").digest(first).length == 64);
    }
}
