import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A020_L02 extends Base {
    static void run() throws Exception {
        String selected = "RIPEMD160";
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("8eb208f7e05d987a9b044a8e98c6b087f15a0bfc"));
    }
}
