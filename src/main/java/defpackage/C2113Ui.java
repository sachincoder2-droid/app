package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: Ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2113Ui implements InterfaceC1564Pa2 {
    public final /* synthetic */ int O;
    public final Object P;
    public final Object Q;

    public /* synthetic */ C2113Ui(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.O) {
            case 0:
                InterfaceC1564Pa2 interfaceC1564Pa2 = (InterfaceC1564Pa2) this.Q;
                C2321Wi c2321Wi = (C2321Wi) this.P;
                c2321Wi.i();
                try {
                    try {
                        interfaceC1564Pa2.close();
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
                ((OutputStream) this.P).close();
                return;
        }
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        switch (this.O) {
            case 0:
                return (C2321Wi) this.P;
            default:
                return (PB2) this.Q;
        }
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.O) {
            case 0:
                InterfaceC1564Pa2 interfaceC1564Pa2 = (InterfaceC1564Pa2) this.Q;
                C2321Wi c2321Wi = (C2321Wi) this.P;
                c2321Wi.i();
                try {
                    try {
                        interfaceC1564Pa2.flush();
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
                ((OutputStream) this.P).flush();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0088 A[LOOP:1: B:12:0x0055->B:25:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008a A[SYNTHETIC] */
    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) throws IOException {
        C2321Wi c2321Wi;
        switch (this.O) {
            case 0:
                AbstractC0762Hi.i(c0702Gt.P, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j <= 0) {
                        return;
                    }
                    A22 a22 = c0702Gt.O;
                    try {
                        try {
                            while (j2 < 65536) {
                                j2 += (long) (a22.c - a22.b);
                                if (j2 >= j) {
                                    j2 = j;
                                    InterfaceC1564Pa2 interfaceC1564Pa2 = (InterfaceC1564Pa2) this.Q;
                                    c2321Wi = (C2321Wi) this.P;
                                    c2321Wi.i();
                                    interfaceC1564Pa2.j(c0702Gt, j2);
                                    if (!c2321Wi.j()) {
                                        throw c2321Wi.k(null);
                                    }
                                    j -= j2;
                                } else {
                                    a22 = a22.f;
                                }
                            }
                            interfaceC1564Pa2.j(c0702Gt, j2);
                            if (!c2321Wi.j()) {
                                throw c2321Wi.k(null);
                            }
                            j -= j2;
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
                    InterfaceC1564Pa2 interfaceC1564Pa3 = (InterfaceC1564Pa2) this.Q;
                    c2321Wi = (C2321Wi) this.P;
                    c2321Wi.i();
                }
                break;
            default:
                AbstractC0762Hi.i(c0702Gt.P, 0L, j);
                while (j > 0) {
                    ((PB2) this.Q).f();
                    A22 a23 = c0702Gt.O;
                    int iMin = (int) Math.min(j, a23.c - a23.b);
                    ((OutputStream) this.P).write(a23.a, a23.b, iMin);
                    int i = a23.b + iMin;
                    a23.b = i;
                    long j3 = iMin;
                    j -= j3;
                    c0702Gt.P -= j3;
                    if (i == a23.c) {
                        c0702Gt.O = a23.a();
                        D22.a(a23);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.O) {
            case 0:
                return "AsyncTimeout.sink(" + ((InterfaceC1564Pa2) this.Q) + ')';
            default:
                return "sink(" + ((OutputStream) this.P) + ')';
        }
    }
}
