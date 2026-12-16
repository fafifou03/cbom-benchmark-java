import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A036_L02 extends Base {
    static void run() throws Exception {
        String selected = "HQC-128";
        check(Bridge.kem(selected));
    }
}
