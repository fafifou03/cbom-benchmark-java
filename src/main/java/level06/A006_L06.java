import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A006_L06 extends Base {
    static void run() throws Exception {
        var generator = KeyPairGenerator.getInstance("EC");
        generator.initialize(new ECGenParameterSpec(A006_L06_Source.select()));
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
}
