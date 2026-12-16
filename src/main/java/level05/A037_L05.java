import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A037_L05 extends Base {
    private static void apply(String selected) throws Exception {
        check(Bridge.sign(selected));
    }

    static void run() throws Exception {
        apply("Falcon-512");
    }
}
