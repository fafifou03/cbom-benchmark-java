import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A034_L02 extends Base {
    static void run() throws Exception {
        String selected = "SLH_DSA_PURE_SHA2_128S";
        check(Bridge.sign(selected));
    }
}
