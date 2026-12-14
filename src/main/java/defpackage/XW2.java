package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class XW2 extends PN1 implements Serializable {
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;

    public XW2(int i, int i2) {
        int i3 = ~i;
        this.Q = i;
        this.R = i2;
        this.S = 0;
        this.T = 0;
        this.U = i3;
        this.V = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
        }
        for (int i4 = 0; i4 < 64; i4++) {
            e();
        }
    }

    @Override // defpackage.PN1
    public final int a(int i) {
        return ((-i) >> 31) & (e() >>> (32 - i));
    }

    @Override // defpackage.PN1
    public final int e() {
        int i = this.Q;
        int i2 = i ^ (i >>> 2);
        this.Q = this.R;
        this.R = this.S;
        this.S = this.T;
        int i3 = this.U;
        this.T = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.U = i4;
        int i5 = this.V + 362437;
        this.V = i5;
        return i4 + i5;
    }
}
