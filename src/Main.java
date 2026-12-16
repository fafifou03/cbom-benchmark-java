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
        suite.put("A001-L07", A001_L07::run);
        suite.put("A002-L07", A002_L07::run);
        suite.put("A003-L07", A003_L07::run);
        suite.put("A004-L07", A004_L07::run);
        suite.put("A005-L07", A005_L07::run);
        suite.put("A006-L07", A006_L07::run);
        suite.put("A007-L07", A007_L07::run);
        suite.put("A008-L07", A008_L07::run);
        suite.put("A009-L07", A009_L07::run);
        suite.put("A010-L07", A010_L07::run);
        suite.put("A011-L07", A011_L07::run);
        suite.put("A012-L07", A012_L07::run);
        suite.put("A013-L07", A013_L07::run);
        suite.put("A014-L07", A014_L07::run);
        suite.put("A015-L07", A015_L07::run);
        suite.put("A016-L07", A016_L07::run);
        suite.put("A017-L07", A017_L07::run);
        suite.put("A018-L07", A018_L07::run);
        suite.put("A019-L07", A019_L07::run);
        suite.put("A020-L07", A020_L07::run);
        suite.put("A021-L07", A021_L07::run);
        suite.put("A022-L07", A022_L07::run);
        suite.put("A023-L07", A023_L07::run);
        suite.put("A024-L07", A024_L07::run);
        suite.put("A025-L07", A025_L07::run);
        suite.put("A026-L07", A026_L07::run);
        suite.put("A027-L07", A027_L07::run);
        suite.put("A028-L07", A028_L07::run);
        suite.put("A029-L07", A029_L07::run);
        suite.put("A030-L07", A030_L07::run);
        suite.put("A031-L07", A031_L07::run);
        suite.put("A032-L07", A032_L07::run);
        suite.put("A033-L07", A033_L07::run);
        suite.put("A034-L07", A034_L07::run);
        suite.put("A035-L07", A035_L07::run);
        suite.put("A036-L07", A036_L07::run);
        suite.put("A037-L07", A037_L07::run);
        suite.put("A038-L07", A038_L07::run);
        suite.put("A039-L07", A039_L07::run);
        suite.put("A040-L07", A040_L07::run);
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
