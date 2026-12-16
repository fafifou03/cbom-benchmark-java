import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A026_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a026_l07.txt")).strip();
        var digest = MessageDigest.getInstance(value);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("900150983cd24fb0d6963f7d28e17f72"));
    }
}
