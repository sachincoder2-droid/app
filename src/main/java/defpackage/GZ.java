package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class GZ extends RuntimeException {
    public final transient PU O;

    public GZ(PU pu) {
        this.O = pu;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.O.toString();
    }
}
