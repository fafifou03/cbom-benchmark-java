import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A022_L05 extends Base {
    private static void apply(String selected) throws Exception {
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("4e2448a4c6f486bb16b6562c73b4020bf3043e3a731bce721ae1b303d97e6d4c7181eebdb6"
                        + "c57e277d0e34957114cbd6c797fc9d95d8b582d225292076d4eef5"));
    }

    static void run() throws Exception {
        apply("WHIRLPOOL");
    }
}
