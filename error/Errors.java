package me.jxsnack.flattools.error;

public class Errors {
    public static <T> Error<T> handle(ThrowingSupplier<T> r) {
        try {
            return new Error<>(r.get(), null);
        } catch (Exception e) {
            return new Error<>(null, e);
        }
    }

    public static Error<Void> handle(ThrowingRunnable r) {
        try {
            r.run();
            return new Error<>(null, null);
        } catch (Exception e) {
            return new Error<>(null, e);
        }
    }

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Exception;
    }

    @FunctionalInterface
    public interface ThrowingSupplier<T> {
        T get() throws Exception;
    }
}
