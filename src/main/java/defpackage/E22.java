package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class E22 extends C1849Ru {
    public final transient byte[][] S;
    public final transient int[] T;

    public E22(byte[][] bArr, int[] iArr) {
        super(C1849Ru.R.O);
        this.S = bArr;
        this.T = iArr;
    }

    @Override // defpackage.C1849Ru
    public final String a() {
        return s().a();
    }

    @Override // defpackage.C1849Ru
    public final C1849Ru c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.S;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.T;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        return new C1849Ru(messageDigest.digest());
    }

    @Override // defpackage.C1849Ru
    public final int d() {
        return this.T[this.S.length - 1];
    }

    @Override // defpackage.C1849Ru
    public final String e() {
        return s().e();
    }

    @Override // defpackage.C1849Ru
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1849Ru) {
            C1849Ru c1849Ru = (C1849Ru) obj;
            if (c1849Ru.d() == d() && k(0, c1849Ru, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.C1849Ru
    public final int f(int i, byte[] bArr) {
        return s().f(i, bArr);
    }

    @Override // defpackage.C1849Ru
    public final byte[] h() {
        return r();
    }

    @Override // defpackage.C1849Ru
    public final int hashCode() {
        int i = this.P;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.S;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.T;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.P = i3;
        return i3;
    }

    @Override // defpackage.C1849Ru
    public final byte i(int i) {
        byte[][] bArr = this.S;
        int length = bArr.length - 1;
        int[] iArr = this.T;
        AbstractC0762Hi.i(iArr[length], i, 1L);
        int iH = I73.h(this, i);
        return bArr[iH][(i - (iH == 0 ? 0 : iArr[iH - 1])) + iArr[bArr.length + iH]];
    }

    @Override // defpackage.C1849Ru
    public final int j(int i, byte[] bArr) {
        return s().j(i, bArr);
    }

    @Override // defpackage.C1849Ru
    public final boolean k(int i, C1849Ru c1849Ru, int i2) {
        if (i < 0 || i > d() - i2) {
            return false;
        }
        int i3 = i2 + i;
        int iH = I73.h(this, i);
        int i4 = 0;
        while (i < i3) {
            int[] iArr = this.T;
            int i5 = iH == 0 ? 0 : iArr[iH - 1];
            int i6 = iArr[iH] - i5;
            byte[][] bArr = this.S;
            int i7 = iArr[bArr.length + iH];
            int iMin = Math.min(i3, i6 + i5) - i;
            if (!c1849Ru.l(i4, bArr[iH], (i - i5) + i7, iMin)) {
                return false;
            }
            i4 += iMin;
            i += iMin;
            iH++;
        }
        return true;
    }

    @Override // defpackage.C1849Ru
    public final boolean l(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > d() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iH = I73.h(this, i);
        while (i < i4) {
            int[] iArr = this.T;
            int i5 = iH == 0 ? 0 : iArr[iH - 1];
            int i6 = iArr[iH] - i5;
            byte[][] bArr2 = this.S;
            int i7 = iArr[bArr2.length + iH];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!AbstractC0762Hi.h(bArr2[iH], (i - i5) + i7, bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iH++;
        }
        return true;
    }

    @Override // defpackage.C1849Ru
    public final C1849Ru m(int i, int i2) {
        if (i2 == -1234567890) {
            i2 = d();
        }
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("beginIndex=", i, " < 0").toString());
        }
        if (i2 > d()) {
            StringBuilder sbH = AbstractC6079mb1.h("endIndex=", i2, " > length(");
            sbH.append(d());
            sbH.append(')');
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i2, i, "endIndex=", " < beginIndex=").toString());
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return C1849Ru.R;
        }
        int iH = I73.h(this, i);
        int iH2 = I73.h(this, i2 - 1);
        int i4 = iH2 + 1;
        byte[][] bArr = this.S;
        AbstractC5813lb3.d(i4, bArr.length);
        byte[][] bArr2 = (byte[][]) Arrays.copyOfRange(bArr, iH, i4);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.T;
        if (iH <= iH2) {
            int i5 = iH;
            int i6 = 0;
            while (true) {
                iArr[i6] = Math.min(iArr2[i5] - i, i3);
                int i7 = i6 + 1;
                iArr[i6 + bArr2.length] = iArr2[bArr.length + i5];
                if (i5 == iH2) {
                    break;
                }
                i5++;
                i6 = i7;
            }
        }
        int i8 = iH != 0 ? iArr2[iH - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i8) + iArr[length];
        return new E22(bArr2, iArr);
    }

    @Override // defpackage.C1849Ru
    public final C1849Ru o() {
        return s().o();
    }

    @Override // defpackage.C1849Ru
    public final void q(C0702Gt c0702Gt, int i) {
        int iH = I73.h(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.T;
            int i3 = iH == 0 ? 0 : iArr[iH - 1];
            int i4 = iArr[iH] - i3;
            byte[][] bArr = this.S;
            int i5 = iArr[bArr.length + iH];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            A22 a22 = new A22(bArr[iH], i6, i6 + iMin, true, false);
            A22 a23 = c0702Gt.O;
            if (a23 == null) {
                a22.g = a22;
                a22.f = a22;
                c0702Gt.O = a22;
            } else {
                a23.g.b(a22);
            }
            i2 += iMin;
            iH++;
        }
        c0702Gt.P += (long) i;
    }

    public final byte[] r() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.S;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.T;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            System.arraycopy(bArr2[i], i4, bArr, i3, (i4 + i6) - i4);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public final C1849Ru s() {
        return new C1849Ru(r());
    }

    @Override // defpackage.C1849Ru
    public final String toString() {
        return s().toString();
    }
}
