import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A040_L07 extends Base {
    static void run() throws Exception {
        String value = Files.readString(Path.of("config/a040_l07.txt")).strip();
        check(Bridge.group(value));
    }
}
