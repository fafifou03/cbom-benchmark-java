final class Bridge {
    static {
        System.load(System.getenv("BRIDGE"));
    }
    static native void start();
    static native boolean component();
    static native boolean group(String input);
    static native boolean kem(String input);
    static native boolean reference();
    static native boolean sign(String input);
}
