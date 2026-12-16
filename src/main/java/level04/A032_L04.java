import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A032_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "ML-DSA-65");
        check(Bridge.sign(registry.get(1)));
    }
}
