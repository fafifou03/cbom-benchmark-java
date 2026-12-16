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
        suite.put("A001-L06", A001_L06::run);
        suite.put("A002-L06", A002_L06::run);
        suite.put("A003-L06", A003_L06::run);
        suite.put("A004-L06", A004_L06::run);
        suite.put("A005-L06", A005_L06::run);
        suite.put("A006-L06", A006_L06::run);
        suite.put("A007-L06", A007_L06::run);
        suite.put("A008-L06", A008_L06::run);
        suite.put("A009-L06", A009_L06::run);
        suite.put("A010-L06", A010_L06::run);
        suite.put("A011-L06", A011_L06::run);
        suite.put("A012-L06", A012_L06::run);
        suite.put("A013-L06", A013_L06::run);
        suite.put("A014-L06", A014_L06::run);
        suite.put("A015-L06", A015_L06::run);
        suite.put("A016-L06", A016_L06::run);
        suite.put("A017-L06", A017_L06::run);
        suite.put("A018-L06", A018_L06::run);
        suite.put("A019-L06", A019_L06::run);
        suite.put("A020-L06", A020_L06::run);
        suite.put("A021-L06", A021_L06::run);
        suite.put("A022-L06", A022_L06::run);
        suite.put("A023-L06", A023_L06::run);
        suite.put("A024-L06", A024_L06::run);
        suite.put("A025-L06", A025_L06::run);
        suite.put("A026-L06", A026_L06::run);
        suite.put("A027-L06", A027_L06::run);
        suite.put("A028-L06", A028_L06::run);
        suite.put("A029-L06", A029_L06::run);
        suite.put("A030-L06", A030_L06::run);
        suite.put("A031-L06", A031_L06::run);
        suite.put("A032-L06", A032_L06::run);
        suite.put("A033-L06", A033_L06::run);
        suite.put("A034-L06", A034_L06::run);
        suite.put("A035-L06", A035_L06::run);
        suite.put("A036-L06", A036_L06::run);
        suite.put("A037-L06", A037_L06::run);
        suite.put("A038-L06", A038_L06::run);
        suite.put("A039-L06", A039_L06::run);
        suite.put("A040-L06", A040_L06::run);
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
