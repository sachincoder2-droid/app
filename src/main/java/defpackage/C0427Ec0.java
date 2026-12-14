package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Ec0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0427Ec0 implements InterfaceC1564Pa2 {
    public final PE0 O;
    public long P;
    public boolean Q;

    public C0427Ec0(PE0 pe0, long j) {
        this.O = pe0;
        this.P = j;
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        return PB2.d;
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        PE0 pe0 = this.O;
        synchronized (pe0) {
            pe0.S.getFD().sync();
        }
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        PE0 pe0 = this.O;
        long j2 = this.P;
        pe0.getClass();
        AbstractC0762Hi.i(c0702Gt.P, 0L, j);
        long j3 = j2 + j;
        while (j2 < j3) {
            A22 a22 = c0702Gt.O;
            int iMin = (int) Math.min(j3 - j2, a22.c - a22.b);
            byte[] bArr = a22.a;
            int i = a22.b;
            synchronized (pe0) {
                pe0.S.seek(j2);
                pe0.S.write(bArr, i, iMin);
            }
            int i2 = a22.b + iMin;
            a22.b = i2;
            long j4 = iMin;
            j2 += j4;
            c0702Gt.P -= j4;
            if (i2 == a22.c) {
                c0702Gt.O = a22.a();
                D22.a(a22);
            }
        }
        this.P += j;
    }
}
