import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A035_L03 extends Base {
    static void run() throws Exception {
        String prefix = "FrodoKEM";
        String suffix = "-640-AES";
        String selected = prefix + suffix;
        check(Bridge.kem(selected));
    }
}
