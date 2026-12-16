import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT08 extends Base {
    static String mode() {
        return "CBC";
    }
    static void run() throws Exception {
        Cipher enc = Cipher.getInstance("AES/" + mode() + "/PKCS5Padding");
        var key = new SecretKeySpec(random(16), "AES");
        enc.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(random(16)));
        byte[] sealed = enc.doFinal(message);
        Cipher dec = Cipher.getInstance(enc.getAlgorithm());
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        check(Arrays.equals(dec.doFinal(sealed), message));
    }
}
