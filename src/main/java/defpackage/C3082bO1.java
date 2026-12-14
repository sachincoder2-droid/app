package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: bO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3082bO1 implements InterfaceC2365Wt {
    public final InterfaceC1564Pa2 O;
    public final C0702Gt P = new C0702Gt();
    public boolean Q;

    public C3082bO1(InterfaceC1564Pa2 interfaceC1564Pa2) {
        this.O = interfaceC1564Pa2;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt J(int i) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.f0(i);
        T();
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt M(byte[] bArr) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        C0702Gt c0702Gt = this.P;
        c0702Gt.getClass();
        c0702Gt.c0(bArr, 0, bArr.length);
        T();
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final long S(InterfaceC6656oj2 interfaceC6656oj2) throws IOException {
        long j = 0;
        while (true) {
            long jX = ((C2217Vi) interfaceC6656oj2).X(this.P, 8192L);
            if (jX == -1) {
                return j;
            }
            j += jX;
            T();
        }
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt T() {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        C0702Gt c0702Gt = this.P;
        long j = c0702Gt.P;
        if (j == 0) {
            j = 0;
        } else {
            A22 a22 = c0702Gt.O.g;
            int i = a22.c;
            if (i < 8192 && a22.e) {
                j -= (long) (i - a22.b);
            }
        }
        if (j > 0) {
            this.O.j(c0702Gt, j);
        }
        return this;
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC1564Pa2 interfaceC1564Pa2 = this.O;
        if (this.Q) {
            return;
        }
        C0702Gt c0702Gt = this.P;
        long j = c0702Gt.P;
        if (j > 0) {
            interfaceC1564Pa2.j(c0702Gt, j);
        }
        th = null;
        try {
            interfaceC1564Pa2.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.Q = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.InterfaceC2365Wt
    public final C0702Gt e() {
        return this.P;
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        return this.O.f();
    }

    @Override // defpackage.InterfaceC2365Wt, defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        C0702Gt c0702Gt = this.P;
        long j = c0702Gt.P;
        InterfaceC1564Pa2 interfaceC1564Pa2 = this.O;
        if (j > 0) {
            interfaceC1564Pa2.j(c0702Gt, j);
        }
        interfaceC1564Pa2.flush();
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt i(byte[] bArr, int i, int i2) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.c0(bArr, i, i2);
        T();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.Q;
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.j(c0702Gt, j);
        T();
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt j0(String str) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.v0(str);
        T();
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt l(C1849Ru c1849Ru) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.W(c1849Ru);
        T();
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt l0(long j) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.g0(j);
        T();
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt n(long j) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.k0(j);
        T();
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt t() {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        C0702Gt c0702Gt = this.P;
        long j = c0702Gt.P;
        if (j > 0) {
            this.O.j(c0702Gt, j);
        }
        return this;
    }

    public final String toString() {
        return "buffer(" + this.O + ')';
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt u(int i) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.t0(i);
        T();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.P.write(byteBuffer);
        T();
        return iWrite;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt x(int i) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        this.P.s0(i);
        T();
        return this;
    }
}
