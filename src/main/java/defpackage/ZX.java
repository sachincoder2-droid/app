package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes2.dex */
public final class ZX implements InterfaceC1564Pa2 {
    public final /* synthetic */ int O = 0;
    public boolean P;
    public final Object Q;
    public final Object R;

    public ZX(C0702Gt c0702Gt, Deflater deflater) {
        this.Q = new C3082bO1(c0702Gt);
        this.R = deflater;
    }

    public void c(boolean z) throws IOException {
        A22 a22V;
        int iDeflate;
        InterfaceC2365Wt interfaceC2365Wt = (InterfaceC2365Wt) this.Q;
        C0702Gt c0702GtE = interfaceC2365Wt.e();
        while (true) {
            a22V = c0702GtE.V(1);
            Deflater deflater = (Deflater) this.R;
            byte[] bArr = a22V.a;
            if (z) {
                try {
                    int i = a22V.c;
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                int i2 = a22V.c;
                iDeflate = deflater.deflate(bArr, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                a22V.c += iDeflate;
                c0702GtE.P += (long) iDeflate;
                interfaceC2365Wt.T();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (a22V.b == a22V.c) {
            c0702GtE.O = a22V.a();
            D22.a(a22V);
        }
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.O) {
            case 0:
                Deflater deflater = (Deflater) this.R;
                if (this.P) {
                    return;
                }
                deflater.finish();
                c(false);
                th = null;
                try {
                    deflater.end();
                    break;
                } catch (Throwable th) {
                    if (th == null) {
                        th = th;
                    }
                }
                try {
                    ((InterfaceC2365Wt) this.Q).close();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                this.P = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                if (this.P) {
                    return;
                }
                this.P = true;
                C5561kf c5561kf = (C5561kf) this.R;
                c5561kf.getClass();
                C6376nh0 c6376nh0 = (C6376nh0) this.Q;
                PB2 pb2 = c6376nh0.e;
                c6376nh0.e = PB2.d;
                pb2.a();
                pb2.b();
                c5561kf.a = 3;
                return;
        }
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        switch (this.O) {
            case 0:
                return ((InterfaceC2365Wt) this.Q).f();
            default:
                return (C6376nh0) this.Q;
        }
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.O) {
            case 0:
                c(true);
                ((InterfaceC2365Wt) this.Q).flush();
                break;
            default:
                if (!this.P) {
                    ((InterfaceC2365Wt) ((C5561kf) this.R).e).flush();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) throws IOException {
        switch (this.O) {
            case 0:
                AbstractC0762Hi.i(c0702Gt.P, 0L, j);
                while (j > 0) {
                    A22 a22 = c0702Gt.O;
                    int iMin = (int) Math.min(j, a22.c - a22.b);
                    ((Deflater) this.R).setInput(a22.a, a22.b, iMin);
                    c(false);
                    long j2 = iMin;
                    c0702Gt.P -= j2;
                    int i = a22.b + iMin;
                    a22.b = i;
                    if (i == a22.c) {
                        c0702Gt.O = a22.a();
                        D22.a(a22);
                    }
                    j -= j2;
                }
                return;
            default:
                if (!(!this.P)) {
                    throw new IllegalStateException("closed".toString());
                }
                AbstractC5471kJ2.c(c0702Gt.P, 0L, j);
                ((InterfaceC2365Wt) ((C5561kf) this.R).e).j(c0702Gt, j);
                return;
        }
    }

    public String toString() {
        switch (this.O) {
            case 0:
                return "DeflaterSink(" + ((InterfaceC2365Wt) this.Q) + ')';
            default:
                return super.toString();
        }
    }

    public ZX(C5561kf c5561kf) {
        this.R = c5561kf;
        this.Q = new C6376nh0(((InterfaceC2365Wt) c5561kf.e).f());
    }
}
