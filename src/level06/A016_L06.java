import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;

final class A016_L06 extends Base {
    static void run() throws Exception {
        var digest = MessageDigest.getInstance(A016_L06_Source.select());
        check(HexFormat.of()
                .formatHex(digest.digest(message))
                .equals("66c7f0f462eeedd9d1f2d46bdc10e4e24167c4875cf2f7a2297da02b8f4ba8e0"));
    }
}
