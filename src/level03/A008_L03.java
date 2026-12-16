import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A008_L03 extends Base {
    static void run() throws Exception {
        String prefix = "Ed2";
        String suffix = "5519";
        String selected = prefix + suffix;
        var generator = KeyPairGenerator.getInstance(selected);

        var pair = generator.generateKeyPair();
        var signer = Signature.getInstance(generator.getAlgorithm());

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
