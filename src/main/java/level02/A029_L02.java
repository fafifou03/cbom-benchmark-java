import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A029_L02 extends Base {
    static void run() throws Exception {
        String selected = "ML-KEM-768";
        check(Bridge.kem(selected));
    }
}
