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
        suite.put("A001-L01", A001_L01::run);
        suite.put("A002-L01", A002_L01::run);
        suite.put("A003-L01", A003_L01::run);
        suite.put("A004-L01", A004_L01::run);
        suite.put("A005-L01", A005_L01::run);
        suite.put("A006-L01", A006_L01::run);
        suite.put("A007-L01", A007_L01::run);
        suite.put("A008-L01", A008_L01::run);
        suite.put("A009-L01", A009_L01::run);
        suite.put("A010-L01", A010_L01::run);
        suite.put("A011-L01", A011_L01::run);
        suite.put("A012-L01", A012_L01::run);
        suite.put("A013-L01", A013_L01::run);
        suite.put("A014-L01", A014_L01::run);
        suite.put("A015-L01", A015_L01::run);
        suite.put("A016-L01", A016_L01::run);
        suite.put("A017-L01", A017_L01::run);
        suite.put("A018-L01", A018_L01::run);
        suite.put("A019-L01", A019_L01::run);
        suite.put("A020-L01", A020_L01::run);
        suite.put("A021-L01", A021_L01::run);
        suite.put("A022-L01", A022_L01::run);
        suite.put("A023-L01", A023_L01::run);
        suite.put("A024-L01", A024_L01::run);
        suite.put("A025-L01", A025_L01::run);
        suite.put("A026-L01", A026_L01::run);
        suite.put("A027-L01", A027_L01::run);
        suite.put("A028-L01", A028_L01::run);
        suite.put("A029-L01", A029_L01::run);
        suite.put("A030-L01", A030_L01::run);
        suite.put("A031-L01", A031_L01::run);
        suite.put("A032-L01", A032_L01::run);
        suite.put("A033-L01", A033_L01::run);
        suite.put("A034-L01", A034_L01::run);
        suite.put("A035-L01", A035_L01::run);
        suite.put("A036-L01", A036_L01::run);
        suite.put("A037-L01", A037_L01::run);
        suite.put("A038-L01", A038_L01::run);
        suite.put("A039-L01", A039_L01::run);
        suite.put("A040-L01", A040_L01::run);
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
