package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: Vi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2217Vi implements InterfaceC6656oj2 {
    public final /* synthetic */ int O;
    public final Object P;
    public final Object Q;

    public /* synthetic */ C2217Vi(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        boolean z;
        Object obj = this.P;
        Object obj2 = this.Q;
        switch (this.O) {
            case 0:
                InterfaceC6656oj2 interfaceC6656oj2 = (InterfaceC6656oj2) obj2;
                C2321Wi c2321Wi = (C2321Wi) obj;
                c2321Wi.i();
                try {
                    try {
                        long jX = interfaceC6656oj2.X(c0702Gt, j);
                        if (c2321Wi.j()) {
                            throw c2321Wi.k(null);
                        }
                        return jX;
                    } catch (IOException e) {
                        if (c2321Wi.j()) {
                            throw c2321Wi.k(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    c2321Wi.j();
                    throw th;
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
                }
                try {
                    ((PB2) obj2).f();
                    A22 a22V = c0702Gt.V(1);
                    int i = ((InputStream) obj).read(a22V.a, a22V.c, (int) Math.min(j, 8192 - a22V.c));
                    if (i == -1) {
                        if (a22V.b == a22V.c) {
                            c0702Gt.O = a22V.a();
                            D22.a(a22V);
                        }
                        return -1L;
                    }
                    a22V.c += i;
                    long j2 = i;
                    c0702Gt.P += j2;
                    return j2;
                } catch (AssertionError e2) {
                    Logger logger = AbstractC6951pq1.a;
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        z = message != null ? AbstractC5868ln2.x(message, "getsockname failed", false) : false;
                    }
                    if (z) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.O) {
            case 0:
                InterfaceC6656oj2 interfaceC6656oj2 = (InterfaceC6656oj2) this.Q;
                C2321Wi c2321Wi = (C2321Wi) this.P;
                c2321Wi.i();
                try {
                    try {
                        interfaceC6656oj2.close();
                        if (c2321Wi.j()) {
                            throw c2321Wi.k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!c2321Wi.j()) {
                            throw e;
                        }
                        throw c2321Wi.k(e);
                    }
                } catch (Throwable th) {
                    c2321Wi.j();
                    throw th;
                }
            default:
                ((InputStream) this.P).close();
                return;
        }
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        switch (this.O) {
            case 0:
                return (C2321Wi) this.P;
            default:
                return (PB2) this.Q;
        }
    }

    public final String toString() {
        switch (this.O) {
            case 0:
                return "AsyncTimeout.source(" + ((InterfaceC6656oj2) this.Q) + ')';
            default:
                return "source(" + ((InputStream) this.P) + ')';
        }
    }
}
