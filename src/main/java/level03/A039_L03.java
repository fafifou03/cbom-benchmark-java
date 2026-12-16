import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A039_L03 extends Base {
    static void run() throws Exception {
        String prefix = "SecP256r1";
        String suffix = "MLKEM768";
        String selected = prefix + suffix;
        check(Bridge.group(selected));
    }
}
