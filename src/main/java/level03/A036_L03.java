import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A036_L03 extends Base {
    static void run() throws Exception {
        String prefix = "HQC";
        String suffix = "-128";
        String selected = prefix + suffix;
        check(Bridge.kem(selected));
    }
}
