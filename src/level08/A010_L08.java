import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A010_L08 extends Base {
    private static void dispatch(Supplier<String> resolve) throws Exception {
        String selected = resolve.get();
        var digest = MessageDigest.getInstance(selected);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("ddaf35a193617abacc417349ae20413112e6fa4e89a97ea20a9eeee64b55d39a2192992a27"
                        + "4fc1a836ba3c23a3feebbd454d4423643ce80e2a9ac94fa54ca49f"));
    }

    static void run() throws Exception {
        dispatch(() -> "SHA-512");
    }
}
