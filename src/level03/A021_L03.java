import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A021_L03 extends Base {
    static void run() throws Exception {
        String prefix = "BLAKE";
        String suffix = "2B-512";
        String selected = prefix + suffix;
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("ba80a53f981c4d0d6a2797b69f12f6e94c212f14685ac4b74b12bb6fdbffa2d17d87c5392a"
                        + "ab792dc252d5de4533cc9518d38aa8dbf1925ab92386edd4009923"));
    }
}
