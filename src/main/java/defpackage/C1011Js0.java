package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Js0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1011Js0 extends AbstractC0595Fs0 {
    public boolean R;

    @Override // defpackage.AbstractC0595Fs0, defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.R) {
            return -1L;
        }
        long jX = super.X(c0702Gt, j);
        if (jX != -1) {
            return jX;
        }
        this.R = true;
        c();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.P) {
            return;
        }
        if (!this.R) {
            c();
        }
        this.P = true;
    }
}
