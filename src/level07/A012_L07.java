import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A012_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a012_l07.txt")).strip();
        Cipher enc = Cipher.getInstance(value);
        var key = new SecretKeySpec(random(32), "ChaCha20");
        enc.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(random(12)));
        byte[] sealed = enc.doFinal(message);
        Cipher dec = Cipher.getInstance(enc.getAlgorithm());
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        check(Arrays.equals(dec.doFinal(sealed), message));
        check(sealed.length == message.length + 16);
        sealed[sealed.length - 1] ^= 1;
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        try {
            dec.doFinal(sealed);
            throw new IllegalStateException("Accepted modified tag");
        } catch (AEADBadTagException expected) {
            // Rejection is required.
        }
    }
}
