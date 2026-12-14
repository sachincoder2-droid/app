package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P23 extends V23 {
    public final int R;
    public final int S;

    public P23(byte[] bArr, int i, int i2) {
        super(bArr);
        X23.q(i, i + i2, bArr.length);
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.V23, defpackage.X23
    public final byte d(int i) {
        X23.u(i, this.S);
        return this.Q[this.R + i];
    }

    @Override // defpackage.V23, defpackage.X23
    public final byte e(int i) {
        return this.Q[this.R + i];
    }

    @Override // defpackage.V23, defpackage.X23
    public final int g() {
        return this.S;
    }

    @Override // defpackage.V23, defpackage.X23
    public final void h(int i, byte[] bArr, int i2, int i3) {
        System.arraycopy(this.Q, this.R + i, bArr, i2, i3);
    }

    @Override // defpackage.V23
    public final int v() {
        return this.R;
    }
}
