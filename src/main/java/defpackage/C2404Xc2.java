package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: Xc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2404Xc2 {
    public final C2508Yc2 a;
    public final int[] b;
    public final int c;
    public final Object[] d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public final C0251Ck0 j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    public C2404Xc2(C2508Yc2 c2508Yc2) {
        this.a = c2508Yc2;
        this.b = c2508Yc2.O;
        int i = c2508Yc2.P;
        this.c = i;
        this.d = c2508Yc2.Q;
        this.e = c2508Yc2.R;
        this.h = i;
        this.i = -1;
        this.j = new C0251Ck0(2, false);
    }

    public final C5695l9 a(int i) {
        ArrayList arrayList = this.a.V;
        int iE = AbstractC9264yU0.E(i, this.c, arrayList);
        if (iE >= 0) {
            return (C5695l9) arrayList.get(iE);
        }
        C5695l9 c5695l9 = new C5695l9(i);
        arrayList.add(-(iE + 1), c5695l9);
        return c5695l9;
    }

    public final Object b(int i, int[] iArr) {
        int iC;
        if (!AbstractC9264yU0.t(i, iArr)) {
            return C6300nQ.a;
        }
        int i2 = i * 5;
        if (i2 >= iArr.length) {
            iC = iArr.length;
        } else {
            iC = AbstractC9264yU0.C(iArr[i2 + 1] >> 29) + iArr[i2 + 4];
        }
        return this.d[iC];
    }

    public final void c() {
        int i;
        this.f = true;
        C2508Yc2 c2508Yc2 = this.a;
        c2508Yc2.getClass();
        if (this.a != c2508Yc2 || (i = c2508Yc2.S) <= 0) {
            AbstractC5255jW2.c("Unexpected reader close()");
            throw null;
        }
        c2508Yc2.S = i - 1;
    }

    public final void d() {
        if (this.k == 0) {
            if (!(this.g == this.h)) {
                AbstractC5255jW2.c("endGroup() not called at the end of a group");
                throw null;
            }
            int i = this.i;
            int[] iArr = this.b;
            int iY = AbstractC9264yU0.y(i, iArr);
            this.i = iY;
            int i2 = this.c;
            this.h = iY < 0 ? i2 : AbstractC9264yU0.s(iY, iArr) + iY;
            int iA = this.j.a();
            if (iA < 0) {
                this.l = 0;
                this.m = 0;
            } else {
                this.l = iA;
                this.m = iY >= i2 - 1 ? this.e : AbstractC9264yU0.r(iY + 1, iArr);
            }
        }
    }

    public final Object e() {
        int i = this.g;
        if (i < this.h) {
            return b(i, this.b);
        }
        return 0;
    }

    public final int f() {
        int i = this.g;
        if (i >= this.h) {
            return 0;
        }
        return this.b[i * 5];
    }

    public final Object g(int i, int i2) {
        int[] iArr = this.b;
        int iZ = AbstractC9264yU0.z(i, iArr);
        int i3 = i + 1;
        int i4 = iZ + i2;
        return i4 < (i3 < this.c ? iArr[(i3 * 5) + 4] : this.e) ? this.d[i4] : C6300nQ.a;
    }

    public final Object h() {
        int i;
        if (this.k > 0 || (i = this.l) >= this.m) {
            this.n = false;
            return C6300nQ.a;
        }
        this.n = true;
        this.l = i + 1;
        return this.d[i];
    }

    public final Object i(int i) {
        int[] iArr = this.b;
        if (!AbstractC9264yU0.v(i, iArr)) {
            return null;
        }
        if (!AbstractC9264yU0.v(i, iArr)) {
            return C6300nQ.a;
        }
        return this.d[iArr[(i * 5) + 4]];
    }

    public final Object j(int i, int[] iArr) {
        if (!AbstractC9264yU0.u(i, iArr)) {
            return null;
        }
        int i2 = i * 5;
        return this.d[AbstractC9264yU0.C(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
    }

    public final void k(int i) {
        if (!(this.k == 0)) {
            AbstractC5255jW2.c("Cannot reposition while in an empty region");
            throw null;
        }
        this.g = i;
        int[] iArr = this.b;
        int i2 = this.c;
        int iY = i < i2 ? AbstractC9264yU0.y(i, iArr) : -1;
        this.i = iY;
        if (iY < 0) {
            this.h = i2;
        } else {
            this.h = AbstractC9264yU0.s(iY, iArr) + iY;
        }
        this.l = 0;
        this.m = 0;
    }

    public final int l() {
        if (!(this.k == 0)) {
            AbstractC5255jW2.c("Cannot skip while in an empty region");
            throw null;
        }
        int i = this.g;
        int[] iArr = this.b;
        int iX = AbstractC9264yU0.v(i, iArr) ? 1 : AbstractC9264yU0.x(this.g, iArr);
        int i2 = this.g;
        this.g = AbstractC9264yU0.s(i2, iArr) + i2;
        return iX;
    }

    public final void m() {
        if (!(this.k == 0)) {
            AbstractC5255jW2.c("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.g = this.h;
        this.l = 0;
        this.m = 0;
    }

    public final void n() {
        if (this.k <= 0) {
            int i = this.i;
            int i2 = this.g;
            int[] iArr = this.b;
            if (!(AbstractC9264yU0.y(i2, iArr) == i)) {
                Se3.d("Invalid slot table detected");
                throw null;
            }
            int i3 = this.l;
            int i4 = this.m;
            C0251Ck0 c0251Ck0 = this.j;
            if (i3 == 0 && i4 == 0) {
                c0251Ck0.b(-1);
            } else {
                c0251Ck0.b(i3);
            }
            this.i = i2;
            this.h = AbstractC9264yU0.s(i2, iArr) + i2;
            int i5 = i2 + 1;
            this.g = i5;
            this.l = AbstractC9264yU0.z(i2, iArr);
            this.m = i2 >= this.c - 1 ? this.e : AbstractC9264yU0.r(i5, iArr);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.i);
        sb.append(", end=");
        return AbstractC3708dj.k(sb, this.h, ')');
    }
}
