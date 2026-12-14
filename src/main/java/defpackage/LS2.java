package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes2.dex */
public final class LS2 implements Closeable {
    public final InterfaceC2365Wt O;
    public final Random P;
    public final boolean Q;
    public final boolean R;
    public final long S;
    public final C0702Gt U;
    public boolean V;
    public C0544Ff1 W;
    public final C0702Gt T = new C0702Gt();
    public final byte[] X = new byte[4];
    public final C0494Et Y = new C0494Et();

    public LS2(C3082bO1 c3082bO1, Random random, boolean z, boolean z2, long j) {
        this.O = c3082bO1;
        this.P = random;
        this.Q = z;
        this.R = z2;
        this.S = j;
        this.U = c3082bO1.P;
    }

    public final void c(int i, C1849Ru c1849Ru) {
        if (this.V) {
            throw new IOException("closed");
        }
        int iD = c1849Ru.d();
        if (iD > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        C0702Gt c0702Gt = this.U;
        c0702Gt.f0(i | 128);
        c0702Gt.f0(iD | 128);
        Random random = this.P;
        byte[] bArr = this.X;
        random.nextBytes(bArr);
        c0702Gt.c0(bArr, 0, bArr.length);
        if (iD > 0) {
            long j = c0702Gt.P;
            c1849Ru.q(c0702Gt, c1849Ru.d());
            C0494Et c0494Et = this.Y;
            c0702Gt.F(c0494Et);
            c0494Et.d(j);
            AbstractC6374ng3.e(c0494Et, bArr);
            c0494Et.close();
        }
        this.O.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        C0544Ff1 c0544Ff1 = this.W;
        if (c0544Ff1 != null) {
            c0544Ff1.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0142  */
    public final void d(int i, C1849Ru c1849Ru) throws IOException {
        byte[] bArr;
        if (this.V) {
            throw new IOException("closed");
        }
        C0702Gt c0702Gt = this.T;
        c0702Gt.getClass();
        c1849Ru.q(c0702Gt, c1849Ru.d());
        int i2 = i | 128;
        if (this.Q && c1849Ru.O.length >= this.S) {
            C0544Ff1 c0544Ff1 = this.W;
            if (c0544Ff1 == null) {
                c0544Ff1 = new C0544Ff1(this.R, 0);
                this.W = c0544Ff1;
            }
            C0702Gt c0702Gt2 = c0544Ff1.Q;
            if (c0702Gt2.P != 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (c0544Ff1.P) {
                ((Deflater) c0544Ff1.R).reset();
            }
            long j = c0702Gt.P;
            ZX zx = (ZX) c0544Ff1.S;
            zx.j(c0702Gt, j);
            zx.flush();
            C1849Ru c1849Ru2 = AbstractC0648Gf1.a;
            if (c0702Gt2.y(c0702Gt2.P - ((long) c1849Ru2.O.length), c1849Ru2)) {
                long j2 = c0702Gt2.P - ((long) 4);
                C0494Et c0494EtF = c0702Gt2.F(AbstractC0762Hi.a);
                try {
                    c0494EtF.c(j2);
                    AbstractC8254uh3.a(c0494EtF, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(c0494EtF, th);
                        throw th2;
                    }
                }
            } else {
                c0702Gt2.f0(0);
            }
            c0702Gt.j(c0702Gt2, c0702Gt2.P);
            i2 = i | 192;
        }
        long j3 = c0702Gt.P;
        C0702Gt c0702Gt3 = this.U;
        c0702Gt3.f0(i2);
        if (j3 > 125) {
            if (j3 <= 65535) {
                c0702Gt3.f0(254);
                c0702Gt3.t0((int) j3);
            } else {
                c0702Gt3.f0(255);
                A22 a22V = c0702Gt3.V(8);
                int i3 = a22V.c;
                byte[] bArr2 = a22V.a;
                bArr2[i3] = (byte) ((j3 >>> 56) & 255);
                bArr2[i3 + 1] = (byte) ((j3 >>> 48) & 255);
                bArr2[i3 + 2] = (byte) ((j3 >>> 40) & 255);
                bArr2[i3 + 3] = (byte) ((j3 >>> 32) & 255);
                bArr2[i3 + 4] = (byte) ((j3 >>> 24) & 255);
                bArr2[i3 + 5] = (byte) ((j3 >>> 16) & 255);
                bArr2[i3 + 6] = (byte) ((j3 >>> 8) & 255);
                bArr2[i3 + 7] = (byte) (j3 & 255);
                a22V.c = i3 + 8;
                c0702Gt3.P += 8;
            }
            Random random = this.P;
            bArr = this.X;
            random.nextBytes(bArr);
            c0702Gt3.c0(bArr, 0, bArr.length);
            if (j3 > 0) {
                C0494Et c0494Et = this.Y;
                c0702Gt.F(c0494Et);
                c0494Et.d(0L);
                AbstractC6374ng3.e(c0494Et, bArr);
                c0494Et.close();
            }
            c0702Gt3.j(c0702Gt, j3);
            this.O.t();
        }
        c0702Gt3.f0(((int) j3) | 128);
        Random random2 = this.P;
        bArr = this.X;
        random2.nextBytes(bArr);
        c0702Gt3.c0(bArr, 0, bArr.length);
        if (j3 > 0) {
            C0494Et c0494Et2 = this.Y;
            c0702Gt.F(c0494Et2);
            c0494Et2.d(0L);
            AbstractC6374ng3.e(c0494Et2, bArr);
            c0494Et2.close();
        }
        c0702Gt3.j(c0702Gt, j3);
        this.O.t();
    }
}
