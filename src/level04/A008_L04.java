import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A008_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "Ed25519");
        var generator = KeyPairGenerator.getInstance(registry.get(1));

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
