import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
final class CT11 extends Base {
    static void run() throws Exception {
        check(Bridge.group("X25519MLKEM768"));
    }
}
