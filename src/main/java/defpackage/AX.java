package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class AX extends DZ1 {
    public static final AX Q = new AX(AbstractC2960aw2.c, AbstractC2960aw2.d, AbstractC2960aw2.e, AbstractC2960aw2.a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.QU
    public final String toString() {
        return "Dispatchers.Default";
    }
}
