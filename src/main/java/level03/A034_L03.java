import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A034_L03 extends Base {
    static void run() throws Exception {
        String prefix = "SLH_DSA_PUR";
        String suffix = "E_SHA2_128S";
        String selected = prefix + suffix;
        check(Bridge.sign(selected));
    }
}
