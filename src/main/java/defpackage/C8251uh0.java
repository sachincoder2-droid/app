package defpackage;

/* JADX INFO: renamed from: uh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8251uh0 extends RuntimeException {
    public final int O;
    public final Throwable P;

    public C8251uh0(int i, Throwable th) {
        super(th);
        this.O = i;
        this.P = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.P;
    }
}
