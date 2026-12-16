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
        suite.put("A001-L05", A001_L05::run);
        suite.put("A002-L05", A002_L05::run);
        suite.put("A003-L05", A003_L05::run);
        suite.put("A004-L05", A004_L05::run);
        suite.put("A005-L05", A005_L05::run);
        suite.put("A006-L05", A006_L05::run);
        suite.put("A007-L05", A007_L05::run);
        suite.put("A008-L05", A008_L05::run);
        suite.put("A009-L05", A009_L05::run);
        suite.put("A010-L05", A010_L05::run);
        suite.put("A011-L05", A011_L05::run);
        suite.put("A012-L05", A012_L05::run);
        suite.put("A013-L05", A013_L05::run);
        suite.put("A014-L05", A014_L05::run);
        suite.put("A015-L05", A015_L05::run);
        suite.put("A016-L05", A016_L05::run);
        suite.put("A017-L05", A017_L05::run);
        suite.put("A018-L05", A018_L05::run);
        suite.put("A019-L05", A019_L05::run);
        suite.put("A020-L05", A020_L05::run);
        suite.put("A021-L05", A021_L05::run);
        suite.put("A022-L05", A022_L05::run);
        suite.put("A023-L05", A023_L05::run);
        suite.put("A024-L05", A024_L05::run);
        suite.put("A025-L05", A025_L05::run);
        suite.put("A026-L05", A026_L05::run);
        suite.put("A027-L05", A027_L05::run);
        suite.put("A028-L05", A028_L05::run);
        suite.put("A029-L05", A029_L05::run);
        suite.put("A030-L05", A030_L05::run);
        suite.put("A031-L05", A031_L05::run);
        suite.put("A032-L05", A032_L05::run);
        suite.put("A033-L05", A033_L05::run);
        suite.put("A034-L05", A034_L05::run);
        suite.put("A035-L05", A035_L05::run);
        suite.put("A036-L05", A036_L05::run);
        suite.put("A037-L05", A037_L05::run);
        suite.put("A038-L05", A038_L05::run);
        suite.put("A039-L05", A039_L05::run);
        suite.put("A040-L05", A040_L05::run);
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
