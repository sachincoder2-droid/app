package defpackage;

/* JADX INFO: renamed from: Ou, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1537Ou extends C1745Qu {
    public final int S;
    public final int T;

    public C1537Ou(byte[] bArr, int i, int i2) {
        super(bArr);
        C1745Qu.e(i, i + i2, bArr.length);
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.C1745Qu
    public final byte d(int i) {
        int i2 = this.T;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.P[this.S + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC6494o8.j("Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.C1745Qu
    public final void g(int i, byte[] bArr) {
        System.arraycopy(this.P, this.S, bArr, 0, i);
    }

    @Override // defpackage.C1745Qu
    public final int h() {
        return this.S;
    }

    @Override // defpackage.C1745Qu
    public final byte i(int i) {
        return this.P[this.S + i];
    }

    @Override // defpackage.C1745Qu
    public final int size() {
        return this.T;
    }
}
