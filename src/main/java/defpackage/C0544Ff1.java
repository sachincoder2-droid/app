package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: Ff1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0544Ff1 implements Closeable {
    public final /* synthetic */ int O;
    public final boolean P;
    public final C0702Gt Q;
    public final Object R;
    public final Closeable S;

    public C0544Ff1(boolean z, int i) {
        this.O = i;
        switch (i) {
            case 1:
                this.P = z;
                C0702Gt c0702Gt = new C0702Gt();
                this.Q = c0702Gt;
                Inflater inflater = new Inflater(true);
                this.R = inflater;
                this.S = new CA0(c0702Gt, inflater);
                break;
            default:
                this.P = z;
                C0702Gt c0702Gt2 = new C0702Gt();
                this.Q = c0702Gt2;
                Deflater deflater = new Deflater(-1, true);
                this.R = deflater;
                this.S = new ZX(c0702Gt2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.O) {
            case 0:
                ((ZX) this.S).close();
                break;
            default:
                ((CA0) this.S).close();
                break;
        }
    }
}
