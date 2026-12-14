package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Is0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0907Is0 extends AbstractC0595Fs0 {
    public long R;
    public final /* synthetic */ C5561kf S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0907Is0(C5561kf c5561kf, long j) {
        super(c5561kf);
        this.S = c5561kf;
        this.R = j;
        if (j == 0) {
            c();
        }
    }

    @Override // defpackage.AbstractC0595Fs0, defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.R;
        if (j2 == 0) {
            return -1L;
        }
        long jX = super.X(c0702Gt, Math.min(j2, j));
        if (jX == -1) {
            ((C5490kO1) this.S.c).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c();
            throw protocolException;
        }
        long j3 = this.R - jX;
        this.R = j3;
        if (j3 == 0) {
            c();
        }
        return jX;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.P) {
            return;
        }
        if (this.R != 0) {
            try {
                zU = AbstractC5471kJ2.u(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                ((C5490kO1) this.S.c).k();
                c();
            }
        }
        this.P = true;
    }
}
