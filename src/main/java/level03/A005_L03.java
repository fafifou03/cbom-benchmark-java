import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A005_L03 extends Base {
    static void run() throws Exception {
        String prefix = "secp";
        String suffix = "256r1";
        String selected = prefix + suffix;
        var generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(new ECGenParameterSpec(selected));
        var pair = generator.generateKeyPair();
        var signer = Signature.getInstance("SHA256withECDSA");

        signer.initSign(pair.getPrivate());
        signer.update(message);
        byte[] result = signer.sign();
        signer.initVerify(pair.getPublic());
        signer.update(message);
        check(signer.verify(result));
        signer.update(changed);
        check(!signer.verify(result));
    }
}
