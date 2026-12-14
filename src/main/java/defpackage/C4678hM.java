package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;

/* JADX INFO: renamed from: hM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4678hM extends AbstractC5212jM {
    public final byte[] S;
    public int T;
    public int U;
    public int V;
    public final int W;
    public int X;
    public int Y;

    public C4678hM(byte[] bArr, int i, int i2, boolean z) {
        super(0);
        this.Y = Reader.READ_DONE;
        this.S = bArr;
        this.T = i2 + i;
        this.V = i;
        this.W = i;
    }

    @Override // defpackage.AbstractC5212jM
    public final long A() {
        return F();
    }

    @Override // defpackage.AbstractC5212jM
    public final boolean B(int i) throws C9196yD0 {
        int iY;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            int i4 = this.T - this.V;
            byte[] bArr = this.S;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.V;
                    this.V = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw C9196yD0.c();
            }
            while (i3 < 10) {
                int i6 = this.V;
                if (i6 == this.T) {
                    throw C9196yD0.e();
                }
                this.V = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw C9196yD0.c();
            return true;
        }
        if (i2 == 1) {
            I(8);
            return true;
        }
        if (i2 == 2) {
            I(E());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw C9196yD0.b();
            }
            I(4);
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

    public final int C() throws C9196yD0 {
        int i = this.V;
        if (this.T - i < 4) {
            throw C9196yD0.e();
        }
        this.V = i + 4;
        byte[] bArr = this.S;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long D() throws C9196yD0 {
        int i = this.V;
        if (this.T - i < 8) {
            throw C9196yD0.e();
        }
        this.V = i + 8;
        byte[] bArr = this.S;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public final int E() {
        int i;
        int i2 = this.V;
        int i3 = this.T;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.S;
            byte b = bArr[i2];
            if (b >= 0) {
                this.V = i4;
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
                this.V = i5;
                return i;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.V;
        int i2 = this.T;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.S;
            byte b = bArr[i];
            if (b >= 0) {
                this.V = i3;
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
                this.V = i4;
                return j;
            }
        }
        return G();
    }

    public final long G() throws C9196yD0 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.V;
            if (i2 == this.T) {
                throw C9196yD0.e();
            }
            this.V = i2 + 1;
            byte b = this.S[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw C9196yD0.c();
    }

    public final void H() {
        int i = this.T + this.U;
        this.T = i;
        int i2 = i - this.W;
        int i3 = this.Y;
        if (i2 <= i3) {
            this.U = 0;
            return;
        }
        int i4 = i2 - i3;
        this.U = i4;
        this.T = i - i4;
    }

    public final void I(int i) throws C9196yD0 {
        if (i >= 0) {
            int i2 = this.T;
            int i3 = this.V;
            if (i <= i2 - i3) {
                this.V = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw C9196yD0.e();
        }
        throw C9196yD0.d();
    }

    @Override // defpackage.AbstractC5212jM
    public final void c(int i) throws C9196yD0 {
        if (this.X != i) {
            throw new C9196yD0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.AbstractC5212jM
    public final int d() {
        return this.V - this.W;
    }

    @Override // defpackage.AbstractC5212jM
    public final boolean f() {
        return this.V == this.T;
    }

    @Override // defpackage.AbstractC5212jM
    public final void h(int i) {
        this.Y = i;
        H();
    }

    @Override // defpackage.AbstractC5212jM
    public final int i(int i) throws C9196yD0 {
        if (i < 0) {
            throw C9196yD0.d();
        }
        int iD = d() + i;
        if (iD < 0) {
            throw new C9196yD0("Failed to parse the message.");
        }
        int i2 = this.Y;
        if (iD > i2) {
            throw C9196yD0.e();
        }
        this.Y = iD;
        H();
        return i2;
    }

    @Override // defpackage.AbstractC5212jM
    public final boolean j() {
        return F() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // defpackage.AbstractC5212jM
    public final C1745Qu k() throws C9196yD0 {
        byte[] bArrCopyOfRange;
        int iE = E();
        byte[] bArr = this.S;
        if (iE > 0) {
            int i = this.T;
            int i2 = this.V;
            if (iE <= i - i2) {
                C1745Qu c1745QuF = C1745Qu.f(bArr, i2, iE);
                this.V += iE;
                return c1745QuF;
            }
        }
        if (iE == 0) {
            return C1745Qu.Q;
        }
        if (iE > 0) {
            int i3 = this.T;
            int i4 = this.V;
            if (iE <= i3 - i4) {
                int i5 = iE + i4;
                this.V = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iE <= 0) {
                    throw C9196yD0.e();
                }
                if (iE == 0) {
                    throw C9196yD0.d();
                }
                bArrCopyOfRange = AbstractC7049qC0.b;
            }
        } else {
            if (iE <= 0) {
                throw C9196yD0.e();
            }
            if (iE == 0) {
                throw C9196yD0.d();
            }
            bArrCopyOfRange = AbstractC7049qC0.b;
        }
        C1745Qu c1745Qu = C1745Qu.Q;
        return new C1745Qu(bArrCopyOfRange);
    }

    @Override // defpackage.AbstractC5212jM
    public final double l() {
        return Double.longBitsToDouble(D());
    }

    @Override // defpackage.AbstractC5212jM
    public final int m() {
        return E();
    }

    @Override // defpackage.AbstractC5212jM
    public final int n() {
        return C();
    }

    @Override // defpackage.AbstractC5212jM
    public final long o() {
        return D();
    }

    @Override // defpackage.AbstractC5212jM
    public final float p() {
        return Float.intBitsToFloat(C());
    }

    @Override // defpackage.AbstractC5212jM
    public final int q() {
        return E();
    }

    @Override // defpackage.AbstractC5212jM
    public final long r() {
        return F();
    }

    @Override // defpackage.AbstractC5212jM
    public final int s() {
        return C();
    }

    @Override // defpackage.AbstractC5212jM
    public final long t() {
        return D();
    }

    @Override // defpackage.AbstractC5212jM
    public final int u() {
        int iE = E();
        return (-(iE & 1)) ^ (iE >>> 1);
    }

    @Override // defpackage.AbstractC5212jM
    public final long v() {
        long jF = F();
        return (-(jF & 1)) ^ (jF >>> 1);
    }

    @Override // defpackage.AbstractC5212jM
    public final String w() throws C9196yD0 {
        int iE = E();
        if (iE > 0) {
            int i = this.T;
            int i2 = this.V;
            if (iE <= i - i2) {
                String str = new String(this.S, i2, iE, AbstractC7049qC0.a);
                this.V += iE;
                return str;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE < 0) {
            throw C9196yD0.d();
        }
        throw C9196yD0.e();
    }

    @Override // defpackage.AbstractC5212jM
    public final String x() throws C9196yD0 {
        int iE = E();
        if (iE > 0) {
            int i = this.T;
            int i2 = this.V;
            if (iE <= i - i2) {
                String strC = AbstractC4937iJ2.a.c(this.S, i2, iE);
                this.V += iE;
                return strC;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE <= 0) {
            throw C9196yD0.d();
        }
        throw C9196yD0.e();
    }

    @Override // defpackage.AbstractC5212jM
    public final int y() throws C9196yD0 {
        if (f()) {
            this.X = 0;
            return 0;
        }
        int iE = E();
        this.X = iE;
        if ((iE >>> 3) != 0) {
            return iE;
        }
        throw new C9196yD0("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.AbstractC5212jM
    public final int z() {
        return E();
    }
}
