package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Rg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1794Rg0 implements Comparable {
    public static final C1794Rg0 P;
    public static final C1794Rg0 Q;
    public static final C1794Rg0 R;
    public static final C1794Rg0 S;
    public static final C1794Rg0 T;
    public static final C1794Rg0 U;
    public static final C1794Rg0 V;
    public static final C1794Rg0 W;
    public static final C1794Rg0 X;
    public static final List Y;
    public final int O;

    static {
        C1794Rg0 c1794Rg0 = new C1794Rg0(100);
        C1794Rg0 c1794Rg1 = new C1794Rg0(200);
        C1794Rg0 c1794Rg2 = new C1794Rg0(300);
        C1794Rg0 c1794Rg3 = new C1794Rg0(400);
        P = c1794Rg3;
        C1794Rg0 c1794Rg4 = new C1794Rg0(500);
        Q = c1794Rg4;
        C1794Rg0 c1794Rg5 = new C1794Rg0(600);
        R = c1794Rg5;
        C1794Rg0 c1794Rg6 = new C1794Rg0(700);
        C1794Rg0 c1794Rg7 = new C1794Rg0(800);
        C1794Rg0 c1794Rg8 = new C1794Rg0(900);
        S = c1794Rg3;
        T = c1794Rg4;
        U = c1794Rg5;
        V = c1794Rg6;
        W = c1794Rg7;
        X = c1794Rg8;
        Y = AbstractC6820pM.i(c1794Rg0, c1794Rg1, c1794Rg2, c1794Rg3, c1794Rg4, c1794Rg5, c1794Rg6, c1794Rg7, c1794Rg8);
    }

    public C1794Rg0(int i) {
        this.O = i;
        if (1 > i || i >= 1001) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Font weight can be in range [1, 1000]. Current value: ", i).toString());
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1794Rg0 c1794Rg0) {
        return AbstractC2894ag3.c(this.O, c1794Rg0.O);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1794Rg0) {
            return this.O == ((C1794Rg0) obj).O;
        }
        return false;
    }

    public final int hashCode() {
        return this.O;
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("FontWeight(weight="), this.O, ')');
    }
}
