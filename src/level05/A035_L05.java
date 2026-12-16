import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A035_L05 extends Base {
    private static void apply(String selected) throws Exception {
        check(Bridge.kem(selected));
    }

    static void run() throws Exception {
        apply("FrodoKEM-640-AES");
    }
}
