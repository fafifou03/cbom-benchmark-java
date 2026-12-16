import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A026_L05 extends Base {
    private static void apply(String selected) throws Exception {
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("900150983cd24fb0d6963f7d28e17f72"));
    }

    static void run() throws Exception {
        apply("MD5");
    }
}
