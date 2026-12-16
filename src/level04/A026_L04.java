import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A026_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "MD5");
        var digest = MessageDigest.getInstance(registry.get(1));
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("900150983cd24fb0d6963f7d28e17f72"));
    }
}
