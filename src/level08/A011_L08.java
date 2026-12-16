import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A011_L08 extends Base {
    private static void dispatch(Supplier<String> resolve) throws Exception {
        String selected = resolve.get();
        var mac = Mac.getInstance(selected);
        mac.init(new SecretKeySpec(random(32), mac.getAlgorithm()));
        byte[] a = mac.doFinal(message);
        check(MessageDigest.isEqual(a, mac.doFinal(message)));
        check(!MessageDigest.isEqual(a, mac.doFinal(changed)));
    }

    static void run() throws Exception {
        dispatch(() -> "HmacSHA256");
    }
}
