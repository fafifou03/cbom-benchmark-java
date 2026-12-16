import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A038_L08 extends Base {
    private static void dispatch(Supplier<String> resolve) throws Exception {
        String selected = resolve.get();
        check(Bridge.group(selected));
    }

    static void run() throws Exception {
        dispatch(() -> "X25519MLKEM768");
    }
}
