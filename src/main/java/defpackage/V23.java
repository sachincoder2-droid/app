package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class V23 extends X23 {
    public final byte[] Q;

    public V23(byte[] bArr) {
        bArr.getClass();
        this.Q = bArr;
    }

    @Override // defpackage.X23
    public byte d(int i) {
        return this.Q[i];
    }

    @Override // defpackage.X23
    public byte e(int i) {
        return this.Q[i];
    }

    @Override // defpackage.X23
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X23) || g() != ((X23) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof V23)) {
            return obj.equals(this);
        }
        V23 v23 = (V23) obj;
        int i = this.O;
        int i2 = v23.O;
        if (i == 0 || i2 == 0 || i == i2) {
            return w(v23, 0, g());
        }
        return false;
    }

    @Override // defpackage.X23
    public int g() {
        return this.Q.length;
    }

    @Override // defpackage.X23
    public void h(int i, byte[] bArr, int i2, int i3) {
        System.arraycopy(this.Q, i, bArr, i2, i3);
    }

    @Override // defpackage.X23
    public final int i() {
        return 0;
    }

    @Override // defpackage.X23
    public final boolean j() {
        return true;
    }

    @Override // defpackage.X23
    public final int k(int i, int i2, int i3) {
        int iV = v() + i2;
        Charset charset = AbstractC5674l43.a;
        for (int i4 = iV; i4 < iV + i3; i4++) {
            i = (i * 31) + this.Q[i4];
        }
        return i;
    }

    @Override // defpackage.X23
    public final int l(int i, int i2, int i3) {
        int iV = v() + i2;
        AbstractC5153j73.a.getClass();
        return C7781sx0.k(i, this.Q, iV, i3 + iV);
    }

    @Override // defpackage.X23
    public final X23 m(int i, int i2) {
        int iQ = X23.q(i, i2, g());
        if (iQ == 0) {
            return X23.P;
        }
        return new P23(this.Q, v() + i, iQ);
    }

    @Override // defpackage.X23
    public final String n() {
        Charset charset = AbstractC5674l43.a;
        return new String(this.Q, v(), g(), charset);
    }

    @Override // defpackage.X23
    public final void o(AbstractC3702dh3 abstractC3702dh3) {
        ((C3528d33) abstractC3702dh3).f(this.Q, v(), g());
    }

    @Override // defpackage.X23
    public final boolean p() {
        int iV = v();
        return AbstractC5153j73.d(this.Q, iV, g() + iV);
    }

    public int v() {
        return 0;
    }

    public final boolean w(X23 x23, int i, int i2) {
        if (i2 > x23.g()) {
            throw new IllegalArgumentException("Length too large: " + i2 + g());
        }
        int i3 = i + i2;
        if (i3 > x23.g()) {
            int iG = x23.g();
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "Ran off end of other: ", ", ", ", ");
            sbK.append(iG);
            throw new IllegalArgumentException(sbK.toString());
        }
        if (!(x23 instanceof V23)) {
            return x23.m(i, i3).equals(m(0, i2));
        }
        V23 v23 = (V23) x23;
        int iV = v() + i2;
        int iV2 = v();
        int iV3 = v23.v() + i;
        while (iV2 < iV) {
            if (this.Q[iV2] != v23.Q[iV3]) {
                return false;
            }
            iV2++;
            iV3++;
        }
        return true;
    }
}
