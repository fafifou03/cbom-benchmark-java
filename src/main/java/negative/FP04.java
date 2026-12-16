final class FP04 {
    static int encryptAES(int n) {
        return n + 1;
    }
    static void run() {
        if (encryptAES(3) != 4)
            throw new IllegalStateException();
    }
}
