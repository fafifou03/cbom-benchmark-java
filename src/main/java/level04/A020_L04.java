import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A020_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "RIPEMD160");
        var digest = MessageDigest.getInstance(registry.get(1));
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("8eb208f7e05d987a9b044a8e98c6b087f15a0bfc"));
    }
}
