import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A004_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, Integer> registry = Map.of(1, 4096);
        var generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(registry.get(1));
        var pair = generator.generateKeyPair();
        var signer = Signature.getInstance("RSASSA-PSS");
        signer.setParameter(
            new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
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
