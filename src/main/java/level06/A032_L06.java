import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A032_L06 extends Base {
    static void run() throws Exception {
        check(Bridge.sign(A032_L06_Source.select()));
    }
}
