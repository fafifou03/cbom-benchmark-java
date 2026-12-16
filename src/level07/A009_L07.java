import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A009_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a009_l07.txt")).strip();
        var digest = MessageDigest.getInstance(value);
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"));
    }
}
