import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A027_L01 extends Base {
    static void run() throws Exception {
        var digest = MessageDigest.getInstance("SHA-1");
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("a9993e364706816aba3e25717850c26c9cd0d89d"));
    }
}
