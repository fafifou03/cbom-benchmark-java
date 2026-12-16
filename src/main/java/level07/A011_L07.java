import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A011_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a011_l07.txt")).strip();
        var mac = Mac.getInstance(value);
        mac.init(new SecretKeySpec(random(32), mac.getAlgorithm()));
        byte[] a = mac.doFinal(message);
        check(MessageDigest.isEqual(a, mac.doFinal(message)));
        check(!MessageDigest.isEqual(a, mac.doFinal(changed)));
    }
}
