package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: ad2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2878ad2 {
    public final C2508Yc2 a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public C1495Oj1 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final C0251Ck0 p;
    public final C0251Ck0 q;
    public final C0251Ck0 r;
    public C1495Oj1 s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public C8999xV x;

    public C2878ad2(C2508Yc2 c2508Yc2) {
        this.a = c2508Yc2;
        int[] iArr = c2508Yc2.O;
        this.b = iArr;
        Object[] objArr = c2508Yc2.Q;
        this.c = objArr;
        this.d = c2508Yc2.V;
        this.e = c2508Yc2.W;
        this.f = c2508Yc2.X;
        int i = c2508Yc2.P;
        this.g = i;
        this.h = (iArr.length / 5) - i;
        int i2 = c2508Yc2.R;
        this.k = i2;
        this.l = objArr.length - i2;
        this.m = i;
        this.p = new C0251Ck0(2, false);
        this.q = new C0251Ck0(2, false);
        this.r = new C0251Ck0(2, false);
        this.u = i;
        this.v = -1;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void u(C2878ad2 c2878ad2) {
        int i = c2878ad2.v;
        int iP = c2878ad2.p(i);
        int[] iArr = c2878ad2.b;
        int i2 = (iP * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        iArr[i2] = i3 | 134217728;
        if (AbstractC9264yU0.q(iP, iArr)) {
            return;
        }
        c2878ad2.P(c2878ad2.z(i, c2878ad2.b));
    }

    public final Object A(Object obj) {
        if (this.n > 0) {
            t(1, this.v);
        }
        Object[] objArr = this.c;
        int i = this.i;
        this.i = i + 1;
        Object obj2 = objArr[g(i)];
        int i2 = this.i;
        if (i2 <= this.j) {
            this.c[g(i2 - 1)] = obj;
            return obj2;
        }
        AbstractC5255jW2.c("Writing to an invalid slot");
        throw null;
    }

    public final void B() {
        boolean z;
        C8999xV c8999xV = this.x;
        if (c8999xV != null) {
            while (!c8999xV.a.isEmpty()) {
                int iB = c8999xV.b();
                int iP = p(iB);
                int iQ = iB + 1;
                int iQ2 = q(iB) + iB;
                while (true) {
                    if (iQ >= iQ2) {
                        z = false;
                        break;
                    } else {
                        if ((this.b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (AbstractC9264yU0.q(iP, this.b) != z) {
                    int[] iArr = this.b;
                    int i = (iP * 5) + 1;
                    if (z) {
                        iArr[i] = iArr[i] | 67108864;
                    } else {
                        iArr[i] = iArr[i] & (-67108865);
                    }
                    int iZ = z(iB, iArr);
                    if (iZ >= 0) {
                        c8999xV.a(iZ);
                    }
                }
            }
        }
    }

    public final boolean C() {
        if (this.n != 0) {
            AbstractC5255jW2.c("Cannot remove group while inserting");
            throw null;
        }
        int i = this.t;
        int i2 = this.i;
        int iF = f(p(i), this.b);
        int iF2 = F();
        J(this.v);
        C8999xV c8999xV = this.x;
        if (c8999xV != null) {
            while (true) {
                List list = c8999xV.a;
                if (!(!list.isEmpty()) || ((Number) AbstractC6552oM.I(list)).intValue() < i) {
                    break;
                }
                c8999xV.b();
            }
        }
        boolean zD = D(i, this.t - i);
        E(iF, this.i - iF, i - 1);
        this.t = i;
        this.i = i2;
        this.o -= iF2;
        return zD;
    }

    public final boolean D(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            w(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i3 = i + i2;
                int iW = AbstractC9264yU0.w(i3, m() - this.h, this.d);
                if (iW >= this.d.size()) {
                    iW--;
                }
                int i4 = iW + 1;
                int i5 = 0;
                while (iW >= 0) {
                    C5695l9 c5695l9 = (C5695l9) this.d.get(iW);
                    int iC = c(c5695l9);
                    if (iC < i) {
                        break;
                    }
                    if (iC < i3) {
                        c5695l9.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iW + 1;
                        }
                        i4 = iW;
                    }
                    iW--;
                }
                z = i4 < i5;
                if (z) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.g = i;
            this.h += i2;
            int i6 = this.m;
            if (i6 > i) {
                this.m = Math.max(i, i6 - i2);
            }
            int i7 = this.u;
            if (i7 >= this.g) {
                this.u = i7 - i2;
            }
            int i8 = this.v;
            if (i8 >= 0) {
                if (AbstractC9264yU0.q(p(i8), this.b)) {
                    P(i8);
                }
            }
        }
        return z;
    }

    public final void E(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.l;
            int i5 = i + i2;
            x(i5, i3);
            this.k = i;
            this.l = i4 + i2;
            Arrays.fill(this.c, i, i5, (Object) null);
            int i6 = this.j;
            if (i6 >= i) {
                this.j = i6 - i2;
            }
        }
    }

    public final int F() {
        int iP = p(this.t);
        int iS = AbstractC9264yU0.s(iP, this.b) + this.t;
        this.t = iS;
        this.i = f(p(iS), this.b);
        if (AbstractC9264yU0.v(iP, this.b)) {
            return 1;
        }
        return AbstractC9264yU0.x(iP, this.b);
    }

    public final void G() {
        int i = this.u;
        this.t = i;
        this.i = f(p(i), this.b);
    }

    public final int H(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.l;
        }
        int iZ = AbstractC9264yU0.z(i, iArr);
        return iZ < 0 ? (this.c.length - this.l) + iZ + 1 : iZ;
    }

    public final int I(int i, int i2) {
        int iH = H(p(i), this.b);
        int i3 = iH + i2;
        if (i3 >= iH && i3 < f(p(i + 1), this.b)) {
            return i3;
        }
        AbstractC5255jW2.c("Write to an invalid slot index " + i2 + " for group " + i);
        throw null;
    }

    public final AbstractC3725dn0 J(int i) {
        C5695l9 c5695l9M;
        HashMap map = this.e;
        if (map == null || (c5695l9M = M(i)) == null) {
            return null;
        }
        return (AbstractC3725dn0) map.get(c5695l9M);
    }

    public final void K() {
        if (this.n != 0) {
            AbstractC5255jW2.c("Key must be supplied when inserting");
            throw null;
        }
        C6536oI c6536oI = C6300nQ.a;
        L(c6536oI, c6536oI, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(Object obj, Object obj2, boolean z, int i) {
        int iS;
        int i2 = this.v;
        byte b = this.n > 0;
        this.r.b(this.o);
        C6536oI c6536oI = C6300nQ.a;
        if (b == true) {
            int i3 = this.t;
            int iF = f(p(i3), this.b);
            s(1);
            this.i = iF;
            this.j = iF;
            int iP = p(i3);
            int i4 = obj != c6536oI ? 1 : 0;
            int i5 = (z || obj2 == c6536oI) ? 0 : 1;
            int iH = h(iF, this.k, this.l, this.c.length);
            if (iH >= 0 && this.m < i3) {
                iH = -(((this.c.length - this.l) - iH) + 1);
            }
            int[] iArr = this.b;
            int i6 = this.v;
            int i7 = z ? 1073741824 : 0;
            int i8 = i4 != 0 ? 536870912 : 0;
            int i9 = i5 != 0 ? 268435456 : 0;
            int i10 = iP * 5;
            iArr[i10] = i;
            iArr[i10 + 1] = i7 | i8 | i9;
            iArr[i10 + 2] = i6;
            iArr[i10 + 3] = 0;
            iArr[i10 + 4] = iH;
            int i11 = (z ? 1 : 0) + i4 + i5;
            if (i11 > 0) {
                t(i11, i3);
                Object[] objArr = this.c;
                int i12 = this.i;
                if (z) {
                    objArr[i12] = obj2;
                    i12++;
                }
                if (i4 != 0) {
                    objArr[i12] = obj;
                    i12++;
                }
                if (i5 != 0) {
                    objArr[i12] = obj2;
                    i12++;
                }
                this.i = i12;
            }
            this.o = 0;
            iS = i3 + 1;
            this.v = i3;
            this.t = iS;
            if (i2 >= 0) {
                J(i2);
            }
        } else {
            this.p.b(i2);
            this.q.b((m() - this.h) - this.u);
            int i13 = this.t;
            int iP2 = p(i13);
            if (!AbstractC2894ag3.b(obj2, c6536oI)) {
                if (z) {
                    Q(this.t, obj2);
                } else {
                    O(obj2);
                }
            }
            this.i = H(iP2, this.b);
            this.j = f(p(this.t + 1), this.b);
            this.o = AbstractC9264yU0.x(iP2, this.b);
            this.v = i13;
            this.t = i13 + 1;
            iS = i13 + AbstractC9264yU0.s(iP2, this.b);
        }
        this.u = iS;
    }

    public final C5695l9 M(int i) {
        ArrayList arrayList;
        int iE;
        if (i < 0 || i >= n() || (iE = AbstractC9264yU0.E(i, n(), (arrayList = this.d))) < 0) {
            return null;
        }
        return (C5695l9) arrayList.get(iE);
    }

    public final void N(Object obj) {
        if (this.n <= 0 || this.i == this.k) {
            A(obj);
            return;
        }
        C1495Oj1 c1495Oj1 = this.s;
        if (c1495Oj1 == null) {
            c1495Oj1 = new C1495Oj1();
        }
        this.s = c1495Oj1;
        int i = this.v;
        Object objF = c1495Oj1.f(i);
        if (objF == null) {
            objF = new C2535Yj1();
            c1495Oj1.i(i, objF);
        }
        ((C2535Yj1) objF).a(obj);
    }

    public final void O(Object obj) {
        int iP = p(this.t);
        if (!AbstractC9264yU0.t(iP, this.b)) {
            AbstractC5255jW2.c("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[g(AbstractC9264yU0.C(iArr[(iP * 5) + 1] >> 29) + f(iP, iArr))] = obj;
    }

    public final void P(int i) {
        if (i >= 0) {
            C8999xV c8999xV = this.x;
            if (c8999xV == null) {
                c8999xV = new C8999xV();
                this.x = c8999xV;
            }
            c8999xV.a(i);
        }
    }

    public final void Q(int i, Object obj) {
        int iP = p(i);
        int[] iArr = this.b;
        if (iP < iArr.length && AbstractC9264yU0.v(iP, iArr)) {
            this.c[g(f(iP, this.b))] = obj;
            return;
        }
        AbstractC5255jW2.c("Updating the node of a group at " + i + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i) {
        boolean z = false;
        if (!(i >= 0)) {
            AbstractC5255jW2.c("Cannot seek backwards");
            throw null;
        }
        if (!(this.n <= 0)) {
            Se3.e("Cannot call seek() while inserting");
            throw null;
        }
        if (i == 0) {
            return;
        }
        int i2 = this.t + i;
        if (i2 >= this.v && i2 <= this.u) {
            z = true;
        }
        if (z) {
            this.t = i2;
            int iF = f(p(i2), this.b);
            this.i = iF;
            this.j = iF;
            return;
        }
        AbstractC5255jW2.c("Cannot seek outside the current group (" + this.v + '-' + this.u + ')');
        throw null;
    }

    public final C5695l9 b(int i) {
        ArrayList arrayList = this.d;
        int iE = AbstractC9264yU0.E(i, n(), arrayList);
        if (iE >= 0) {
            return (C5695l9) arrayList.get(iE);
        }
        if (i > this.g) {
            i = -(n() - i);
        }
        C5695l9 c5695l9 = new C5695l9(i);
        arrayList.add(-(iE + 1), c5695l9);
        return c5695l9;
    }

    public final int c(C5695l9 c5695l9) {
        int i = c5695l9.a;
        return i < 0 ? i + n() : i;
    }

    public final void d() {
        int i = this.n;
        this.n = i + 1;
        if (i == 0) {
            this.q.b((m() - this.h) - this.u);
        }
    }

    public final void e(boolean z) {
        this.w = true;
        if (z && this.p.b == 0) {
            w(n());
            x(this.c.length - this.l, this.g);
            int i = this.k;
            Arrays.fill(this.c, i, this.l + i, (Object) null);
            B();
        }
        int[] iArr = this.b;
        int i2 = this.g;
        Object[] objArr = this.c;
        int i3 = this.k;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        C1495Oj1 c1495Oj1 = this.f;
        C2508Yc2 c2508Yc2 = this.a;
        c2508Yc2.getClass();
        if (!c2508Yc2.T) {
            Se3.d("Unexpected writer close()");
            throw null;
        }
        c2508Yc2.T = false;
        c2508Yc2.O = iArr;
        c2508Yc2.P = i2;
        c2508Yc2.Q = objArr;
        c2508Yc2.R = i3;
        c2508Yc2.V = arrayList;
        c2508Yc2.W = map;
        c2508Yc2.X = c1495Oj1;
    }

    public final int f(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.l;
        }
        int iR = AbstractC9264yU0.r(i, iArr);
        return iR < 0 ? (this.c.length - this.l) + iR + 1 : iR;
    }

    public final int g(int i) {
        return i < this.k ? i : i + this.l;
    }

    public final void i() {
        C2535Yj1 c2535Yj1;
        boolean z = this.n > 0;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.v;
        int iP = p(i3);
        int i4 = this.o;
        int i5 = i - i3;
        boolean zV = AbstractC9264yU0.v(iP, this.b);
        C0251Ck0 c0251Ck0 = this.r;
        if (z) {
            C1495Oj1 c1495Oj1 = this.s;
            if (c1495Oj1 != null && (c2535Yj1 = (C2535Yj1) c1495Oj1.f(i3)) != null) {
                Object[] objArr = c2535Yj1.a;
                int i6 = c2535Yj1.b;
                for (int i7 = 0; i7 < i6; i7++) {
                    A(objArr[i7]);
                }
            }
            AbstractC9264yU0.A(iP, i5, this.b);
            AbstractC9264yU0.B(iP, i4, this.b);
            int iA = c0251Ck0.a();
            if (zV) {
                i4 = 1;
            }
            this.o = iA + i4;
            int iZ = z(i3, this.b);
            this.v = iZ;
            int iN = iZ < 0 ? n() : p(iZ + 1);
            int iF = iN >= 0 ? f(iN, this.b) : 0;
            this.i = iF;
            this.j = iF;
            return;
        }
        if (i != i2) {
            AbstractC5255jW2.c("Expected to be at the end of a group");
            throw null;
        }
        int iS = AbstractC9264yU0.s(iP, this.b);
        int iX = AbstractC9264yU0.x(iP, this.b);
        AbstractC9264yU0.A(iP, i5, this.b);
        AbstractC9264yU0.B(iP, i4, this.b);
        int iA2 = this.p.a();
        this.u = (m() - this.h) - this.q.a();
        this.v = iA2;
        int iZ2 = z(i3, this.b);
        int iA3 = c0251Ck0.a();
        this.o = iA3;
        if (iZ2 == iA2) {
            this.o = iA3 + (zV ? 0 : i4 - iX);
            return;
        }
        int i8 = i5 - iS;
        int i9 = zV ? 0 : i4 - iX;
        if (i8 != 0 || i9 != 0) {
            while (iZ2 != 0 && iZ2 != iA2 && (i9 != 0 || i8 != 0)) {
                int iP2 = p(iZ2);
                if (i8 != 0) {
                    AbstractC9264yU0.A(iP2, AbstractC9264yU0.s(iP2, this.b) + i8, this.b);
                }
                if (i9 != 0) {
                    int[] iArr = this.b;
                    AbstractC9264yU0.B(iP2, AbstractC9264yU0.x(iP2, iArr) + i9, iArr);
                }
                if (AbstractC9264yU0.v(iP2, this.b)) {
                    i9 = 0;
                }
                iZ2 = z(iZ2, this.b);
            }
        }
        this.o += i9;
    }

    public final void j() {
        int i = this.n;
        if (!(i > 0)) {
            Se3.e("Unbalanced begin/end insert");
            throw null;
        }
        int i2 = i - 1;
        this.n = i2;
        if (i2 == 0) {
            if (this.r.b == this.p.b) {
                this.u = (m() - this.h) - this.q.a();
            } else {
                AbstractC5255jW2.c("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i) {
        boolean z = false;
        if (!(this.n <= 0)) {
            AbstractC5255jW2.c("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i2 = this.v;
        if (i2 != i) {
            if (i >= i2 && i < this.u) {
                z = true;
            }
            if (!z) {
                AbstractC5255jW2.c("Started group at " + i + " must be a subgroup of the group at " + i2);
                throw null;
            }
            int i3 = this.t;
            int i4 = this.i;
            int i5 = this.j;
            this.t = i;
            K();
            this.t = i3;
            this.i = i4;
            this.j = i5;
        }
    }

    public final void l(int i, int i2, int i3) {
        if (i >= this.g) {
            i = -((n() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(p(i3) * 5) + 2] = i;
            int iS = AbstractC9264yU0.s(p(i3), this.b) + i3;
            l(i3, iS, i3 + 1);
            i3 = iS;
        }
    }

    public final int m() {
        return this.b.length / 5;
    }

    public final int n() {
        return m() - this.h;
    }

    public final int o() {
        return this.c.length - this.l;
    }

    public final int p(int i) {
        return i < this.g ? i : i + this.h;
    }

    public final int q(int i) {
        return AbstractC9264yU0.s(p(i), this.b);
    }

    public final boolean r(int i, int i2) {
        int iM;
        int iQ;
        if (i2 == this.v) {
            iM = this.u;
        } else {
            C0251Ck0 c0251Ck0 = this.p;
            int i3 = c0251Ck0.b;
            if (i2 > (i3 > 0 ? c0251Ck0.a[i3 - 1] : 0)) {
                iQ = q(i2);
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i4 = -1;
                        break;
                    }
                    if (c0251Ck0.a[i4] == i2) {
                        break;
                    }
                    i4++;
                }
                if (i4 < 0) {
                    iQ = q(i2);
                } else {
                    iM = (m() - this.h) - this.q.a[i4];
                }
            }
            iM = iQ + i2;
        }
        return i > i2 && i < iM;
    }

    public final void s(int i) {
        if (i > 0) {
            int i2 = this.t;
            w(i2);
            int i3 = this.g;
            int i4 = this.h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                AbstractC0450Ei.l(0, 0, i3 * 5, iArr, iArr2);
                AbstractC0450Ei.l((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.u;
            if (i7 >= i3) {
                this.u = i7 + i;
            }
            int i8 = i3 + i;
            this.g = i8;
            this.h = i4 - i;
            int iH = h(i5 > 0 ? f(p(i2 + i), this.b) : 0, this.m >= i3 ? this.k : 0, this.l, this.c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.b[(i9 * 5) + 4] = iH;
            }
            int i10 = this.m;
            if (i10 >= i3) {
                this.m = i10 + i;
            }
        }
    }

    public final void t(int i, int i2) {
        if (i > 0) {
            x(this.i, i2);
            int i3 = this.k;
            int i4 = this.l;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                AbstractC0450Ei.n(objArr, objArr2, 0, 0, i3);
                AbstractC0450Ei.n(objArr, objArr2, i3 + i7, i4 + i3, length);
                this.c = objArr2;
                i4 = i7;
            }
            int i8 = this.j;
            if (i8 >= i3) {
                this.j = i8 + i;
            }
            this.k = i3 + i;
            this.l = i4 - i;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.t + " end=" + this.u + " size = " + n() + " gap=" + this.g + '-' + (this.g + this.h) + ')';
    }

    public final void v(C2508Yc2 c2508Yc2, int i) {
        byte b = 0;
        byte b2 = 0;
        boolean z = false;
        AbstractC5255jW2.l(this.n > 0);
        if (i == 0 && this.t == 0 && this.a.P == 0) {
            int iS = AbstractC9264yU0.s(i, c2508Yc2.O);
            int i2 = c2508Yc2.P;
            if (iS == i2) {
                int[] iArr = this.b;
                Object[] objArr = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                C1495Oj1 c1495Oj1 = this.f;
                int[] iArr2 = c2508Yc2.O;
                Object[] objArr2 = c2508Yc2.Q;
                int i3 = c2508Yc2.R;
                HashMap map2 = c2508Yc2.W;
                C1495Oj1 c1495Oj2 = c2508Yc2.X;
                this.b = iArr2;
                this.c = objArr2;
                this.d = c2508Yc2.V;
                this.g = i2;
                this.h = (iArr2.length / 5) - i2;
                this.k = i3;
                this.l = objArr2.length - i3;
                this.m = i2;
                this.e = map2;
                this.f = c1495Oj2;
                c2508Yc2.O = iArr;
                c2508Yc2.P = b2 == true ? 1 : 0;
                c2508Yc2.Q = objArr;
                c2508Yc2.R = b == true ? 1 : 0;
                c2508Yc2.V = arrayList;
                c2508Yc2.W = map;
                c2508Yc2.X = c1495Oj1;
                return;
            }
        }
        C2878ad2 c2878ad2H = c2508Yc2.h();
        try {
            AbstractC9532zU0.b(c2878ad2H, i, this, true, true, false);
        } finally {
            c2878ad2H.e(z);
        }
    }

    public final void w(int i) {
        C5695l9 c5695l9;
        int i2;
        C5695l9 c5695l10;
        int i3;
        int i4;
        int i5 = this.h;
        int i6 = this.g;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int iM = m() - this.h;
                if (i6 < i) {
                    for (int iW = AbstractC9264yU0.w(i6, iM, this.d); iW < this.d.size() && (i3 = (c5695l10 = (C5695l9) this.d.get(iW)).a) < 0 && (i4 = i3 + iM) < i; iW++) {
                        c5695l10.a = i4;
                    }
                } else {
                    for (int iW2 = AbstractC9264yU0.w(i, iM, this.d); iW2 < this.d.size() && (i2 = (c5695l9 = (C5695l9) this.d.get(iW2)).a) >= 0; iW2++) {
                        c5695l9.a = -(iM - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    AbstractC0450Ei.l(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    AbstractC0450Ei.l(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iM2 = m();
            AbstractC5255jW2.l(i6 < iM2);
            while (i6 < iM2) {
                int iY = AbstractC9264yU0.y(i6, this.b);
                int iN = iY > -2 ? iY : (n() + iY) - (-2);
                if (iN >= i) {
                    iN = -((n() - iN) - (-2));
                }
                if (iN != iY) {
                    this.b[(i6 * 5) + 2] = iN;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.g = i;
    }

    public final void x(int i, int i2) {
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.m;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                AbstractC0450Ei.n(objArr, objArr, i + i3, i, i4);
            } else {
                AbstractC0450Ei.n(objArr, objArr, i4, i4 + i3, i + i3);
            }
        }
        int iMin = Math.min(i2 + 1, n());
        if (i5 != iMin) {
            int length = this.c.length - i3;
            if (iMin < i5) {
                int iP = p(iMin);
                int iP2 = p(i5);
                int i6 = this.g;
                while (iP < iP2) {
                    int iR = AbstractC9264yU0.r(iP, this.b);
                    if (iR < 0) {
                        AbstractC5255jW2.c("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    this.b[(iP * 5) + 4] = -((length - iR) + 1);
                    iP++;
                    if (iP == i6) {
                        iP += this.h;
                    }
                }
            } else {
                int iP3 = p(i5);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int iR2 = AbstractC9264yU0.r(iP3, this.b);
                    if (iR2 >= 0) {
                        AbstractC5255jW2.c("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    this.b[(iP3 * 5) + 4] = iR2 + length + 1;
                    iP3++;
                    if (iP3 == this.g) {
                        iP3 += this.h;
                    }
                }
            }
            this.m = iMin;
        }
        this.k = i;
    }

    public final Object y(int i) {
        int iP = p(i);
        if (AbstractC9264yU0.v(iP, this.b)) {
            return this.c[g(f(iP, this.b))];
        }
        return null;
    }

    public final int z(int i, int[] iArr) {
        int iY = AbstractC9264yU0.y(p(i), iArr);
        return iY > -2 ? iY : n() + iY + 2;
    }
}
