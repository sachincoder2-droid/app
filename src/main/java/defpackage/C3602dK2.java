package defpackage;

import java.util.List;

/* JADX INFO: renamed from: dK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3602dK2 extends AbstractC3067bK2 {
    public final String O;
    public final List P;
    public final int Q;
    public final AbstractC8032tt R;
    public final float S;
    public final AbstractC8032tt T;
    public final float U;
    public final float V;
    public final int W;
    public final int X;
    public final float Y;
    public final float Z;
    public final float a0;
    public final float b0;

    public C3602dK2(String str, List list, int i, AbstractC8032tt abstractC8032tt, float f, AbstractC8032tt abstractC8032tt2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.O = str;
        this.P = list;
        this.Q = i;
        this.R = abstractC8032tt;
        this.S = f;
        this.T = abstractC8032tt2;
        this.U = f2;
        this.V = f3;
        this.W = i2;
        this.X = i3;
        this.Y = f4;
        this.Z = f5;
        this.a0 = f6;
        this.b0 = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3602dK2.class == obj.getClass()) {
            C3602dK2 c3602dK2 = (C3602dK2) obj;
            return AbstractC2894ag3.b(this.O, c3602dK2.O) && AbstractC2894ag3.b(this.R, c3602dK2.R) && this.S == c3602dK2.S && AbstractC2894ag3.b(this.T, c3602dK2.T) && this.U == c3602dK2.U && this.V == c3602dK2.V && AbstractC7291r63.a(this.W, c3602dK2.W) && AbstractC7827t63.c(this.X, c3602dK2.X) && this.Y == c3602dK2.Y && this.Z == c3602dK2.Z && this.a0 == c3602dK2.a0 && this.b0 == c3602dK2.b0 && this.Q == c3602dK2.Q && AbstractC2894ag3.b(this.P, c3602dK2.P);
        }
        return false;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.P, this.O.hashCode() * 31, 31);
        AbstractC8032tt abstractC8032tt = this.R;
        int iG = AbstractC1258Mc0.g(this.S, (iE + (abstractC8032tt != null ? abstractC8032tt.hashCode() : 0)) * 31, 31);
        AbstractC8032tt abstractC8032tt2 = this.T;
        return Integer.hashCode(this.Q) + AbstractC1258Mc0.g(this.b0, AbstractC1258Mc0.g(this.a0, AbstractC1258Mc0.g(this.Z, AbstractC1258Mc0.g(this.Y, AbstractC0707Gu0.q(this.X, AbstractC0707Gu0.q(this.W, AbstractC1258Mc0.g(this.V, AbstractC1258Mc0.g(this.U, (iG + (abstractC8032tt2 != null ? abstractC8032tt2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
