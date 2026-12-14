package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class UD0 extends CancellationException {
    public final transient SD0 O;

    public UD0(String str, Throwable th, SD0 sd0) {
        super(str);
        this.O = sd0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof UD0) {
                UD0 ud0 = (UD0) obj;
                if (!AbstractC2894ag3.b(ud0.getMessage(), getMessage()) || !AbstractC2894ag3.b(ud0.O, this.O) || !AbstractC2894ag3.b(ud0.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int iHashCode = (this.O.hashCode() + (getMessage().hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.O;
    }
}
