package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Q53 extends X23 {
    public static final int[] V = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Reader.READ_DONE};
    public final int Q;
    public final X23 R;
    public final X23 S;
    public final int T;
    public final int U;

    public Q53(X23 x23, X23 x24) {
        this.R = x23;
        this.S = x24;
        int iG = x23.g();
        this.T = iG;
        this.Q = x24.g() + iG;
        this.U = Math.max(x23.i(), x24.i()) + 1;
    }

    public static int v(int i) {
        return i >= 47 ? Reader.READ_DONE : V[i];
    }

    @Override // defpackage.X23
    public final byte d(int i) {
        X23.u(i, this.Q);
        return e(i);
    }

    @Override // defpackage.X23
    public final byte e(int i) {
        int i2 = this.T;
        return i < i2 ? this.R.e(i) : this.S.e(i - i2);
    }

    @Override // defpackage.X23
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X23)) {
            return false;
        }
        X23 x23 = (X23) obj;
        int iG = x23.g();
        int i = this.Q;
        if (i != iG) {
            return false;
        }
        if (i == 0) {
            return true;
        }
        int i2 = this.O;
        int i3 = x23.O;
        if (i2 != 0 && i3 != 0 && i2 != i3) {
            return false;
        }
        L53 l53 = new L53(this);
        V23 v23A = l53.next();
        L53 l54 = new L53(x23);
        V23 v23A2 = l54.next();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int iG2 = v23A.g() - i4;
            int iG3 = v23A2.g() - i5;
            int iMin = Math.min(iG2, iG3);
            if (!(i4 == 0 ? v23A.w(v23A2, i5, iMin) : v23A2.w(v23A, i4, iMin))) {
                return false;
            }
            i6 += iMin;
            if (i6 >= i) {
                if (i6 == i) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iG2) {
                i4 = 0;
                v23A = l53.next();
            } else {
                i4 += iMin;
                v23A = v23A;
            }
            if (iMin == iG3) {
                v23A2 = l54.next();
                i5 = 0;
            } else {
                i5 += iMin;
            }
        }
    }

    @Override // defpackage.X23
    public final int g() {
        return this.Q;
    }

    @Override // defpackage.X23
    public final void h(int i, byte[] bArr, int i2, int i3) {
        int i4 = i + i3;
        X23 x23 = this.R;
        int i5 = this.T;
        if (i4 <= i5) {
            x23.h(i, bArr, i2, i3);
            return;
        }
        X23 x24 = this.S;
        if (i >= i5) {
            x24.h(i - i5, bArr, i2, i3);
            return;
        }
        int i6 = i5 - i;
        x23.h(i, bArr, i2, i6);
        x24.h(0, bArr, i2 + i6, i3 - i6);
    }

    @Override // defpackage.X23
    public final int i() {
        return this.U;
    }

    @Override // defpackage.X23, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C9430z53(this);
    }

    @Override // defpackage.X23
    public final boolean j() {
        return this.Q >= v(this.U);
    }

    @Override // defpackage.X23
    public final int k(int i, int i2, int i3) {
        int i4 = i2 + i3;
        X23 x23 = this.R;
        int i5 = this.T;
        if (i4 <= i5) {
            return x23.k(i, i2, i3);
        }
        X23 x24 = this.S;
        if (i2 >= i5) {
            return x24.k(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return x24.k(x23.k(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.X23
    public final int l(int i, int i2, int i3) {
        int i4 = i2 + i3;
        X23 x23 = this.R;
        int i5 = this.T;
        if (i4 <= i5) {
            return x23.l(i, i2, i3);
        }
        X23 x24 = this.S;
        if (i2 >= i5) {
            return x24.l(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return x24.l(x23.l(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.X23
    public final X23 m(int i, int i2) {
        int i3 = this.Q;
        int iQ = X23.q(i, i2, i3);
        if (iQ == 0) {
            return X23.P;
        }
        if (iQ == i3) {
            return this;
        }
        X23 x23 = this.R;
        int i4 = this.T;
        if (i2 <= i4) {
            return x23.m(i, i2);
        }
        X23 x24 = this.S;
        if (i < i4) {
            return new Q53(x23.m(i, x23.g()), x24.m(0, i2 - i4));
        }
        return x24.m(i - i4, i2 - i4);
    }

    @Override // defpackage.X23
    public final String n() {
        byte[] bArr;
        Charset charset = AbstractC5674l43.a;
        int iG = g();
        if (iG == 0) {
            bArr = AbstractC5674l43.b;
        } else {
            byte[] bArr2 = new byte[iG];
            h(0, bArr2, 0, iG);
            bArr = bArr2;
        }
        return new String(bArr, charset);
    }

    @Override // defpackage.X23
    public final void o(AbstractC3702dh3 abstractC3702dh3) {
        this.R.o(abstractC3702dh3);
        this.S.o(abstractC3702dh3);
    }

    @Override // defpackage.X23
    public final boolean p() {
        int iL = this.R.l(0, 0, this.T);
        X23 x23 = this.S;
        return x23.l(iL, 0, x23.g()) == 0;
    }

    @Override // defpackage.X23
    /* JADX INFO: renamed from: r */
    public final AbstractC8214uZ2 iterator() {
        return new C9430z53(this);
    }
}
