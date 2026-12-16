import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A030_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "ML-KEM-1024");
        check(Bridge.kem(registry.get(1)));
    }
}
