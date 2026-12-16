import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A024_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a024_l07.txt")).strip();
        Cipher enc = Cipher.getInstance(value);
        var key = new SecretKeySpec(random(24), "DESede");
        enc.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(random(8)));
        byte[] sealed = enc.doFinal(message);
        Cipher dec = Cipher.getInstance(enc.getAlgorithm());
        dec.init(Cipher.DECRYPT_MODE, key, enc.getParameters());
        check(Arrays.equals(dec.doFinal(sealed), message));
    }
}
