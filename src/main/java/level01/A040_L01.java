import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A040_L01 extends Base {
    static void run() throws Exception {
        check(Bridge.group("SecP384r1MLKEM1024"));
    }
}
