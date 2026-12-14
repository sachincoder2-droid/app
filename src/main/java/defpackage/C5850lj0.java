package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: lj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5850lj0 {
    public final String a;
    public final OJ1 b;
    public final ArrayList c;
    public int d;

    public /* synthetic */ C5850lj0() {
        this("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
    }

    public final List a() {
        return AbstractC1258Mc0.b(f()) ? Q50.O : this.b.g();
    }

    public final VI1 b(int i) {
        if (AbstractC1258Mc0.b(f())) {
            return null;
        }
        OJ1 oj1 = this.b;
        ArrayList arrayListG = oj1.g();
        if (!arrayListG.contains(Integer.valueOf(i))) {
            return null;
        }
        String strA = C7191qj1.A(oj1, i, arrayListG);
        int i2 = oj1.b;
        oj1.h(i);
        String strE = AbstractC4346g63.e(i);
        int i3 = oj1.i;
        VI1 vi1 = new VI1(i, i3 == 0 ? 0 : oj1.k[i3 - 1], i2, strA, strE);
        this.c.add(vi1);
        return vi1;
    }

    public final VI1 c(String str) {
        int i = this.b.i(str);
        if (i == 0) {
            return null;
        }
        return b(i);
    }

    public final void d(int i) {
        if (AbstractC1258Mc0.b(f())) {
            return;
        }
        this.d = i;
    }

    public final String e() {
        int iF = f();
        if (!AbstractC1258Mc0.b(iF)) {
            return "*";
        }
        if (AbstractC1258Mc0.a(iF)) {
            return "1/2-1/2";
        }
        return g() == 0 ? "1-0" : "0-1";
    }

    public final int f() {
        if (this.d >= 0) {
            return 7;
        }
        OJ1 oj1 = this.b;
        if (oj1.g().isEmpty()) {
            return oj1.e() ? 2 : 3;
        }
        if (oj1.f()) {
            return 6;
        }
        int i = oj1.e;
        if (i >= 100) {
            return 4;
        }
        int i2 = oj1.q - 1;
        int i3 = 0;
        int iMax = Math.max(0, i2 - i);
        while (i2 >= iMax) {
            if (oj1.p[i2] == oj1.g) {
                i3++;
            }
            i2--;
        }
        return i3 >= 3 ? 5 : 1;
    }

    public final int g() {
        int i;
        int iC = AbstractC0094Ax.C(f());
        if (iC == 1) {
            i = this.b.b;
        } else {
            if (iC != 6) {
                return -1;
            }
            i = this.d;
        }
        return i ^ 1;
    }

    public C5850lj0(String str) {
        this.a = str;
        OJ1 oj1A = AbstractC7163qd3.a(str);
        if (oj1A == null) {
            throw new IllegalStateException("bad start FEN".toString());
        }
        this.b = oj1A;
        this.c = new ArrayList();
        this.d = -1;
    }
}
