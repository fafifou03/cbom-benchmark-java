import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A032_L03 extends Base {
    static void run() throws Exception {
        String prefix = "ML-D";
        String suffix = "SA-65";
        String selected = prefix + suffix;
        check(Bridge.sign(selected));
    }
}
