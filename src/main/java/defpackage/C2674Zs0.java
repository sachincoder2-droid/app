package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: Zs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2674Zs0 implements InterfaceC6656oj2 {
    public final InterfaceC2469Xt O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;

    public C2674Zs0(InterfaceC2469Xt interfaceC2469Xt) {
        this.O = interfaceC2469Xt;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        int i;
        int i2;
        do {
            int i3 = this.S;
            InterfaceC2469Xt interfaceC2469Xt = this.O;
            if (i3 != 0) {
                long jX = interfaceC2469Xt.X(c0702Gt, Math.min(j, i3));
                if (jX == -1) {
                    return -1L;
                }
                this.S -= (int) jX;
                return jX;
            }
            interfaceC2469Xt.r(this.T);
            this.T = 0;
            if ((this.Q & 4) != 0) {
                return -1L;
            }
            i = this.R;
            int iT = AbstractC5471kJ2.t(interfaceC2469Xt);
            this.S = iT;
            this.P = iT;
            int i4 = interfaceC2469Xt.readByte() & 255;
            this.Q = interfaceC2469Xt.readByte() & 255;
            Logger logger = C2946at0.S;
            if (logger.isLoggable(Level.FINE)) {
                C1849Ru c1849Ru = AbstractC1115Ks0.a;
                logger.fine(AbstractC1115Ks0.a(true, this.R, this.P, i4, this.Q));
            }
            i2 = interfaceC2469Xt.readInt() & Reader.READ_DONE;
            this.R = i2;
            if (i4 != 9) {
                throw new IOException(AbstractC0094Ax.e(i4, " != TYPE_CONTINUATION"));
            }
        } while (i2 == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.O.f();
    }
}
