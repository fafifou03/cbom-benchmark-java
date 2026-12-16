import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A040_L02 extends Base {
    static void run() throws Exception {
        String selected = "SecP384r1MLKEM1024";
        check(Bridge.group(selected));
    }
}
