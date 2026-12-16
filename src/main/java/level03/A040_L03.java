import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A040_L03 extends Base {
    static void run() throws Exception {
        String prefix = "SecP384r1";
        String suffix = "MLKEM1024";
        String selected = prefix + suffix;
        check(Bridge.group(selected));
    }
}
