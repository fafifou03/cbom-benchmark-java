import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A007_L06 extends Base {
    static void run() throws Exception {
        var generator = KeyPairGenerator.getInstance(A007_L06_Source.select());
        var alice = generator.generateKeyPair();
        var bob = generator.generateKeyPair();
        var agreement = KeyAgreement.getInstance(generator.getAlgorithm());
        agreement.init(alice.getPrivate());
        agreement.doPhase(bob.getPublic(), true);
        byte[] a = agreement.generateSecret();
        agreement.init(bob.getPrivate());
        agreement.doPhase(alice.getPublic(), true);
        check(a.length > 0 && MessageDigest.isEqual(a, agreement.generateSecret()));
    }
}
