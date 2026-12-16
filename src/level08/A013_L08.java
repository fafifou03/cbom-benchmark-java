import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A013_L08 extends Base {
    private static void dispatch(Supplier<String> resolve) throws Exception {
        String selected = resolve.get();
        Cipher enc = Cipher.getInstance(selected);
        var key = new SecretKeySpec(random(32), "Camellia");
        enc.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(random(16)));
        byte[] sealed = enc.doFinal(message);
        Cipher dec = Cipher.getInstance(enc.getAlgorithm());
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        check(Arrays.equals(dec.doFinal(sealed), message));
    }

    static void run() throws Exception {
        dispatch(() -> "Camellia/CBC/PKCS5Padding");
    }
}
