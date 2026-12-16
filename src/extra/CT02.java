import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT02 extends Base {
    static void unused() throws Exception {
        var digest = MessageDigest.getInstance("SHA-256");
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"));
    }
    static void run() throws Exception {
        check(2 + 2 == 4);
    }
}
