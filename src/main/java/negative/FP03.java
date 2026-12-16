final class FP03 {
    static class RSA {
        static int count = 4;
    }
    static void run() {
        if (RSA.count != 4)
            throw new IllegalStateException();
    }
}
