import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A001_L03 extends Base {
    static void run() throws Exception {
        String prefix = "AES/CBC/PK";
        String suffix = "CS5Padding";
        String selected = prefix + suffix;
        Cipher enc = Cipher.getInstance(selected);
        var key = new SecretKeySpec(random(16), "AES");
        enc.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(random(16)));
        byte[] sealed = enc.doFinal(message);
        Cipher dec = Cipher.getInstance(enc.getAlgorithm());
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        check(Arrays.equals(dec.doFinal(sealed), message));
    }
}
