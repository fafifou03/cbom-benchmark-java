import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A039_L02 extends Base {
    static void run() throws Exception {
        String selected = "SecP256r1MLKEM768";
        check(Bridge.group(selected));
    }
}
