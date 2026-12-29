package me.jxsnack.flattools.error;

import org.jetbrains.annotations.Nullable;

public class Error<T> {
    public final @Nullable T value;
    public final @Nullable Exception err;

    public Error(@Nullable T value, @Nullable Exception error) {
        this.value = value;
        this.err = error;
    }

    public boolean isOk() {
        return err == null;
    }

    public String msg() {
        return err == null ? "" : err.getMessage();
    }

    public Exception format(String newMessage, Object... args) {
        return new Exception(newMessage.formatted(args), err);
    }
}
