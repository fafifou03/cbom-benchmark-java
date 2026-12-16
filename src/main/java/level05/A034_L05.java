import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A034_L05 extends Base {
    private static void apply(String selected) throws Exception {
        check(Bridge.sign(selected));
    }

    static void run() throws Exception {
        apply("SLH_DSA_PURE_SHA2_128S");
    }
}
