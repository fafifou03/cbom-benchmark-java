import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A006_L08 extends Base {
    private static void dispatch(Supplier<String> resolve) throws Exception {
        String selected = resolve.get();
        var generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(new ECGenParameterSpec(selected));
        var alice = generator.generateKeyPair();
        var bob = generator.generateKeyPair();
        var agreement = KeyAgreement.getInstance("ECDH");
        agreement.init(alice.getPrivate());
        agreement.doPhase(bob.getPublic(), true);
        byte[] a = agreement.generateSecret();
        agreement.init(bob.getPrivate());
        agreement.doPhase(alice.getPublic(), true);
        check(a.length > 0 && MessageDigest.isEqual(a, agreement.generateSecret()));
    }

    static void run() throws Exception {
        dispatch(() -> "secp384r1");
    }
}
