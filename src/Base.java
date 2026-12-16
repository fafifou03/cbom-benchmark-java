import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

class Base {
    static final byte[] message = {97, 98, 99};
    static final byte[] changed = {97, 98, 100};
    static final SecureRandom rng = new SecureRandom();

    static byte[] random(int size) {
        byte[] out = new byte[size];
        rng.nextBytes(out);
        return out;
    }
    static void check(boolean value) {
        if (!value)
            throw new IllegalStateException("Unexpected result");
    }
}
