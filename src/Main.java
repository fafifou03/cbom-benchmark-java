import java.util.LinkedHashMap;

public final class Main {
    interface Case {
        void run() throws Exception;
    }

    public static void main(String[] args) throws Exception {
        var suite = new LinkedHashMap<String, Case>();
        suite.put("FP01", FP01::run);
        suite.put("FP02", FP02::run);
        suite.put("FP03", FP03::run);
        suite.put("FP04", FP04::run);
        suite.put("FP05", FP05::run);
        suite.put("FP06", FP06::run);
        suite.put("FP07", FP07::run);
        suite.put("FP08", FP08::run);
        suite.put("FP09", FP09::run);
        suite.put("FP10", FP10::run);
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
