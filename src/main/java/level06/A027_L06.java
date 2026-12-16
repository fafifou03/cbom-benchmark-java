import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A027_L06 extends Base {
    static void run() throws Exception {
        var digest = MessageDigest.getInstance(A027_L06_Source.select());
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("a9993e364706816aba3e25717850c26c9cd0d89d"));
    }
}
