import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT17 extends Base {
    static void run() throws Exception {
        if ("1".equals(System.getenv("CT17_WIDE"))) {
            var digest = MessageDigest.getInstance("SHA-512");
            check(HexFormat.of()
                    .formatHex(digest.digest(message))
                    .equals("ddaf35a193617abacc417349ae20413112e6fa4e89a97ea20a9eeee64b55d39a219299"
                            + "2a274fc1a836ba3c23a3feebbd454d4423643ce80e2a9ac94fa54ca49f"));
        } else {
            var digest = MessageDigest.getInstance("SHA-256");
            check(HexFormat.of()
                    .formatHex(digest.digest(message))
                    .equals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"));
        }
    }
}
