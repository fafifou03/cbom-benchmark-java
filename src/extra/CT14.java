import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT14 extends Base {
    static void run() throws Exception {
        var digest =
            MessageDigest.getInstance(Files.readString(Path.of("config/ct14.txt")).strip());
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"));
    }
}
