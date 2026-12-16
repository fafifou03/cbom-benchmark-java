import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A028_L03 extends Base {
    static void run() throws Exception {
        String prefix = "ML-KE";
        String suffix = "M-512";
        String selected = prefix + suffix;
        check(Bridge.kem(selected));
    }
}
