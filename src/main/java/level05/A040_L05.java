import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A040_L05 extends Base {
    private static void apply(String selected) throws Exception {
        check(Bridge.group(selected));
    }

    static void run() throws Exception {
        apply("SecP384r1MLKEM1024");
    }
}
