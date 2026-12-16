import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A004_L08 extends Base {
    private static void dispatch(Supplier<Integer> resolve) throws Exception {
        int selected = resolve.get();
        var generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(selected);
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

    static void run() throws Exception {
        dispatch(() -> 4096);
    }
}
