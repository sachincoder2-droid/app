package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YJ2 extends AbstractC3067bK2 implements Iterable, TE0 {
    public final String O;
    public final float P;
    public final float Q;
    public final float R;
    public final float S;
    public final float T;
    public final float U;
    public final float V;
    public final List W;
    public final List X;

    public YJ2(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2) {
        this.O = str;
        this.P = f;
        this.Q = f2;
        this.R = f3;
        this.S = f4;
        this.T = f5;
        this.U = f6;
        this.V = f7;
        this.W = list;
        this.X = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof YJ2)) {
            YJ2 yj2 = (YJ2) obj;
            return AbstractC2894ag3.b(this.O, yj2.O) && this.P == yj2.P && this.Q == yj2.Q && this.R == yj2.R && this.S == yj2.S && this.T == yj2.T && this.U == yj2.U && this.V == yj2.V && AbstractC2894ag3.b(this.W, yj2.W) && AbstractC2894ag3.b(this.X, yj2.X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode() + AbstractC9355yo2.e(this.W, AbstractC1258Mc0.g(this.V, AbstractC1258Mc0.g(this.U, AbstractC1258Mc0.g(this.T, AbstractC1258Mc0.g(this.S, AbstractC1258Mc0.g(this.R, AbstractC1258Mc0.g(this.Q, AbstractC1258Mc0.g(this.P, this.O.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new GB1(this);
    }
}
