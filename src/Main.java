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
        suite.put("A001-L08", A001_L08::run);
        suite.put("A002-L08", A002_L08::run);
        suite.put("A003-L08", A003_L08::run);
        suite.put("A004-L08", A004_L08::run);
        suite.put("A005-L08", A005_L08::run);
        suite.put("A006-L08", A006_L08::run);
        suite.put("A007-L08", A007_L08::run);
        suite.put("A008-L08", A008_L08::run);
        suite.put("A009-L08", A009_L08::run);
        suite.put("A010-L08", A010_L08::run);
        suite.put("A011-L08", A011_L08::run);
        suite.put("A012-L08", A012_L08::run);
        suite.put("A013-L08", A013_L08::run);
        suite.put("A014-L08", A014_L08::run);
        suite.put("A015-L08", A015_L08::run);
        suite.put("A016-L08", A016_L08::run);
        suite.put("A017-L08", A017_L08::run);
        suite.put("A018-L08", A018_L08::run);
        suite.put("A019-L08", A019_L08::run);
        suite.put("A020-L08", A020_L08::run);
        suite.put("A021-L08", A021_L08::run);
        suite.put("A022-L08", A022_L08::run);
        suite.put("A023-L08", A023_L08::run);
        suite.put("A024-L08", A024_L08::run);
        suite.put("A025-L08", A025_L08::run);
        suite.put("A026-L08", A026_L08::run);
        suite.put("A027-L08", A027_L08::run);
        suite.put("A028-L08", A028_L08::run);
        suite.put("A029-L08", A029_L08::run);
        suite.put("A030-L08", A030_L08::run);
        suite.put("A031-L08", A031_L08::run);
        suite.put("A032-L08", A032_L08::run);
        suite.put("A033-L08", A033_L08::run);
        suite.put("A034-L08", A034_L08::run);
        suite.put("A035-L08", A035_L08::run);
        suite.put("A036-L08", A036_L08::run);
        suite.put("A037-L08", A037_L08::run);
        suite.put("A038-L08", A038_L08::run);
        suite.put("A039-L08", A039_L08::run);
        suite.put("A040-L08", A040_L08::run);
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
