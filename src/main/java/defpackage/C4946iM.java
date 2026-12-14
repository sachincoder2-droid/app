package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: iM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4946iM extends AbstractC5212jM {
    public final InputStream S;
    public final byte[] T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    public C4946iM(InputStream inputStream) {
        super(0);
        this.Z = Reader.READ_DONE;
        AbstractC7049qC0.a(inputStream, "input");
        this.S = inputStream;
        this.T = new byte[4096];
        this.U = 0;
        this.W = 0;
        this.Y = 0;
    }

    @Override // defpackage.AbstractC5212jM
    public final long A() {
        return I();
    }

    @Override // defpackage.AbstractC5212jM
    public final boolean B(int i) throws C9196yD0 {
        int iY;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            int i4 = this.U - this.W;
            byte[] bArr = this.T;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.W;
                    this.W = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw C9196yD0.c();
            }
            while (i3 < 10) {
                if (this.W == this.U) {
                    L(1);
                }
                int i6 = this.W;
                this.W = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw C9196yD0.c();
            return true;
        }
        if (i2 == 1) {
            M(8);
            return true;
        }
        if (i2 == 2) {
            M(H());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw C9196yD0.b();
            }
            M(4);
            return true;
        }
        do {
            iY = y();
            if (iY == 0) {
                break;
            }
        } while (B(iY));
        c(((i >>> 3) << 3) | 4);
        return true;
    }

    public final byte[] C(int i) throws IOException {
        byte[] bArrD = D(i);
        if (bArrD != null) {
            return bArrD;
        }
        int i2 = this.W;
        int i3 = this.U;
        int length = i3 - i2;
        this.Y += i3;
        this.W = 0;
        this.U = 0;
        ArrayList<byte[]> arrayListE = E(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.T, i2, bArr, 0, length);
        for (byte[] bArr2 : arrayListE) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] D(int i) throws IOException {
        if (i == 0) {
            return AbstractC7049qC0.b;
        }
        if (i < 0) {
            throw C9196yD0.d();
        }
        int i2 = this.Y;
        int i3 = this.W;
        int i4 = i2 + i3 + i;
        if (i4 - this.Q > 0) {
            throw new C9196yD0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.Z;
        if (i4 > i5) {
            M((i5 - i2) - i3);
            throw C9196yD0.e();
        }
        int i6 = this.U - i3;
        int i7 = i - i6;
        InputStream inputStream = this.S;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (C9196yD0 e) {
                e.O = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.T, this.W, bArr, 0, i6);
        this.Y += this.U;
        this.W = 0;
        this.U = 0;
        while (i6 < i) {
            try {
                int i8 = inputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw C9196yD0.e();
                }
                this.Y += i8;
                i6 += i8;
            } catch (C9196yD0 e2) {
                e2.O = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList E(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.S.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw C9196yD0.e();
                }
                this.Y += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int F() throws C9196yD0 {
        int i = this.W;
        if (this.U - i < 4) {
            L(4);
            i = this.W;
        }
        this.W = i + 4;
        byte[] bArr = this.T;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long G() throws C9196yD0 {
        int i = this.W;
        if (this.U - i < 8) {
            L(8);
            i = this.W;
        }
        this.W = i + 8;
        byte[] bArr = this.T;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public final int H() {
        int i;
        int i2 = this.W;
        int i3 = this.U;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.T;
            byte b = bArr[i2];
            if (b >= 0) {
                this.W = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.W = i5;
                return i;
            }
        }
        return (int) J();
    }

    public final long I() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.W;
        int i2 = this.U;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.T;
            byte b = bArr[i];
            if (b >= 0) {
                this.W = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.W = i4;
                return j;
            }
        }
        return J();
    }

    public final long J() throws C9196yD0 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.W == this.U) {
                L(1);
            }
            int i2 = this.W;
            this.W = i2 + 1;
            byte b = this.T[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw C9196yD0.c();
    }

    public final void K() {
        int i = this.U + this.V;
        this.U = i;
        int i2 = this.Y + i;
        int i3 = this.Z;
        if (i2 <= i3) {
            this.V = 0;
            return;
        }
        int i4 = i2 - i3;
        this.V = i4;
        this.U = i - i4;
    }

    public final void L(int i) throws C9196yD0 {
        if (N(i)) {
            return;
        }
        if (i <= (this.Q - this.Y) - this.W) {
            throw C9196yD0.e();
        }
        throw new C9196yD0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void M(int i) throws C9196yD0 {
        int i2 = this.U;
        int i3 = this.W;
        if (i <= i2 - i3 && i >= 0) {
            this.W = i3 + i;
            return;
        }
        InputStream inputStream = this.S;
        if (i < 0) {
            throw C9196yD0.d();
        }
        int i4 = this.Y;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.Z;
        if (i6 > i7) {
            M((i7 - i4) - i3);
            throw C9196yD0.e();
        }
        this.Y = i5;
        int i8 = i2 - i3;
        this.U = 0;
        this.W = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i8 += (int) jSkip;
                    }
                } catch (C9196yD0 e) {
                    e.O = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.Y += i8;
                K();
                throw th;
            }
        }
        this.Y += i8;
        K();
        if (i8 >= i) {
            return;
        }
        int i9 = this.U;
        int i10 = i9 - this.W;
        this.W = i9;
        L(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.U;
            if (i11 <= i12) {
                this.W = i11;
                return;
            } else {
                i10 += i12;
                this.W = i12;
                L(1);
            }
        }
    }

    public final boolean N(int i) throws IOException {
        int i2 = this.W;
        int i3 = i2 + i;
        int i4 = this.U;
        if (i3 <= i4) {
            throw new IllegalStateException(AbstractC1329Mu.g("refillBuffer() called when ", i, " bytes were already available in buffer"));
        }
        int i5 = this.Y;
        int i6 = this.Q;
        if (i > (i6 - i5) - i2 || i5 + i2 + i > this.Z) {
            return false;
        }
        byte[] bArr = this.T;
        if (i2 > 0) {
            if (i4 > i2) {
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            this.Y += i2;
            this.U -= i2;
            this.W = 0;
        }
        int i7 = this.U;
        int iMin = Math.min(bArr.length - i7, (i6 - this.Y) - i7);
        InputStream inputStream = this.S;
        try {
            int i8 = inputStream.read(bArr, i7, iMin);
            if (i8 == 0 || i8 < -1 || i8 > bArr.length) {
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
            }
            if (i8 <= 0) {
                return false;
            }
            this.U += i8;
            K();
            if (this.U >= i) {
                return true;
            }
            return N(i);
        } catch (C9196yD0 e) {
            e.O = true;
            throw e;
        }
    }

    @Override // defpackage.AbstractC5212jM
    public final void c(int i) throws C9196yD0 {
        if (this.X != i) {
            throw new C9196yD0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.AbstractC5212jM
    public final int d() {
        return this.Y + this.W;
    }

    @Override // defpackage.AbstractC5212jM
    public final boolean f() {
        return this.W == this.U && !N(1);
    }

    @Override // defpackage.AbstractC5212jM
    public final void h(int i) {
        this.Z = i;
        K();
    }

    @Override // defpackage.AbstractC5212jM
    public final int i(int i) throws C9196yD0 {
        if (i < 0) {
            throw C9196yD0.d();
        }
        int i2 = this.Y + this.W + i;
        int i3 = this.Z;
        if (i2 > i3) {
            throw C9196yD0.e();
        }
        this.Z = i2;
        K();
        return i3;
    }

    @Override // defpackage.AbstractC5212jM
    public final boolean j() {
        return I() != 0;
    }

    @Override // defpackage.AbstractC5212jM
    public final C1745Qu k() throws IOException {
        int iH = H();
        int i = this.U;
        int i2 = this.W;
        int i3 = i - i2;
        byte[] bArr = this.T;
        if (iH <= i3 && iH > 0) {
            C1745Qu c1745QuF = C1745Qu.f(bArr, i2, iH);
            this.W += iH;
            return c1745QuF;
        }
        if (iH == 0) {
            return C1745Qu.Q;
        }
        byte[] bArrD = D(iH);
        if (bArrD != null) {
            return C1745Qu.f(bArrD, 0, bArrD.length);
        }
        int i4 = this.W;
        int i5 = this.U;
        int length = i5 - i4;
        this.Y += i5;
        this.W = 0;
        this.U = 0;
        ArrayList<byte[]> arrayListE = E(iH - length);
        byte[] bArr2 = new byte[iH];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        for (byte[] bArr3 : arrayListE) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C1745Qu c1745Qu = C1745Qu.Q;
        return new C1745Qu(bArr2);
    }

    @Override // defpackage.AbstractC5212jM
    public final double l() {
        return Double.longBitsToDouble(G());
    }

    @Override // defpackage.AbstractC5212jM
    public final int m() {
        return H();
    }

    @Override // defpackage.AbstractC5212jM
    public final int n() {
        return F();
    }

    @Override // defpackage.AbstractC5212jM
    public final long o() {
        return G();
    }

    @Override // defpackage.AbstractC5212jM
    public final float p() {
        return Float.intBitsToFloat(F());
    }

    @Override // defpackage.AbstractC5212jM
    public final int q() {
        return H();
    }

    @Override // defpackage.AbstractC5212jM
    public final long r() {
        return I();
    }

    @Override // defpackage.AbstractC5212jM
    public final int s() {
        return F();
    }

    @Override // defpackage.AbstractC5212jM
    public final long t() {
        return G();
    }

    @Override // defpackage.AbstractC5212jM
    public final int u() {
        int iH = H();
        return (-(iH & 1)) ^ (iH >>> 1);
    }

    @Override // defpackage.AbstractC5212jM
    public final long v() {
        long jI = I();
        return (-(jI & 1)) ^ (jI >>> 1);
    }

    @Override // defpackage.AbstractC5212jM
    public final String w() throws C9196yD0 {
        int iH = H();
        byte[] bArr = this.T;
        if (iH > 0) {
            int i = this.U;
            int i2 = this.W;
            if (iH <= i - i2) {
                String str = new String(bArr, i2, iH, AbstractC7049qC0.a);
                this.W += iH;
                return str;
            }
        }
        if (iH == 0) {
            return "";
        }
        if (iH > this.U) {
            return new String(C(iH), AbstractC7049qC0.a);
        }
        L(iH);
        String str2 = new String(bArr, this.W, iH, AbstractC7049qC0.a);
        this.W += iH;
        return str2;
    }

    @Override // defpackage.AbstractC5212jM
    public final String x() throws IOException {
        int iH = H();
        int i = this.W;
        int i2 = this.U;
        int i3 = i2 - i;
        byte[] bArrC = this.T;
        if (iH <= i3 && iH > 0) {
            this.W = i + iH;
        } else {
            if (iH == 0) {
                return "";
            }
            i = 0;
            if (iH <= i2) {
                L(iH);
                this.W = iH;
            } else {
                bArrC = C(iH);
            }
        }
        return AbstractC4937iJ2.a.c(bArrC, i, iH);
    }

    @Override // defpackage.AbstractC5212jM
    public final int y() throws C9196yD0 {
        if (f()) {
            this.X = 0;
            return 0;
        }
        int iH = H();
        this.X = iH;
        if ((iH >>> 3) != 0) {
            return iH;
        }
        throw new C9196yD0("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.AbstractC5212jM
    public final int z() {
        return H();
    }
}
