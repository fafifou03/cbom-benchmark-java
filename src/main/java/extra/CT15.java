import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT15 extends Base {
    static final boolean ENABLED = false;
    static void run() throws Exception {
        if (ENABLED) {
            var digest = MessageDigest.getInstance("SHA-512");
            check(HexFormat.of()
                    .formatHex(digest.digest(message))
                    .equals("ddaf35a193617abacc417349ae20413112e6fa4e89a97ea20a9eeee64b55d39a219299"
                            + "2a274fc1a836ba3c23a3feebbd454d4423643ce80e2a9ac94fa54ca49f"));
        }
    }
}
