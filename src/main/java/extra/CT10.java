import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT10 extends Base {
    static void run() throws Exception {
        var generator = KeyPairGenerator.getInstance("X25519");
        var alice = generator.generateKeyPair();
        var bob = generator.generateKeyPair();
        var agreement = KeyAgreement.getInstance("X25519");
        agreement.init(alice.getPrivate());
        agreement.doPhase(bob.getPublic(), true);
        byte[] a = agreement.generateSecret();
        agreement.init(bob.getPrivate());
        agreement.doPhase(alice.getPublic(), true);
        check(a.length > 0 && MessageDigest.isEqual(a, agreement.generateSecret()));
        check(Bridge.kem("ML-KEM-768"));
    }
}
