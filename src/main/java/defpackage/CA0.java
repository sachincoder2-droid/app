package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class CA0 implements InterfaceC6656oj2 {
    public final InterfaceC2469Xt O;
    public final Inflater P;
    public int Q;
    public boolean R;

    public CA0(C3349cO1 c3349cO1, Inflater inflater) {
        this.O = c3349cO1;
        this.P = inflater;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        do {
            long jC = c(c0702Gt, j);
            if (jC > 0) {
                return jC;
            }
            Inflater inflater = this.P;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.O.I());
        throw new EOFException("source exhausted prematurely");
    }

    public final long c(C0702Gt c0702Gt, long j) throws IOException {
        Inflater inflater = this.P;
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (!(!this.R)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            A22 a22V = c0702Gt.V(1);
            int iMin = (int) Math.min(j, 8192 - a22V.c);
            boolean zNeedsInput = inflater.needsInput();
            InterfaceC2469Xt interfaceC2469Xt = this.O;
            if (zNeedsInput && !interfaceC2469Xt.I()) {
                A22 a22 = interfaceC2469Xt.e().O;
                int i = a22.c;
                int i2 = a22.b;
                int i3 = i - i2;
                this.Q = i3;
                inflater.setInput(a22.a, i2, i3);
            }
            int iInflate = inflater.inflate(a22V.a, a22V.c, iMin);
            int i4 = this.Q;
            if (i4 != 0) {
                int remaining = i4 - inflater.getRemaining();
                this.Q -= remaining;
                interfaceC2469Xt.r(remaining);
            }
            if (iInflate > 0) {
                a22V.c += iInflate;
                long j2 = iInflate;
                c0702Gt.P += j2;
                return j2;
            }
            if (a22V.b == a22V.c) {
                c0702Gt.O = a22V.a();
                D22.a(a22V);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.R) {
            return;
        }
        this.P.end();
        this.R = true;
        this.O.close();
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.O.f();
    }

    public CA0(InterfaceC6656oj2 interfaceC6656oj2, Inflater inflater) {
        this(new C3349cO1(interfaceC6656oj2), inflater);
    }
}
