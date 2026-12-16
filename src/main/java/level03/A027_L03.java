import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A027_L03 extends Base {
    static void run() throws Exception {
        String prefix = "SH";
        String suffix = "A-1";
        String selected = prefix + suffix;
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("a9993e364706816aba3e25717850c26c9cd0d89d"));
    }
}
