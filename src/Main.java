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
        suite.put("A001-L04", A001_L04::run);
        suite.put("A002-L04", A002_L04::run);
        suite.put("A003-L04", A003_L04::run);
        suite.put("A004-L04", A004_L04::run);
        suite.put("A005-L04", A005_L04::run);
        suite.put("A006-L04", A006_L04::run);
        suite.put("A007-L04", A007_L04::run);
        suite.put("A008-L04", A008_L04::run);
        suite.put("A009-L04", A009_L04::run);
        suite.put("A010-L04", A010_L04::run);
        suite.put("A011-L04", A011_L04::run);
        suite.put("A012-L04", A012_L04::run);
        suite.put("A013-L04", A013_L04::run);
        suite.put("A014-L04", A014_L04::run);
        suite.put("A015-L04", A015_L04::run);
        suite.put("A016-L04", A016_L04::run);
        suite.put("A017-L04", A017_L04::run);
        suite.put("A018-L04", A018_L04::run);
        suite.put("A019-L04", A019_L04::run);
        suite.put("A020-L04", A020_L04::run);
        suite.put("A021-L04", A021_L04::run);
        suite.put("A022-L04", A022_L04::run);
        suite.put("A023-L04", A023_L04::run);
        suite.put("A024-L04", A024_L04::run);
        suite.put("A025-L04", A025_L04::run);
        suite.put("A026-L04", A026_L04::run);
        suite.put("A027-L04", A027_L04::run);
        suite.put("A028-L04", A028_L04::run);
        suite.put("A029-L04", A029_L04::run);
        suite.put("A030-L04", A030_L04::run);
        suite.put("A031-L04", A031_L04::run);
        suite.put("A032-L04", A032_L04::run);
        suite.put("A033-L04", A033_L04::run);
        suite.put("A034-L04", A034_L04::run);
        suite.put("A035-L04", A035_L04::run);
        suite.put("A036-L04", A036_L04::run);
        suite.put("A037-L04", A037_L04::run);
        suite.put("A038-L04", A038_L04::run);
        suite.put("A039-L04", A039_L04::run);
        suite.put("A040-L04", A040_L04::run);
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
