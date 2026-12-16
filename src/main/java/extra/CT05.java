import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT05 extends Base {
    static void run() throws Exception {
        var first = MessageDigest.getInstance("SHA-256", "SUN");
        var second = MessageDigest.getInstance("SHA-256", "BC");
        check(Arrays.equals(first.digest(message), second.digest(message)));
    }
}
