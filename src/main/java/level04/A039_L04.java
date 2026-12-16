import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A039_L04 extends Base {
    static void run() throws Exception {
        Map<Integer, String> registry = Map.of(1, "SecP256r1MLKEM768");
        check(Bridge.group(registry.get(1)));
    }
}
