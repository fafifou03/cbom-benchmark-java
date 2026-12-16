import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A015_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "sm2p256v1");
        var generator = KeyPairGenerator.getInstance("EC", "BC");
        generator.initialize(new ECGenParameterSpec(registry.get(1)));
        var pair = generator.generateKeyPair();
        var signer = Signature.getInstance("SM3withSM2", "BC");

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
