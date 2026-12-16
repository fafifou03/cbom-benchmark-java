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
        suite.put("A001-L02", A001_L02::run);
        suite.put("A002-L02", A002_L02::run);
        suite.put("A003-L02", A003_L02::run);
        suite.put("A004-L02", A004_L02::run);
        suite.put("A005-L02", A005_L02::run);
        suite.put("A006-L02", A006_L02::run);
        suite.put("A007-L02", A007_L02::run);
        suite.put("A008-L02", A008_L02::run);
        suite.put("A009-L02", A009_L02::run);
        suite.put("A010-L02", A010_L02::run);
        suite.put("A011-L02", A011_L02::run);
        suite.put("A012-L02", A012_L02::run);
        suite.put("A013-L02", A013_L02::run);
        suite.put("A014-L02", A014_L02::run);
        suite.put("A015-L02", A015_L02::run);
        suite.put("A016-L02", A016_L02::run);
        suite.put("A017-L02", A017_L02::run);
        suite.put("A018-L02", A018_L02::run);
        suite.put("A019-L02", A019_L02::run);
        suite.put("A020-L02", A020_L02::run);
        suite.put("A021-L02", A021_L02::run);
        suite.put("A022-L02", A022_L02::run);
        suite.put("A023-L02", A023_L02::run);
        suite.put("A024-L02", A024_L02::run);
        suite.put("A025-L02", A025_L02::run);
        suite.put("A026-L02", A026_L02::run);
        suite.put("A027-L02", A027_L02::run);
        suite.put("A028-L02", A028_L02::run);
        suite.put("A029-L02", A029_L02::run);
        suite.put("A030-L02", A030_L02::run);
        suite.put("A031-L02", A031_L02::run);
        suite.put("A032-L02", A032_L02::run);
        suite.put("A033-L02", A033_L02::run);
        suite.put("A034-L02", A034_L02::run);
        suite.put("A035-L02", A035_L02::run);
        suite.put("A036-L02", A036_L02::run);
        suite.put("A037-L02", A037_L02::run);
        suite.put("A038-L02", A038_L02::run);
        suite.put("A039-L02", A039_L02::run);
        suite.put("A040-L02", A040_L02::run);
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
