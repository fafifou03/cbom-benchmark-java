import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A011_L03 extends Base {
    static void run() throws Exception {
        String prefix = "HmacS";
        String suffix = "HA256";
        String selected = prefix + suffix;
        var mac = Mac.getInstance(selected);
        mac.init(new SecretKeySpec(random(32), mac.getAlgorithm()));
        byte[] a = mac.doFinal(message);
        check(MessageDigest.isEqual(a, mac.doFinal(message)));
        check(!MessageDigest.isEqual(a, mac.doFinal(changed)));
    }
}
