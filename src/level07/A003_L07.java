import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A003_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a003_l07.txt")).strip();
        var generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(Integer.parseInt(value));
        var pair = generator.generateKeyPair();
        var options = new OAEPParameterSpec(
            "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPPadding");
        cipher.init(Cipher.ENCRYPT_MODE, pair.getPublic(), options);
        byte[] sealed = cipher.doFinal(message);
        cipher.init(Cipher.DECRYPT_MODE, pair.getPrivate(), options);
        check(Arrays.equals(message, cipher.doFinal(sealed)));
    }
}
