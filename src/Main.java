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
        suite.put("A001-L03", A001_L03::run);
        suite.put("A002-L03", A002_L03::run);
        suite.put("A003-L03", A003_L03::run);
        suite.put("A004-L03", A004_L03::run);
        suite.put("A005-L03", A005_L03::run);
        suite.put("A006-L03", A006_L03::run);
        suite.put("A007-L03", A007_L03::run);
        suite.put("A008-L03", A008_L03::run);
        suite.put("A009-L03", A009_L03::run);
        suite.put("A010-L03", A010_L03::run);
        suite.put("A011-L03", A011_L03::run);
        suite.put("A012-L03", A012_L03::run);
        suite.put("A013-L03", A013_L03::run);
        suite.put("A014-L03", A014_L03::run);
        suite.put("A015-L03", A015_L03::run);
        suite.put("A016-L03", A016_L03::run);
        suite.put("A017-L03", A017_L03::run);
        suite.put("A018-L03", A018_L03::run);
        suite.put("A019-L03", A019_L03::run);
        suite.put("A020-L03", A020_L03::run);
        suite.put("A021-L03", A021_L03::run);
        suite.put("A022-L03", A022_L03::run);
        suite.put("A023-L03", A023_L03::run);
        suite.put("A024-L03", A024_L03::run);
        suite.put("A025-L03", A025_L03::run);
        suite.put("A026-L03", A026_L03::run);
        suite.put("A027-L03", A027_L03::run);
        suite.put("A028-L03", A028_L03::run);
        suite.put("A029-L03", A029_L03::run);
        suite.put("A030-L03", A030_L03::run);
        suite.put("A031-L03", A031_L03::run);
        suite.put("A032-L03", A032_L03::run);
        suite.put("A033-L03", A033_L03::run);
        suite.put("A034-L03", A034_L03::run);
        suite.put("A035-L03", A035_L03::run);
        suite.put("A036-L03", A036_L03::run);
        suite.put("A037-L03", A037_L03::run);
        suite.put("A038-L03", A038_L03::run);
        suite.put("A039-L03", A039_L03::run);
        suite.put("A040-L03", A040_L03::run);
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
