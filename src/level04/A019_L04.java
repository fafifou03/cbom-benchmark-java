import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A019_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "Serpent/CBC/PKCS5Padding");
        Cipher enc = Cipher.getInstance(registry.get(1));
        var key = new SecretKeySpec(random(32), "Serpent");
        enc.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(random(16)));
        byte[] sealed = enc.doFinal(message);
        Cipher dec = Cipher.getInstance(enc.getAlgorithm());
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        check(Arrays.equals(dec.doFinal(sealed), message));
    }
}
