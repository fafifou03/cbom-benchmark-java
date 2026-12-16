import java.util.LinkedHashMap;
import java.security.Security;

public final class Main {
    interface Case {
        void run() throws Exception;
    }

    public static void main(String[] args) throws Exception {
        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
        Bridge.start();
        var suite = new LinkedHashMap<String, Case>();
        suite.put("CT01", CT01::run);
        suite.put("CT02", CT02::run);
        suite.put("CT03", CT03::run);
        suite.put("CT04", CT04::run);
        suite.put("CT05", CT05::run);
        suite.put("CT06", CT06::run);
        suite.put("CT07", CT07::run);
        suite.put("CT08", CT08::run);
        suite.put("CT09", CT09::run);
        suite.put("CT10", CT10::run);
        suite.put("CT11", CT11::run);
        suite.put("CT12", CT12::run);
        suite.put("CT13", CT13::run);
        suite.put("CT14", CT14::run);
        suite.put("CT15", CT15::run);
        suite.put("CT16", CT16::run);
        suite.put("CT17", CT17::run);
        suite.put("CT18", CT18::run);
        if (args.length > 0 && !suite.containsKey(args[0])) {
            throw new IllegalArgumentException("Unknown case ID");
        }
        for (var entry : suite.entrySet()) {
            if (args.length != 0 && !args[0].equals(entry.getKey()))
                continue;
            entry.getValue().run();
            System.out.println("PASS " + entry.getKey());
        }
    }
}
