import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A026_L01 extends Base {
    static void run() throws Exception {
        var digest = MessageDigest.getInstance("MD5");
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("900150983cd24fb0d6963f7d28e17f72"));
    }
}
