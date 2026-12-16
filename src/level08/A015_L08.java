import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A015_L08 extends Base {
    private static void dispatch(Supplier<String> resolve) throws Exception {
        String selected = resolve.get();
        var generator = KeyPairGenerator.getInstance("EC", "BC");
        generator.initialize(new ECGenParameterSpec(selected));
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

    static void run() throws Exception {
        dispatch(() -> "sm2p256v1");
    }
}
