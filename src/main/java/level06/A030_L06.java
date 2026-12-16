import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A030_L06 extends Base {
    static void run() throws Exception {
        check(Bridge.kem(A030_L06_Source.select()));
    }
}
