import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A020_L03 extends Base {
    static void run() throws Exception {
        String prefix = "RIPE";
        String suffix = "MD160";
        String selected = prefix + suffix;
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("8eb208f7e05d987a9b044a8e98c6b087f15a0bfc"));
    }
}
