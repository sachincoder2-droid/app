package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Fc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0531Fc0 implements InterfaceC6656oj2 {
    public final PE0 O;
    public long P;
    public boolean Q;

    public C0531Fc0(PE0 pe0, long j) {
        this.O = pe0;
        this.P = j;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) {
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = 1;
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        PE0 pe0 = this.O;
        long j5 = this.P;
        pe0.getClass();
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        long j6 = j + j5;
        long j7 = j5;
        while (true) {
            if (j7 < j6) {
                A22 a22V = c0702Gt.V(i2);
                byte[] bArr = a22V.a;
                int i3 = a22V.c;
                j2 = j5;
                int iMin = (int) Math.min(j6 - j7, 8192 - i3);
                synchronized (pe0) {
                    pe0.S.seek(j7);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i4 = pe0.S.read(bArr, i3, iMin - i);
                            if (i4 != -1) {
                                i += i4;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (a22V.b == a22V.c) {
                        c0702Gt.O = a22V.a();
                        D22.a(a22V);
                    }
                    if (j2 == j7) {
                        j4 = -1;
                        j3 = -1;
                        break;
                    }
                } else {
                    a22V.c += i;
                    long j8 = i;
                    j7 += j8;
                    c0702Gt.P += j8;
                    j5 = j2;
                    i2 = 1;
                }
            } else {
                j2 = j5;
            }
            j3 = j7 - j2;
            j4 = -1;
            break;
        }
        if (j3 != j4) {
            this.P += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        PE0 pe0 = this.O;
        ReentrantLock reentrantLock = pe0.R;
        reentrantLock.lock();
        try {
            int i = pe0.Q - 1;
            pe0.Q = i;
            if (i == 0 && pe0.P) {
                reentrantLock.unlock();
                synchronized (pe0) {
                    pe0.S.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return PB2.d;
    }
}
