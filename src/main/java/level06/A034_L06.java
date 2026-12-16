import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A034_L06 extends Base {
    static void run() throws Exception {
        check(Bridge.sign(A034_L06_Source.select()));
    }
}
