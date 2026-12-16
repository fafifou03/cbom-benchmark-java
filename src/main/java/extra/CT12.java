import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT12 extends Base {
    static void run() throws Exception {
        var digest = MessageDigest.getInstance("SHA-256");
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"));
        var wide = MessageDigest.getInstance("SHA-512");
        check(HexFormat.of()
                .formatHex(wide.digest(message))
                .equals("ddaf35a193617abacc417349ae20413112e6fa4e89a97ea20a9eeee64b55d39a2192992a27"
                        + "4fc1a836ba3c23a3feebbd454d4423643ce80e2a9ac94fa54ca49f"));
    }
}
