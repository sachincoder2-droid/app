package defpackage;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: sQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7639sQ {
    public int A;
    public boolean B;
    public final C7371rQ C;
    public final C3571dD D;
    public boolean E;
    public C2404Xc2 F;
    public C2508Yc2 G;
    public C2878ad2 H;
    public boolean I;
    public AB1 J;
    public C7855tD K;
    public final C6568oQ L;
    public C5695l9 M;
    public C4755he0 N;
    public boolean O;
    public int P;
    public final InterfaceC5041ii a;
    public final AbstractC8175uQ b;
    public final C2508Yc2 c;
    public final Set d;
    public final C7855tD e;
    public final C7855tD f;
    public final C8979xQ g;
    public C4904iB1 i;
    public int j;
    public int k;
    public int l;
    public int[] n;
    public C1287Mj1 o;
    public boolean p;
    public boolean q;
    public LW1 u;
    public boolean v;
    public boolean x;
    public int z;
    public final C3571dD h = new C3571dD(1);
    public final C0251Ck0 m = new C0251Ck0(2, false);
    public final ArrayList r = new ArrayList();
    public final C0251Ck0 s = new C0251Ck0(2, false);
    public AB1 t = C9457zB1.R;
    public final C0251Ck0 w = new C0251Ck0(2, false);
    public int y = -1;

    public C7639sQ(C8406vG2 c8406vG2, AbstractC8175uQ abstractC8175uQ, C2508Yc2 c2508Yc2, C5052ik1 c5052ik1, C7855tD c7855tD, C7855tD c7855tD2, C8979xQ c8979xQ) {
        this.a = c8406vG2;
        this.b = abstractC8175uQ;
        this.c = c2508Yc2;
        this.d = c5052ik1;
        this.e = c7855tD;
        this.f = c7855tD2;
        this.g = c8979xQ;
        this.B = abstractC8175uQ.e() || abstractC8175uQ.c();
        this.C = new C7371rQ(this, 0);
        this.D = new C3571dD(1);
        C2404Xc2 c2404Xc2F = c2508Yc2.f();
        c2404Xc2F.c();
        this.F = c2404Xc2F;
        C2508Yc2 c2508Yc3 = new C2508Yc2();
        if (abstractC8175uQ.e()) {
            c2508Yc3.e();
        }
        if (abstractC8175uQ.c()) {
            c2508Yc3.X = new C1495Oj1();
        }
        this.G = c2508Yc3;
        C2878ad2 c2878ad2H = c2508Yc3.h();
        c2878ad2H.e(true);
        this.H = c2878ad2H;
        this.L = new C6568oQ(this, c7855tD);
        C2404Xc2 c2404Xc2F2 = this.G.f();
        try {
            C5695l9 c5695l9A = c2404Xc2F2.a(0);
            c2404Xc2F2.c();
            this.M = c5695l9A;
            this.N = new C4755he0();
        } catch (Throwable th) {
            c2404Xc2F2.c();
            throw th;
        }
    }

    public static final int S(int i, int i2, C7639sQ c7639sQ, boolean z) {
        C2404Xc2 c2404Xc2 = c7639sQ.F;
        int[] iArr = c2404Xc2.b;
        int i3 = i * 5;
        if ((iArr[i3 + 1] & 134217728) != 0) {
            int i4 = iArr[i3];
            Object objJ = c2404Xc2.j(i, iArr);
            if (i4 != 206 || !AbstractC2894ag3.b(objJ, AbstractC5255jW2.e)) {
                if (AbstractC9264yU0.v(i, iArr)) {
                    return 1;
                }
                return AbstractC9264yU0.x(i, iArr);
            }
            Object objG = c2404Xc2.g(i, 0);
            C6836pQ c6836pQ = objG instanceof C6836pQ ? (C6836pQ) objG : null;
            if (c6836pQ != null) {
                for (C7639sQ c7639sQ2 : c6836pQ.O.e) {
                    c7639sQ2.R();
                    c7639sQ.b.m(c7639sQ2.g);
                }
            }
            return AbstractC9264yU0.x(i, iArr);
        }
        if (!AbstractC9264yU0.q(i, iArr)) {
            if (AbstractC9264yU0.v(i, iArr)) {
                return 1;
            }
            return AbstractC9264yU0.x(i, iArr);
        }
        int i5 = iArr[i3 + 3] + i;
        int iS = 0;
        for (int i6 = i + 1; i6 < i5; i6 += iArr[(i6 * 5) + 3]) {
            boolean zV = AbstractC9264yU0.v(i6, iArr);
            C6568oQ c6568oQ = c7639sQ.L;
            if (zV) {
                c6568oQ.g();
                Object objI = c2404Xc2.i(i6);
                c6568oQ.g();
                c6568oQ.h.a.add(objI);
            }
            iS += S(i6, zV ? 0 : i2 + iS, c7639sQ, zV || z);
            if (zV) {
                c6568oQ.g();
                c6568oQ.e();
            }
        }
        if (AbstractC9264yU0.v(i, iArr)) {
            return 1;
        }
        return iS;
    }

    public static final void b(C7639sQ c7639sQ, AB1 ab1, Object obj) {
        c7639sQ.Z(126665345, null);
        c7639sQ.I();
        c7639sQ.m0(obj);
        int i = c7639sQ.P;
        try {
            c7639sQ.P = 126665345;
            if (c7639sQ.O) {
                C2878ad2.u(c7639sQ.H);
            }
            boolean z = (c7639sQ.O || AbstractC2894ag3.b(c7639sQ.F.e(), ab1)) ? false : true;
            if (z) {
                c7639sQ.O(ab1);
            }
            c7639sQ.W(AbstractC5255jW2.c, 202, 0, ab1);
            c7639sQ.J = null;
            boolean z2 = c7639sQ.v;
            c7639sQ.v = z;
            JN jn = new JN(new K(obj, 11), true, 316014703);
            ZF2.d(2, jn);
            jn.j(c7639sQ, 1);
            c7639sQ.v = z2;
        } finally {
            c7639sQ.r(false);
            c7639sQ.J = null;
            c7639sQ.P = i;
            c7639sQ.r(false);
        }
    }

    public final InterfaceC5041ii A() {
        return this.a;
    }

    public final AB1 B() {
        return n();
    }

    public final BO1 C() {
        if (this.z == 0) {
            C3571dD c3571dD = this.D;
            if (!c3571dD.a.isEmpty()) {
                return (BO1) AbstractC1329Mu.d(c3571dD.a, 1);
            }
        }
        return null;
    }

    public final boolean D() {
        BO1 bo1C;
        return (F() && !this.v && ((bo1C = C()) == null || (bo1C.a & 4) == 0)) ? false : true;
    }

    public final boolean E() {
        return this.O;
    }

    public final boolean F() {
        BO1 bo1C;
        return (this.O || this.x || this.v || (bo1C = C()) == null || (bo1C.a & 8) != 0) ? false : true;
    }

    public final void G(ArrayList arrayList) {
        C7855tD c7855tD = this.f;
        C6568oQ c6568oQ = this.L;
        C7855tD c7855tD2 = c6568oQ.b;
        try {
            c6568oQ.b = c7855tD;
            c7855tD.getClass();
            c7855tD.a.C(C1227Lu1.c);
            if (arrayList.size() > 0) {
                C5911ly1 c5911ly1 = (C5911ly1) arrayList.get(0);
                AbstractC3442cj1 abstractC3442cj1 = (AbstractC3442cj1) c5911ly1.O;
                abstractC3442cj1.getClass();
                abstractC3442cj1.getClass();
                throw null;
            }
            C7855tD c7855tD3 = c6568oQ.b;
            c7855tD3.getClass();
            c7855tD3.a.C(C0084Au1.c);
            c6568oQ.f = 0;
            c6568oQ.b = c7855tD2;
        } catch (Throwable th) {
            c6568oQ.b = c7855tD2;
            throw th;
        }
    }

    public final Object H(Long l, Integer num) {
        C2404Xc2 c2404Xc2 = this.F;
        int i = c2404Xc2.g;
        Object objG = AbstractC5255jW2.g(i < c2404Xc2.h ? c2404Xc2.j(i, c2404Xc2.b) : null, l, num);
        return objG == null ? new C6789pE0(l, num) : objG;
    }

    public final Object I() {
        boolean z = this.O;
        C6536oI c6536oI = C6300nQ.a;
        if (z) {
            p0();
            return c6536oI;
        }
        Object objH = this.F.h();
        return (!this.x || (objH instanceof C6836pQ)) ? objH : c6536oI;
    }

    public final int J(int i) {
        int iY = AbstractC9264yU0.y(i, this.F.b) + 1;
        int i2 = 0;
        while (iY < i) {
            if (!AbstractC9264yU0.u(iY, this.F.b)) {
                i2++;
            }
            iY += AbstractC9264yU0.s(iY, this.F.b);
        }
        return i2;
    }

    public final boolean K(RF0 rf0) {
        C7855tD c7855tD = this.e;
        if (!c7855tD.a.A()) {
            AbstractC5255jW2.c("Expected applyChanges() to have been called");
            throw null;
        }
        if (((C4249fk1) rf0.P).e <= 0 && !(!this.r.isEmpty())) {
            return false;
        }
        p(rf0, null);
        return c7855tD.a.B();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:18:0x0038, B:21:0x0040, B:23:0x0048, B:25:0x004e, B:26:0x0052, B:27:0x0053, B:29:0x0059, B:22:0x0044), top: B:34:0x0005, inners: #1 }] */
    public final Object L(C8979xQ c8979xQ, C8979xQ c8979xQ2, Integer num, List list, InterfaceC0035Ai0 interfaceC0035Ai0) {
        Object objA;
        boolean z = this.E;
        int i = this.j;
        try {
            this.E = true;
            this.j = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C5911ly1 c5911ly1 = (C5911ly1) list.get(i2);
                BO1 bo1 = (BO1) c5911ly1.O;
                Object obj = c5911ly1.P;
                if (obj != null) {
                    h0(bo1, obj);
                } else {
                    h0(bo1, null);
                }
            }
            if (c8979xQ == null) {
                objA = interfaceC0035Ai0.a();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (c8979xQ2 == null || c8979xQ2.equals(c8979xQ) || iIntValue < 0) {
                    objA = interfaceC0035Ai0.a();
                } else {
                    c8979xQ.d0 = c8979xQ2;
                    c8979xQ.e0 = iIntValue;
                    try {
                        objA = interfaceC0035Ai0.a();
                        c8979xQ.d0 = null;
                        c8979xQ.e0 = 0;
                    } catch (Throwable th) {
                        c8979xQ.d0 = null;
                        c8979xQ.e0 = 0;
                        throw th;
                    }
                }
                if (objA == null) {
                    objA = interfaceC0035Ai0.a();
                }
            }
            this.E = z;
            this.j = i;
            return objA;
        } catch (Throwable th2) {
            this.E = z;
            this.j = i;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:73:0x0199  */
    /* JADX WARN: Code duplicated, block: B:74:0x019b  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:78:0x01ae
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void M() {
        /*
            Method dump skipped, instruction units count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7639sQ.M():void");
    }

    public final void N() {
        S(this.F.g, 0, this, false);
        C6568oQ c6568oQ = this.L;
        c6568oQ.g();
        c6568oQ.h(false);
        C7639sQ c7639sQ = c6568oQ.a;
        C2404Xc2 c2404Xc2 = c7639sQ.F;
        if (c2404Xc2.c > 0) {
            int i = c2404Xc2.i;
            C0251Ck0 c0251Ck0 = c6568oQ.d;
            int i2 = c0251Ck0.b;
            if ((i2 > 0 ? c0251Ck0.a[i2 - 1] : -2) != i) {
                if (!c6568oQ.c && c6568oQ.e) {
                    c6568oQ.h(false);
                    C7855tD c7855tD = c6568oQ.b;
                    c7855tD.getClass();
                    c7855tD.a.C(C0292Cu1.c);
                    c6568oQ.c = true;
                }
                if (i > 0) {
                    C5695l9 c5695l9A = c2404Xc2.a(i);
                    c0251Ck0.b(i);
                    c6568oQ.h(false);
                    C7855tD c7855tD2 = c6568oQ.b;
                    c7855tD2.getClass();
                    C0188Bu1 c0188Bu1 = C0188Bu1.c;
                    C2475Xu1 c2475Xu1 = c7855tD2.a;
                    c2475Xu1.D(c0188Bu1);
                    I83.g(c2475Xu1, 0, c5695l9A);
                    int i3 = c2475Xu1.g;
                    int i4 = c0188Bu1.a;
                    int iX = C2475Xu1.x(c2475Xu1, i4);
                    int i5 = c0188Bu1.b;
                    if (i3 != iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i5)) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        for (int i7 = 0; i7 < i4; i7++) {
                            if (((1 << i7) & c2475Xu1.g) != 0) {
                                if (i6 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(c0188Bu1.b(i7));
                                i6++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder();
                        int i8 = 0;
                        for (int i9 = 0; i9 < i5; i9++) {
                            if (((1 << i9) & c2475Xu1.h) != 0) {
                                if (i6 > 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(c0188Bu1.c(i9));
                                i8++;
                            }
                        }
                        String string2 = sb2.toString();
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(c0188Bu1);
                        sb3.append(". Not all arguments were provided. Missing ");
                        sb3.append(i6);
                        sb3.append(" int arguments (");
                        NK.i(i8, string, ") and ", " object arguments (", sb3);
                        NK.j(sb3, string2, ").");
                        throw null;
                    }
                    c6568oQ.c = true;
                }
            }
        }
        C7855tD c7855tD3 = c6568oQ.b;
        c7855tD3.getClass();
        c7855tD3.a.C(C1020Ju1.c);
        int i10 = c6568oQ.f;
        C2404Xc2 c2404Xc3 = c7639sQ.F;
        c6568oQ.f = AbstractC9264yU0.s(c2404Xc3.g, c2404Xc3.b) + i10;
    }

    public final void O(AB1 ab1) {
        LW1 lw1 = this.u;
        if (lw1 == null) {
            lw1 = new LW1(29);
            this.u = lw1;
        }
        ((SparseArray) lw1.P).put(this.F.g, ab1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public final void P(int i, int i2, int i3) {
        C2404Xc2 c2404Xc2 = this.F;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (AbstractC9264yU0.y(i, c2404Xc2.b) == i2) {
                i3 = i2;
            } else {
                int[] iArr = c2404Xc2.b;
                if (AbstractC9264yU0.y(i2, iArr) == i) {
                    i3 = i;
                } else {
                    int i4 = iArr[(i * 5) + 2];
                    if (i4 == iArr[(i2 * 5) + 2]) {
                        i3 = i4;
                    } else {
                        int iY = i;
                        int i5 = 0;
                        while (iY > 0 && iY != i3) {
                            iY = AbstractC9264yU0.y(iY, iArr);
                            i5++;
                        }
                        int iY2 = i2;
                        int i6 = 0;
                        while (iY2 > 0 && iY2 != i3) {
                            iY2 = AbstractC9264yU0.y(iY2, iArr);
                            i6++;
                        }
                        int i7 = i5 - i6;
                        int i8 = i;
                        for (int i9 = 0; i9 < i7; i9++) {
                            i8 = iArr[(i8 * 5) + 2];
                        }
                        int i10 = i6 - i5;
                        int i11 = i2;
                        for (int i12 = 0; i12 < i10; i12++) {
                            i11 = iArr[(i11 * 5) + 2];
                        }
                        i3 = i8;
                        for (int i13 = i11; i3 != i13; i13 = iArr[(i13 * 5) + 2]) {
                            i3 = iArr[(i3 * 5) + 2];
                        }
                    }
                }
            }
        }
        while (i > 0 && i != i3) {
            if (AbstractC9264yU0.v(i, c2404Xc2.b)) {
                this.L.e();
            }
            i = AbstractC9264yU0.y(i, c2404Xc2.b);
        }
        q(i2, i3);
    }

    public final Object Q() {
        boolean z = this.O;
        C6536oI c6536oI = C6300nQ.a;
        if (z) {
            p0();
            return c6536oI;
        }
        Object objH = this.F.h();
        if (!this.x || (objH instanceof C6836pQ)) {
            return objH instanceof C8185uS1 ? ((C8185uS1) objH).a : objH;
        }
        return c6536oI;
    }

    public final void R() {
        C6568oQ c6568oQ = this.L;
        C2508Yc2 c2508Yc2 = this.c;
        if (c2508Yc2.P <= 0 || !AbstractC9264yU0.q(0, c2508Yc2.O)) {
            return;
        }
        C7855tD c7855tD = new C7855tD();
        this.K = c7855tD;
        C2404Xc2 c2404Xc2F = c2508Yc2.f();
        try {
            this.F = c2404Xc2F;
            C7855tD c7855tD2 = c6568oQ.b;
            try {
                c6568oQ.b = c7855tD;
                S(0, 0, this, false);
                c6568oQ.g();
                c6568oQ.f();
                if (c6568oQ.c) {
                    C7855tD c7855tD3 = c6568oQ.b;
                    c7855tD3.getClass();
                    c7855tD3.a.C(C1435Nu1.c);
                    if (c6568oQ.c) {
                        c6568oQ.h(false);
                        c6568oQ.h(false);
                        C7855tD c7855tD4 = c6568oQ.b;
                        c7855tD4.getClass();
                        c7855tD4.a.C(C9646zu1.c);
                        c6568oQ.c = false;
                    }
                }
                c6568oQ.b = c7855tD2;
                c2404Xc2F.c();
            } catch (Throwable th) {
                c6568oQ.b = c7855tD2;
                throw th;
            }
        } catch (Throwable th2) {
            c2404Xc2F.c();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    public final void T() {
        int iRotateLeft;
        int iHashCode;
        int iHashCode2;
        if (this.r.isEmpty()) {
            this.k = this.F.l() + this.k;
            return;
        }
        C2404Xc2 c2404Xc2 = this.F;
        int iF = c2404Xc2.f();
        int i = c2404Xc2.g;
        int i2 = c2404Xc2.h;
        int[] iArr = c2404Xc2.b;
        Object objJ = i < i2 ? c2404Xc2.j(i, iArr) : null;
        Object objE = c2404Xc2.e();
        int i3 = this.l;
        C6536oI c6536oI = C6300nQ.a;
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(c6536oI)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ iF, 3) ^ i3;
            } else {
                this.P = Integer.rotateLeft(objE.hashCode() ^ Integer.rotateLeft(this.P, 3), 3) ^ i3;
            }
            a0(null, AbstractC9264yU0.v(c2404Xc2.g, iArr));
            M();
            c2404Xc2.d();
            if (objJ != null) {
                if (objJ instanceof Enum) {
                    iHashCode = ((Enum) objJ).ordinal();
                } else {
                    iHashCode = objJ.hashCode();
                }
                iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.P, 3);
            } else {
                if (objE == null && iF == 207 && !objE.equals(c6536oI)) {
                    this.P = Integer.rotateRight(Integer.hashCode(objE.hashCode()) ^ Integer.rotateRight(this.P ^ i3, 3), 3);
                    return;
                }
                iHashCode2 = Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(iF);
            }
            this.P = Integer.rotateRight(iHashCode2, 3);
        }
        iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.P, 3), 3);
        this.P = iRotateLeft;
        a0(null, AbstractC9264yU0.v(c2404Xc2.g, iArr));
        M();
        c2404Xc2.d();
        if (objJ != null) {
            if (objE == null) {
            }
            iHashCode2 = Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(iF);
        } else {
            if (objJ instanceof Enum) {
                iHashCode = ((Enum) objJ).ordinal();
            } else {
                iHashCode = objJ.hashCode();
            }
            iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.P, 3);
        }
        this.P = Integer.rotateRight(iHashCode2, 3);
    }

    public final void U() {
        C2404Xc2 c2404Xc2 = this.F;
        int i = c2404Xc2.i;
        this.k = i >= 0 ? AbstractC9264yU0.x(i, c2404Xc2.b) : 0;
        this.F.m();
    }

    public final void V() {
        if (this.k != 0) {
            AbstractC5255jW2.c("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        BO1 bo1C = C();
        if (bo1C != null) {
            bo1C.a |= 16;
        }
        if (this.r.isEmpty()) {
            U();
        } else {
            M();
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0200 A[LOOP:1: B:105:0x01bb->B:120:0x0200, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:211:0x0408  */
    /* JADX WARN: Code duplicated, block: B:214:0x041f  */
    /* JADX WARN: Code duplicated, block: B:217:0x043b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0440 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0444  */
    /* JADX WARN: Code duplicated, block: B:222:0x044a  */
    /* JADX WARN: Code duplicated, block: B:224:0x044d  */
    /* JADX WARN: Code duplicated, block: B:228:0x047e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0480  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:238:0x0274 A[EDGE_INSN: B:238:0x0274->B:149:0x0274 BREAK  A[LOOP:1: B:105:0x01bb->B:120:0x0200], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x0114  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0139  */
    /* JADX WARN: Code duplicated, block: B:75:0x0143  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157  */
    /* JADX WARN: Code duplicated, block: B:87:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x017b  */
    public final void W(Object obj, int i, int i2, Object obj2) {
        int iRotateLeft;
        boolean z;
        boolean z2;
        C4904iB1 c4904iB1;
        C4904iB1 c4904iB2;
        Object objValueOf;
        C4249fk1 c4249fk1;
        Object objE;
        Object objRemove;
        ArrayList arrayList;
        C1495Oj1 c1495Oj1;
        int i3;
        C2878ad2 c2878ad2;
        int i4;
        int i5;
        int i6;
        int i7;
        C2404Xc2 c2404Xc2;
        ArrayList arrayList2;
        int i8;
        int[] iArr;
        int iX;
        C2878ad2 c2878ad3;
        int i9;
        C4904iB1 c4904iB3;
        Object obj3 = obj;
        p0();
        int i10 = this.l;
        C6536oI c6536oI = C6300nQ.a;
        if (obj3 == null) {
            if (obj2 == null || i != 207 || obj2.equals(c6536oI)) {
                iRotateLeft = i10 ^ Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ i, 3);
            } else {
                this.P = i10 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(this.P, 3), 3);
            }
            if (obj3 == null) {
                this.l++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.O) {
                this.F.k++;
                c2878ad3 = this.H;
                i9 = c2878ad3.t;
                if (z) {
                    c2878ad3.L(c6536oI, c6536oI, true, i);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = c6536oI;
                    }
                    c2878ad3.L(obj3, obj2, false, i);
                } else {
                    if (obj3 == null) {
                        obj3 = c6536oI;
                    }
                    c2878ad3.L(obj3, c6536oI, false, i);
                }
                c4904iB3 = this.i;
                if (c4904iB3 != null) {
                    int i11 = (-2) - i9;
                    NF0 nf0 = new NF0(-1, i, i11, -1);
                    c4904iB3.e.i(i11, new C3190bn0(-1, this.j - c4904iB3.b, 0));
                    c4904iB3.d.add(nf0);
                }
                y(z, null);
                return;
            }
            if (i2 != 1 && this.x) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.i == null) {
                int iF = this.F.f();
                if (z2 && iF == i) {
                    C2404Xc2 c2404Xc3 = this.F;
                    int i12 = c2404Xc3.g;
                    if (AbstractC2894ag3.b(obj3, i12 < c2404Xc3.h ? c2404Xc3.j(i12, c2404Xc3.b) : null)) {
                        a0(obj2, z);
                    } else {
                        c2404Xc2 = this.F;
                        c2404Xc2.getClass();
                        arrayList2 = new ArrayList();
                        if (c2404Xc2.k <= 0) {
                            i8 = c2404Xc2.g;
                            while (i8 < c2404Xc2.h) {
                                int i13 = i8 * 5;
                                iArr = c2404Xc2.b;
                                int i14 = iArr[i13];
                                Object objJ = c2404Xc2.j(i8, iArr);
                                if (AbstractC9264yU0.v(i8, iArr)) {
                                    iX = 1;
                                } else {
                                    iX = AbstractC9264yU0.x(i8, iArr);
                                }
                                arrayList2.add(new NF0(objJ, i14, i8, iX));
                                i8 += iArr[i13 + 3];
                            }
                        }
                        this.i = new C4904iB1(arrayList2, this.j);
                    }
                } else {
                    c2404Xc2 = this.F;
                    c2404Xc2.getClass();
                    arrayList2 = new ArrayList();
                    if (c2404Xc2.k <= 0) {
                        i8 = c2404Xc2.g;
                        while (i8 < c2404Xc2.h) {
                            int i15 = i8 * 5;
                            iArr = c2404Xc2.b;
                            int i16 = iArr[i15];
                            Object objJ2 = c2404Xc2.j(i8, iArr);
                            if (AbstractC9264yU0.v(i8, iArr)) {
                                iX = 1;
                            } else {
                                iX = AbstractC9264yU0.x(i8, iArr);
                            }
                            arrayList2.add(new NF0(objJ2, i16, i8, iX));
                            i8 += iArr[i15 + 3];
                        }
                    }
                    this.i = new C4904iB1(arrayList2, this.j);
                }
            }
            c4904iB1 = this.i;
            if (c4904iB1 == null) {
                c4904iB2 = null;
            } else {
                if (obj3 != null) {
                    objValueOf = new C6789pE0(Integer.valueOf(i), obj3);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                c4249fk1 = ((C4517gk1) c4904iB1.f.getValue()).a;
                objE = c4249fk1.e(objValueOf);
                if (objE != null) {
                    objRemove = null;
                } else if ((objE instanceof List) || ((objE instanceof TE0) && !(objE instanceof VE0))) {
                    c4249fk1.g(objValueOf);
                    objRemove = objE;
                } else {
                    List listB = ZF2.b(objE);
                    objRemove = listB.remove(0);
                    if (listB.isEmpty()) {
                        c4249fk1.g(objValueOf);
                    }
                }
                NF0 nf1 = (NF0) objRemove;
                arrayList = c4904iB1.d;
                c1495Oj1 = c4904iB1.e;
                i3 = c4904iB1.b;
                if (!z2 || nf1 == null) {
                    this.F.k++;
                    this.O = true;
                    this.J = null;
                    if (this.H.w) {
                        C2878ad2 c2878ad2H = this.G.h();
                        this.H = c2878ad2H;
                        c2878ad2H.G();
                        this.I = false;
                        this.J = null;
                    }
                    this.H.d();
                    c2878ad2 = this.H;
                    int i17 = c2878ad2.t;
                    if (z) {
                        c2878ad2.L(c6536oI, c6536oI, true, i);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = c6536oI;
                        }
                        c2878ad2.L(obj3, obj2, false, i);
                    } else {
                        if (obj3 == null) {
                            obj3 = c6536oI;
                        }
                        c2878ad2.L(obj3, c6536oI, false, i);
                    }
                    this.M = this.H.b(i17);
                    int i18 = (-2) - i17;
                    NF0 nf2 = new NF0(-1, i, i18, -1);
                    c1495Oj1.i(i18, new C3190bn0(-1, this.j - i3, 0));
                    arrayList.add(nf2);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i4 = 0;
                    } else {
                        i4 = this.j;
                    }
                    c4904iB2 = new C4904iB1(arrayList3, i4);
                } else {
                    arrayList.add(nf1);
                    int i19 = nf1.c;
                    C3190bn0 c3190bn0 = (C3190bn0) c1495Oj1.f(i19);
                    this.j = (c3190bn0 != null ? c3190bn0.b : -1) + i3;
                    C3190bn0 c3190bn1 = (C3190bn0) c1495Oj1.f(i19);
                    int i20 = c3190bn1 != null ? c3190bn1.a : -1;
                    int i21 = c4904iB1.c;
                    int i22 = i20 - i21;
                    char c = 7;
                    int i23 = 8;
                    if (i20 <= i21) {
                        i5 = i22;
                        if (i21 > i20) {
                            Object[] objArr = c1495Oj1.c;
                            long[] jArr = c1495Oj1.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j = jArr[i24];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i25 = 8 - ((~(i24 - length)) >>> 31);
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            if ((j & 255) < 128) {
                                                C3190bn0 c3190bn2 = (C3190bn0) objArr[(i24 << 3) + i26];
                                                int i27 = c3190bn2.a;
                                                if (i27 == i20) {
                                                    c3190bn2.a = i21;
                                                } else if (i20 + 1 <= i27 && i27 < i21) {
                                                    c3190bn2.a = i27 - 1;
                                                }
                                                i7 = 8;
                                            } else {
                                                i7 = i23;
                                            }
                                            j >>= i7;
                                            i26++;
                                            i23 = i7;
                                        }
                                        i6 = i23;
                                        if (i25 != i6) {
                                            break;
                                        }
                                    } else {
                                        i6 = i23;
                                    }
                                    if (i24 == length) {
                                        break;
                                    }
                                    i24++;
                                    i23 = i6;
                                }
                            }
                        }
                    } else {
                        Object[] objArr2 = c1495Oj1.c;
                        long[] jArr2 = c1495Oj1.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i28 = 0;
                            while (true) {
                                long j2 = jArr2[i28];
                                i5 = i22;
                                if ((((~j2) << c) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                    for (int i30 = 0; i30 < i29; i30++) {
                                        if ((j2 & 255) < 128) {
                                            C3190bn0 c3190bn3 = (C3190bn0) objArr2[(i28 << 3) + i30];
                                            int i31 = c3190bn3.a;
                                            if (i31 == i20) {
                                                c3190bn3.a = i21;
                                            } else if (i21 <= i31 && i31 < i20) {
                                                c3190bn3.a = i31 + 1;
                                            }
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i29 != 8) {
                                        break;
                                    }
                                    if (i28 != length2) {
                                        break;
                                    }
                                    i28++;
                                    i22 = i5;
                                    c = 7;
                                } else if (i28 != length2) {
                                    break;
                                    break;
                                } else {
                                    i28++;
                                    i22 = i5;
                                    c = 7;
                                }
                            }
                        } else {
                            i5 = i22;
                        }
                    }
                    C6568oQ c6568oQ = this.L;
                    int i32 = c6568oQ.f;
                    C7639sQ c7639sQ = c6568oQ.a;
                    c6568oQ.f = (i19 - c7639sQ.F.g) + i32;
                    this.F.k(i19);
                    if (i5 > 0) {
                        c6568oQ.h(false);
                        C2404Xc2 c2404Xc4 = c7639sQ.F;
                        if (c2404Xc4.c > 0) {
                            int i33 = c2404Xc4.i;
                            C0251Ck0 c0251Ck0 = c6568oQ.d;
                            int i34 = c0251Ck0.b;
                            if ((i34 > 0 ? c0251Ck0.a[i34 - 1] : -2) != i33) {
                                if (!c6568oQ.c && c6568oQ.e) {
                                    c6568oQ.h(false);
                                    C7855tD c7855tD = c6568oQ.b;
                                    c7855tD.getClass();
                                    c7855tD.a.C(C0292Cu1.c);
                                    c6568oQ.c = true;
                                }
                                if (i33 > 0) {
                                    C5695l9 c5695l9A = c2404Xc4.a(i33);
                                    c0251Ck0.b(i33);
                                    c6568oQ.h(false);
                                    C7855tD c7855tD2 = c6568oQ.b;
                                    c7855tD2.getClass();
                                    C0188Bu1 c0188Bu1 = C0188Bu1.c;
                                    C2475Xu1 c2475Xu1 = c7855tD2.a;
                                    c2475Xu1.D(c0188Bu1);
                                    I83.g(c2475Xu1, 0, c5695l9A);
                                    int i35 = c2475Xu1.g;
                                    int i36 = c0188Bu1.a;
                                    int iX2 = C2475Xu1.x(c2475Xu1, i36);
                                    int i37 = c0188Bu1.b;
                                    if (i35 != iX2 || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i37)) {
                                        int i38 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i39 = 0;
                                        int i40 = 0;
                                        while (i39 < i36) {
                                            if (((i38 << i39) & c2475Xu1.g) != 0) {
                                                if (i40 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(c0188Bu1.b(i39));
                                                i40++;
                                            }
                                            i39++;
                                            i38 = 1;
                                        }
                                        String string = sb.toString();
                                        StringBuilder sb2 = new StringBuilder();
                                        int i41 = 0;
                                        int i42 = 0;
                                        while (i41 < i37) {
                                            int i43 = i37;
                                            if (((1 << i41) & c2475Xu1.h) != 0) {
                                                if (i40 > 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(c0188Bu1.c(i41));
                                                i42++;
                                            }
                                            i41++;
                                            i37 = i43;
                                        }
                                        String string2 = sb2.toString();
                                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                        sb3.append(c0188Bu1);
                                        sb3.append(". Not all arguments were provided. Missing ");
                                        sb3.append(i40);
                                        sb3.append(" int arguments (");
                                        NK.i(i42, string, ") and ", " object arguments (", sb3);
                                        NK.j(sb3, string2, ").");
                                        throw null;
                                    }
                                    c6568oQ.c = true;
                                }
                            }
                        }
                        C7855tD c7855tD3 = c6568oQ.b;
                        c7855tD3.getClass();
                        C0708Gu1 c0708Gu1 = C0708Gu1.c;
                        C2475Xu1 c2475Xu2 = c7855tD3.a;
                        c2475Xu2.D(c0708Gu1);
                        I83.f(c2475Xu2, 0, i5);
                        int i44 = c2475Xu2.g;
                        int i45 = c0708Gu1.a;
                        int iX3 = C2475Xu1.x(c2475Xu2, i45);
                        int i46 = c0708Gu1.b;
                        if (i44 != iX3 || c2475Xu2.h != C2475Xu1.x(c2475Xu2, i46)) {
                            StringBuilder sb4 = new StringBuilder();
                            int i47 = 0;
                            for (int i48 = 0; i48 < i45; i48++) {
                                if (((1 << i48) & c2475Xu2.g) != 0) {
                                    if (i47 > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(c0708Gu1.b(i48));
                                    i47++;
                                }
                            }
                            String string3 = sb4.toString();
                            StringBuilder sb5 = new StringBuilder();
                            int i49 = 0;
                            int i50 = 0;
                            while (i49 < i46) {
                                int i51 = i46;
                                if (((1 << i49) & c2475Xu2.h) != 0) {
                                    if (i47 > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(c0708Gu1.c(i49));
                                    i50++;
                                }
                                i49++;
                                i46 = i51;
                            }
                            String string4 = sb5.toString();
                            StringBuilder sb6 = new StringBuilder("Error while pushing ");
                            sb6.append(c0708Gu1);
                            sb6.append(". Not all arguments were provided. Missing ");
                            sb6.append(i47);
                            sb6.append(" int arguments (");
                            NK.i(i50, string3, ") and ", " object arguments (", sb6);
                            NK.j(sb6, string4, ").");
                            throw null;
                        }
                    }
                    a0(obj2, z);
                    c4904iB2 = null;
                }
            }
            y(z, c4904iB2);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(this.P, 3), 3);
        this.P = iRotateLeft;
        if (obj3 == null) {
            this.l++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.O) {
            this.F.k++;
            c2878ad3 = this.H;
            i9 = c2878ad3.t;
            if (z) {
                c2878ad3.L(c6536oI, c6536oI, true, i);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = c6536oI;
                }
                c2878ad3.L(obj3, obj2, false, i);
            } else {
                if (obj3 == null) {
                    obj3 = c6536oI;
                }
                c2878ad3.L(obj3, c6536oI, false, i);
            }
            c4904iB3 = this.i;
            if (c4904iB3 != null) {
                int i110 = (-2) - i9;
                NF0 nf3 = new NF0(-1, i, i110, -1);
                c4904iB3.e.i(i110, new C3190bn0(-1, this.j - c4904iB3.b, 0));
                c4904iB3.d.add(nf3);
            }
            y(z, null);
            return;
        }
        if (i2 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.i == null) {
            int iF2 = this.F.f();
            if (z2) {
                c2404Xc2 = this.F;
                c2404Xc2.getClass();
                arrayList2 = new ArrayList();
                if (c2404Xc2.k <= 0) {
                    i8 = c2404Xc2.g;
                    while (i8 < c2404Xc2.h) {
                        int i111 = i8 * 5;
                        iArr = c2404Xc2.b;
                        int i112 = iArr[i111];
                        Object objJ3 = c2404Xc2.j(i8, iArr);
                        if (AbstractC9264yU0.v(i8, iArr)) {
                            iX = 1;
                        } else {
                            iX = AbstractC9264yU0.x(i8, iArr);
                        }
                        arrayList2.add(new NF0(objJ3, i112, i8, iX));
                        i8 += iArr[i111 + 3];
                    }
                }
                this.i = new C4904iB1(arrayList2, this.j);
            } else {
                c2404Xc2 = this.F;
                c2404Xc2.getClass();
                arrayList2 = new ArrayList();
                if (c2404Xc2.k <= 0) {
                    i8 = c2404Xc2.g;
                    while (i8 < c2404Xc2.h) {
                        int i113 = i8 * 5;
                        iArr = c2404Xc2.b;
                        int i114 = iArr[i113];
                        Object objJ4 = c2404Xc2.j(i8, iArr);
                        if (AbstractC9264yU0.v(i8, iArr)) {
                            iX = 1;
                        } else {
                            iX = AbstractC9264yU0.x(i8, iArr);
                        }
                        arrayList2.add(new NF0(objJ4, i114, i8, iX));
                        i8 += iArr[i113 + 3];
                    }
                }
                this.i = new C4904iB1(arrayList2, this.j);
            }
        }
        c4904iB1 = this.i;
        if (c4904iB1 == null) {
            c4904iB2 = null;
        } else {
            if (obj3 != null) {
                objValueOf = new C6789pE0(Integer.valueOf(i), obj3);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            c4249fk1 = ((C4517gk1) c4904iB1.f.getValue()).a;
            objE = c4249fk1.e(objValueOf);
            if (objE != null) {
                objRemove = null;
            } else if (objE instanceof List) {
                c4249fk1.g(objValueOf);
                objRemove = objE;
            } else {
                c4249fk1.g(objValueOf);
                objRemove = objE;
            }
            NF0 nf4 = (NF0) objRemove;
            arrayList = c4904iB1.d;
            c1495Oj1 = c4904iB1.e;
            i3 = c4904iB1.b;
            if (z2) {
            }
            this.F.k++;
            this.O = true;
            this.J = null;
            if (this.H.w) {
                C2878ad2 c2878ad2H2 = this.G.h();
                this.H = c2878ad2H2;
                c2878ad2H2.G();
                this.I = false;
                this.J = null;
            }
            this.H.d();
            c2878ad2 = this.H;
            int i115 = c2878ad2.t;
            if (z) {
                c2878ad2.L(c6536oI, c6536oI, true, i);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = c6536oI;
                }
                c2878ad2.L(obj3, obj2, false, i);
            } else {
                if (obj3 == null) {
                    obj3 = c6536oI;
                }
                c2878ad2.L(obj3, c6536oI, false, i);
            }
            this.M = this.H.b(i115);
            int i116 = (-2) - i115;
            NF0 nf5 = new NF0(-1, i, i116, -1);
            c1495Oj1.i(i116, new C3190bn0(-1, this.j - i3, 0));
            arrayList.add(nf5);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i4 = 0;
            } else {
                i4 = this.j;
            }
            c4904iB2 = new C4904iB1(arrayList4, i4);
        }
        y(z, c4904iB2);
    }

    public final void X() {
        W(null, -127, 0, null);
    }

    public final void Y(int i, C1431Nt1 c1431Nt1) {
        W(c1431Nt1, i, 0, null);
    }

    public final void Z(int i, Object obj) {
        W(obj, i, 0, null);
    }

    public final void a() {
        j();
        this.h.a.clear();
        this.m.b = 0;
        this.s.b = 0;
        this.w.b = 0;
        this.u = null;
        C4755he0 c4755he0 = this.N;
        c4755he0.b.y();
        c4755he0.a.y();
        this.P = 0;
        this.z = 0;
        this.q = false;
        this.O = false;
        this.x = false;
        this.E = false;
        this.y = -1;
        C2404Xc2 c2404Xc2 = this.F;
        if (!c2404Xc2.f) {
            c2404Xc2.c();
        }
        if (this.H.w) {
            return;
        }
        z();
    }

    public final void a0(Object obj, boolean z) {
        if (z) {
            C2404Xc2 c2404Xc2 = this.F;
            if (c2404Xc2.k <= 0) {
                if (AbstractC9264yU0.v(c2404Xc2.g, c2404Xc2.b)) {
                    c2404Xc2.n();
                    return;
                } else {
                    Se3.d("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.F.e() != obj) {
            C6568oQ c6568oQ = this.L;
            c6568oQ.getClass();
            c6568oQ.h(false);
            C7855tD c7855tD = c6568oQ.b;
            c7855tD.getClass();
            C1955Su1 c1955Su1 = C1955Su1.c;
            C2475Xu1 c2475Xu1 = c7855tD.a;
            c2475Xu1.D(c1955Su1);
            I83.g(c2475Xu1, 0, obj);
            int i = c2475Xu1.g;
            int i2 = c1955Su1.a;
            int iX = C2475Xu1.x(c2475Xu1, i2);
            int i3 = c1955Su1.b;
            if (i != iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i3)) {
                StringBuilder sb = new StringBuilder();
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    if (((1 << i5) & c2475Xu1.g) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c1955Su1.b(i5));
                        i4++;
                    }
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    if (((1 << i7) & c2475Xu1.h) != 0) {
                        if (i4 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(c1955Su1.c(i7));
                        i6++;
                    }
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(c1955Su1);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i4);
                sb3.append(" int arguments (");
                NK.i(i6, string, ") and ", " object arguments (", sb3);
                NK.j(sb3, string2, ").");
                throw null;
            }
        }
        this.F.n();
    }

    public final void b0(int i) {
        int i2;
        int i3;
        if (this.i != null) {
            W(null, i, 0, null);
            return;
        }
        p0();
        this.P = this.l ^ Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ i, 3);
        this.l++;
        C2404Xc2 c2404Xc2 = this.F;
        boolean z = this.O;
        C6536oI c6536oI = C6300nQ.a;
        if (z) {
            c2404Xc2.k++;
            this.H.L(c6536oI, c6536oI, false, i);
            y(false, null);
            return;
        }
        if (c2404Xc2.f() == i && ((i3 = c2404Xc2.g) >= c2404Xc2.h || !AbstractC9264yU0.u(i3, c2404Xc2.b))) {
            c2404Xc2.n();
            y(false, null);
            return;
        }
        if (c2404Xc2.k <= 0 && (i2 = c2404Xc2.g) != c2404Xc2.h) {
            int i4 = this.j;
            N();
            this.L.i(i4, c2404Xc2.l());
            AbstractC5255jW2.a(this.r, i2, c2404Xc2.g);
        }
        c2404Xc2.k++;
        this.O = true;
        this.J = null;
        if (this.H.w) {
            C2878ad2 c2878ad2H = this.G.h();
            this.H = c2878ad2H;
            c2878ad2H.G();
            this.I = false;
            this.J = null;
        }
        C2878ad2 c2878ad2 = this.H;
        c2878ad2.d();
        int i5 = c2878ad2.t;
        c2878ad2.L(c6536oI, c6536oI, false, i);
        this.M = c2878ad2.b(i5);
        y(false, null);
    }

    public final void c(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        int i = 1;
        if (!this.O) {
            C6568oQ c6568oQ = this.L;
            c6568oQ.f();
            C7855tD c7855tD = c6568oQ.b;
            c7855tD.getClass();
            C2059Tu1 c2059Tu1 = C2059Tu1.c;
            C2475Xu1 c2475Xu1 = c7855tD.a;
            c2475Xu1.D(c2059Tu1);
            I83.g(c2475Xu1, 0, obj);
            ZF2.d(2, interfaceC0555Fi0);
            I83.g(c2475Xu1, 1, interfaceC0555Fi0);
            int i2 = c2475Xu1.g;
            int i3 = c2059Tu1.a;
            int iX = C2475Xu1.x(c2475Xu1, i3);
            int i4 = c2059Tu1.b;
            if (i2 == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (((1 << i6) & c2475Xu1.g) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c2059Tu1.b(i6));
                    i5++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                if (((1 << i8) & c2475Xu1.h) != 0) {
                    if (i5 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c2059Tu1.c(i8));
                    i7++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c2059Tu1);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i5);
            sb3.append(" int arguments (");
            NK.i(i7, string, ") and ", " object arguments (", sb3);
            NK.j(sb3, string2, ").");
            throw null;
        }
        C4755he0 c4755he0 = this.N;
        c4755he0.getClass();
        C2059Tu1 c2059Tu2 = C2059Tu1.c;
        C2475Xu1 c2475Xu2 = c4755he0.a;
        c2475Xu2.D(c2059Tu2);
        I83.g(c2475Xu2, 0, obj);
        ZF2.d(2, interfaceC0555Fi0);
        I83.g(c2475Xu2, 1, interfaceC0555Fi0);
        int i9 = c2475Xu2.g;
        int i10 = c2059Tu2.a;
        int iX2 = C2475Xu1.x(c2475Xu2, i10);
        int i11 = c2059Tu2.b;
        if (i9 == iX2 && c2475Xu2.h == C2475Xu1.x(c2475Xu2, i11)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int i12 = 0;
        int i13 = 0;
        while (i13 < i10) {
            if (((i << i13) & c2475Xu2.g) != 0) {
                if (i12 > 0) {
                    sb4.append(", ");
                }
                sb4.append(c2059Tu2.b(i13));
                i12++;
            }
            i13++;
            i = 1;
        }
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        int i14 = 0;
        int i15 = 0;
        while (i14 < i11) {
            int i16 = i11;
            if (((1 << i14) & c2475Xu2.h) != 0) {
                if (i12 > 0) {
                    sb5.append(", ");
                }
                sb5.append(c2059Tu2.c(i14));
                i15++;
            }
            i14++;
            i11 = i16;
        }
        String string4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(c2059Tu2);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i12);
        sb6.append(" int arguments (");
        NK.i(i15, string3, ") and ", " object arguments (", sb6);
        NK.j(sb6, string4, ").");
        throw null;
    }

    public final void c0(int i) {
        W(null, i, 0, null);
    }

    public final boolean d(float f) {
        Object objI = I();
        if ((objI instanceof Float) && f == ((Number) objI).floatValue()) {
            return false;
        }
        m0(Float.valueOf(f));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    public final C7639sQ d0(int i) {
        BO1 bo1;
        b0(i);
        boolean z = this.O;
        C3571dD c3571dD = this.D;
        C8979xQ c8979xQ = this.g;
        if (z) {
            BO1 bo2 = new BO1(c8979xQ);
            c3571dD.a.add(bo2);
            m0(bo2);
            bo2.e = this.A;
            bo2.a &= -17;
        } else {
            ArrayList arrayList = this.r;
            int iF = AbstractC5255jW2.f(this.F.i, arrayList);
            BD0 bd0 = iF >= 0 ? (BD0) arrayList.remove(iF) : null;
            Object objH = this.F.h();
            if (AbstractC2894ag3.b(objH, C6300nQ.a)) {
                bo1 = new BO1(c8979xQ);
                m0(bo1);
            } else {
                bo1 = (BO1) objH;
            }
            if (bd0 == null) {
                int i2 = bo1.a;
                boolean z2 = (i2 & 64) != 0;
                if (z2) {
                    bo1.a = i2 & (-65);
                }
                if (z2) {
                    bo1.a |= 8;
                } else {
                    bo1.a &= -9;
                }
            } else {
                bo1.a |= 8;
            }
            c3571dD.a.add(bo1);
            bo1.e = this.A;
            bo1.a &= -17;
        }
        return this;
    }

    public final boolean e(int i) {
        Object objI = I();
        if ((objI instanceof Integer) && i == ((Number) objI).intValue()) {
            return false;
        }
        m0(Integer.valueOf(i));
        return true;
    }

    public final void e0(Object obj) {
        if (!this.O && this.F.f() == 207 && !AbstractC2894ag3.b(this.F.e(), obj) && this.y < 0) {
            this.y = this.F.g;
            this.x = true;
        }
        W(null, 207, 0, obj);
    }

    public final boolean f(long j) {
        Object objI = I();
        if ((objI instanceof Long) && j == ((Number) objI).longValue()) {
            return false;
        }
        m0(Long.valueOf(j));
        return true;
    }

    public final void f0() {
        W(null, 125, 2, null);
        this.q = true;
    }

    public final boolean g(Object obj) {
        if (AbstractC2894ag3.b(I(), obj)) {
            return false;
        }
        m0(obj);
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g0() {
        this.l = 0;
        C2508Yc2 c2508Yc2 = this.c;
        this.F = c2508Yc2.f();
        W(null, 100, 0, null);
        AbstractC8175uQ abstractC8175uQ = this.b;
        abstractC8175uQ.n();
        this.t = abstractC8175uQ.f();
        this.w.b(this.v ? 1 : 0);
        this.v = g(this.t);
        this.J = null;
        if (!this.p) {
            this.p = abstractC8175uQ.d();
        }
        if (!this.B) {
            this.B = abstractC8175uQ.e();
        }
        Set set = (Set) AbstractC4510gi3.o(this.t, AbstractC4367gB0.a);
        if (set != null) {
            set.add(c2508Yc2);
            abstractC8175uQ.k(set);
        }
        W(null, abstractC8175uQ.g(), 0, null);
    }

    public final boolean h(boolean z) {
        Object objI = I();
        if ((objI instanceof Boolean) && z == ((Boolean) objI).booleanValue()) {
            return false;
        }
        m0(Boolean.valueOf(z));
        return true;
    }

    public final boolean h0(BO1 bo1, Object obj) {
        C5695l9 c5695l9 = bo1.c;
        if (c5695l9 == null) {
            return false;
        }
        int iD = this.F.a.d(c5695l9);
        if (!this.E || iD < this.F.g) {
            return false;
        }
        ArrayList arrayList = this.r;
        int iF = AbstractC5255jW2.f(iD, arrayList);
        if (iF < 0) {
            int i = -(iF + 1);
            if (!(obj instanceof RY)) {
                obj = null;
            }
            arrayList.add(i, new BD0(bo1, iD, obj));
        } else {
            BD0 bd0 = (BD0) arrayList.get(iF);
            if (obj instanceof RY) {
                Object obj2 = bd0.c;
                if (obj2 == null) {
                    bd0.c = obj;
                } else if (obj2 instanceof C5319jk1) {
                    ((C5319jk1) obj2).a(obj);
                } else {
                    int i2 = DY1.a;
                    C5319jk1 c5319jk1 = new C5319jk1(2);
                    c5319jk1.b[c5319jk1.d(obj2)] = obj2;
                    c5319jk1.b[c5319jk1.d(obj)] = obj;
                    bd0.c = c5319jk1;
                }
            } else {
                bd0.c = null;
            }
        }
        return true;
    }

    public final boolean i(Object obj) {
        if (I() == obj) {
            return false;
        }
        m0(obj);
        return true;
    }

    public final void i0(int i, int i2) {
        if (n0(i) != i2) {
            if (i < 0) {
                C1287Mj1 c1287Mj1 = this.o;
                if (c1287Mj1 == null) {
                    c1287Mj1 = new C1287Mj1();
                    this.o = c1287Mj1;
                }
                c1287Mj1.g(i, i2);
                return;
            }
            int[] iArr = this.n;
            if (iArr == null) {
                int i3 = this.F.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.n = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void j() {
        this.i = null;
        this.j = 0;
        this.k = 0;
        this.P = 0;
        this.q = false;
        C6568oQ c6568oQ = this.L;
        c6568oQ.c = false;
        c6568oQ.d.b = 0;
        c6568oQ.f = 0;
        this.D.a.clear();
        this.n = null;
        this.o = null;
    }

    public final void j0(int i, int i2) {
        int iN0 = n0(i);
        if (iN0 != i2) {
            int i3 = i2 - iN0;
            C3571dD c3571dD = this.h;
            int size = c3571dD.a.size() - 1;
            while (i != -1) {
                int iN1 = n0(i) + i3;
                i0(i, iN1);
                for (int i4 = size; -1 < i4; i4--) {
                    C4904iB1 c4904iB1 = (C4904iB1) c3571dD.a.get(i4);
                    if (c4904iB1 != null && c4904iB1.a(i, iN1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                if (i < 0) {
                    i = this.F.i;
                } else if (AbstractC9264yU0.v(i, this.F.b)) {
                    return;
                } else {
                    i = AbstractC9264yU0.y(i, this.F.b);
                }
            }
        }
    }

    public final int k(int i, int i2, int i3, int i4) {
        int iOrdinal;
        Object objB;
        if (i == i3) {
            return i4;
        }
        C2404Xc2 c2404Xc2 = this.F;
        boolean zU = AbstractC9264yU0.u(i, c2404Xc2.b);
        int[] iArr = c2404Xc2.b;
        if (zU) {
            Object objJ = c2404Xc2.j(i, iArr);
            if (objJ != null) {
                iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iOrdinal = 0;
            }
        } else {
            int iHashCode = iArr[i * 5];
            if (iHashCode == 207 && (objB = c2404Xc2.b(i, iArr)) != null && !objB.equals(C6300nQ.a)) {
                iHashCode = objB.hashCode();
            }
            iOrdinal = iHashCode;
        }
        if (iOrdinal == 126665345) {
            return iOrdinal;
        }
        int iY = AbstractC9264yU0.y(i, this.F.b);
        if (iY != i3) {
            i4 = k(iY, J(iY), i3, i4);
        }
        if (AbstractC9264yU0.u(i, this.F.b)) {
            i2 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i4, 3) ^ iOrdinal, 3) ^ i2;
    }

    public final C9457zB1 k0(AB1 ab1, C9457zB1 c9457zB1) {
        C9457zB1 c9457zB2 = (C9457zB1) ab1;
        c9457zB2.getClass();
        C9189yB1 c9189yB1 = new C9189yB1(c9457zB2);
        c9189yB1.U = c9457zB2;
        c9189yB1.putAll(c9457zB1);
        C9457zB1 c9457zB1C = c9189yB1.build();
        Y(204, AbstractC5255jW2.d);
        I();
        m0(c9457zB1C);
        I();
        m0(c9457zB1);
        r(false);
        return c9457zB1C;
    }

    public final Object l(GM1 gm1) {
        return AbstractC4510gi3.o(n(), gm1);
    }

    public final void l0(Object obj) {
        int i;
        C2404Xc2 c2404Xc2;
        int i2;
        C2878ad2 c2878ad2;
        if (obj instanceof InterfaceC7917tS1) {
            C5695l9 c5695l9A = null;
            if (this.O) {
                C7855tD c7855tD = this.L.b;
                c7855tD.getClass();
                C0916Iu1 c0916Iu1 = C0916Iu1.c;
                C2475Xu1 c2475Xu1 = c7855tD.a;
                c2475Xu1.D(c0916Iu1);
                I83.g(c2475Xu1, 0, (InterfaceC7917tS1) obj);
                int i3 = c2475Xu1.g;
                int i4 = c0916Iu1.a;
                int iX = C2475Xu1.x(c2475Xu1, i4);
                int i5 = c0916Iu1.b;
                if (i3 != iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i4; i7++) {
                        if (((1 << i7) & c2475Xu1.g) != 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0916Iu1.b(i7));
                            i6++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i8 = 0;
                    for (int i9 = 0; i9 < i5; i9++) {
                        if (((1 << i9) & c2475Xu1.h) != 0) {
                            if (i6 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c0916Iu1.c(i9));
                            i8++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(c0916Iu1);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i6);
                    sb3.append(" int arguments (");
                    NK.i(i8, string, ") and ", " object arguments (", sb3);
                    NK.j(sb3, string2, ").");
                    throw null;
                }
            }
            this.d.add(obj);
            InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) obj;
            if (this.O) {
                C2878ad2 c2878ad3 = this.H;
                int i10 = c2878ad3.t;
                if (i10 > c2878ad3.v + 1) {
                    int i11 = i10 - 1;
                    int iZ = c2878ad3.z(i11, c2878ad3.b);
                    while (true) {
                        i2 = i11;
                        i11 = iZ;
                        c2878ad2 = this.H;
                        if (i11 == c2878ad2.v || i11 < 0) {
                            break;
                        } else {
                            iZ = c2878ad2.z(i11, c2878ad2.b);
                        }
                    }
                    c5695l9A = c2878ad2.b(i2);
                }
            } else {
                C2404Xc2 c2404Xc3 = this.F;
                int i12 = c2404Xc3.g;
                if (i12 > c2404Xc3.i + 1) {
                    int i13 = i12 - 1;
                    int iY = AbstractC9264yU0.y(i13, c2404Xc3.b);
                    while (true) {
                        i = i13;
                        i13 = iY;
                        c2404Xc2 = this.F;
                        if (i13 == c2404Xc2.i || i13 < 0) {
                            break;
                        } else {
                            iY = AbstractC9264yU0.y(i13, c2404Xc2.b);
                        }
                    }
                    c5695l9A = c2404Xc2.a(i);
                }
            }
            C8185uS1 c8185uS1 = new C8185uS1();
            c8185uS1.a = interfaceC7917tS1;
            c8185uS1.b = c5695l9A;
            obj = c8185uS1;
        }
        m0(obj);
    }

    public final void m(InterfaceC0035Ai0 interfaceC0035Ai0) {
        if (!this.q) {
            AbstractC5255jW2.c("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (!this.O) {
            AbstractC5255jW2.c("createNode() can only be called when inserting");
            throw null;
        }
        C0251Ck0 c0251Ck0 = this.m;
        int i = c0251Ck0.a[c0251Ck0.b - 1];
        C2878ad2 c2878ad2 = this.H;
        C5695l9 c5695l9B = c2878ad2.b(c2878ad2.v);
        this.k++;
        C4755he0 c4755he0 = this.N;
        C0396Du1 c0396Du1 = C0396Du1.d;
        C2475Xu1 c2475Xu1 = c4755he0.a;
        c2475Xu1.D(c0396Du1);
        I83.g(c2475Xu1, 0, interfaceC0035Ai0);
        I83.f(c2475Xu1, 0, i);
        I83.g(c2475Xu1, 1, c5695l9B);
        if (!(c2475Xu1.g == C2475Xu1.x(c2475Xu1, 1) && c2475Xu1.h == C2475Xu1.x(c2475Xu1, 2))) {
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 1; i2 < i4; i4 = 1) {
                if ((c2475Xu1.g & (i4 << i2)) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0396Du1.b(i2));
                    i3++;
                }
                i2++;
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 2; i5 < i7; i7 = 2) {
                if (((1 << i5) & c2475Xu1.h) != 0) {
                    if (i3 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c0396Du1.c(i5));
                    i6++;
                }
                i5++;
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c0396Du1);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i3);
            sb3.append(" int arguments (");
            NK.i(i6, string, ") and ", " object arguments (", sb3);
            NK.j(sb3, string2, ").");
            throw null;
        }
        C0396Du1 c0396Du2 = C0396Du1.e;
        C2475Xu1 c2475Xu2 = c4755he0.b;
        c2475Xu2.D(c0396Du2);
        I83.f(c2475Xu2, 0, i);
        I83.g(c2475Xu2, 0, c5695l9B);
        if (c2475Xu2.g == C2475Xu1.x(c2475Xu2, 1) && c2475Xu2.h == C2475Xu1.x(c2475Xu2, 1)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 1; i8 < i10; i10 = 1) {
            if ((c2475Xu2.g & (i10 << i8)) != 0) {
                if (i9 > 0) {
                    sb4.append(", ");
                }
                sb4.append(c0396Du2.b(i8));
                i9++;
            }
            i8++;
        }
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        int i11 = 0;
        for (int i12 = 0; i12 < 1; i12++) {
            if (((1 << i12) & c2475Xu2.h) != 0) {
                if (i9 > 0) {
                    sb5.append(", ");
                }
                sb5.append(c0396Du2.c(i12));
                i11++;
            }
        }
        String string4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(c0396Du2);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i9);
        sb6.append(" int arguments (");
        NK.i(i11, string3, ") and ", " object arguments (", sb6);
        NK.j(sb6, string4, ").");
        throw null;
    }

    public final void m0(Object obj) {
        if (this.O) {
            this.H.N(obj);
            return;
        }
        C2404Xc2 c2404Xc2 = this.F;
        boolean z = c2404Xc2.n;
        C6568oQ c6568oQ = this.L;
        int i = 0;
        if (!z) {
            C5695l9 c5695l9A = c2404Xc2.a(c2404Xc2.i);
            C7855tD c7855tD = c6568oQ.b;
            c7855tD.getClass();
            C7502ru1 c7502ru1 = C7502ru1.c;
            C2475Xu1 c2475Xu1 = c7855tD.a;
            c2475Xu1.D(c7502ru1);
            I83.g(c2475Xu1, 0, c5695l9A);
            I83.g(c2475Xu1, 1, obj);
            int i2 = c2475Xu1.g;
            int i3 = c7502ru1.a;
            int iX = C2475Xu1.x(c2475Xu1, i3);
            int i4 = c7502ru1.b;
            if (i2 == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (((1 << i6) & c2475Xu1.g) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c7502ru1.b(i6));
                    i5++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                if (((1 << i8) & c2475Xu1.h) != 0) {
                    if (i5 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c7502ru1.c(i8));
                    i7++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c7502ru1);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i5);
            sb3.append(" int arguments (");
            NK.i(i7, string, ") and ", " object arguments (", sb3);
            NK.j(sb3, string2, ").");
            throw null;
        }
        int iZ = (c2404Xc2.l - AbstractC9264yU0.z(c2404Xc2.i, c2404Xc2.b)) - 1;
        if (c6568oQ.a.F.i - c6568oQ.f >= 0) {
            c6568oQ.h(true);
            C7855tD c7855tD2 = c6568oQ.b;
            C0396Du1 c0396Du1 = C0396Du1.g;
            C2475Xu1 c2475Xu2 = c7855tD2.a;
            c2475Xu2.D(c0396Du1);
            I83.g(c2475Xu2, 0, obj);
            I83.f(c2475Xu2, 0, iZ);
            if (c2475Xu2.g == C2475Xu1.x(c2475Xu2, 1) && c2475Xu2.h == C2475Xu1.x(c2475Xu2, 1)) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < 1; i10++) {
                if (((1 << i10) & c2475Xu2.g) != 0) {
                    if (i9 > 0) {
                        sb4.append(", ");
                    }
                    sb4.append(c0396Du1.b(i10));
                    i9++;
                }
            }
            String string3 = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 1; i12 < i13; i13 = 1) {
                if ((c2475Xu2.h & (i13 << i12)) != 0) {
                    if (i9 > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(c0396Du1.c(i12));
                    i11++;
                }
                i12++;
            }
            String string4 = sb5.toString();
            StringBuilder sb6 = new StringBuilder("Error while pushing ");
            sb6.append(c0396Du1);
            sb6.append(". Not all arguments were provided. Missing ");
            sb6.append(i9);
            sb6.append(" int arguments (");
            NK.i(i11, string3, ") and ", " object arguments (", sb6);
            NK.j(sb6, string4, ").");
            throw null;
        }
        C2404Xc2 c2404Xc3 = this.F;
        C5695l9 c5695l9A2 = c2404Xc3.a(c2404Xc3.i);
        C7855tD c7855tD3 = c6568oQ.b;
        C0396Du1 c0396Du2 = C0396Du1.f;
        C2475Xu1 c2475Xu3 = c7855tD3.a;
        c2475Xu3.D(c0396Du2);
        I83.g(c2475Xu3, 0, obj);
        I83.g(c2475Xu3, 1, c5695l9A2);
        I83.f(c2475Xu3, 0, iZ);
        if (c2475Xu3.g == C2475Xu1.x(c2475Xu3, 1) && c2475Xu3.h == C2475Xu1.x(c2475Xu3, 2)) {
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        for (int i14 = 0; i14 < 1; i14++) {
            if (((1 << i14) & c2475Xu3.g) != 0) {
                if (i > 0) {
                    sb7.append(", ");
                }
                sb7.append(c0396Du2.b(i14));
                i++;
            }
        }
        String string5 = sb7.toString();
        StringBuilder sb8 = new StringBuilder();
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 2; i16 < i17; i17 = 2) {
            if (((1 << i16) & c2475Xu3.h) != 0) {
                if (i > 0) {
                    sb8.append(", ");
                }
                sb8.append(c0396Du2.c(i16));
                i15++;
            }
            i16++;
        }
        String string6 = sb8.toString();
        StringBuilder sb9 = new StringBuilder("Error while pushing ");
        sb9.append(c0396Du2);
        sb9.append(". Not all arguments were provided. Missing ");
        sb9.append(i);
        sb9.append(" int arguments (");
        NK.i(i15, string5, ") and ", " object arguments (", sb9);
        NK.j(sb9, string6, ").");
        throw null;
    }

    public final AB1 n() {
        AB1 ab1;
        AB1 ab2;
        Object obj;
        Object obj2;
        AB1 ab3 = this.J;
        if (ab3 != null) {
            return ab3;
        }
        int iY = this.F.i;
        boolean z = this.O;
        C1431Nt1 c1431Nt1 = AbstractC5255jW2.c;
        if (z && this.I) {
            int iZ = this.H.v;
            while (iZ > 0) {
                C2878ad2 c2878ad2 = this.H;
                if (c2878ad2.b[c2878ad2.p(iZ) * 5] == 202) {
                    C2878ad2 c2878ad3 = this.H;
                    int iP = c2878ad3.p(iZ);
                    if (AbstractC9264yU0.u(iP, c2878ad3.b)) {
                        Object[] objArr = c2878ad3.c;
                        int[] iArr = c2878ad3.b;
                        int i = iP * 5;
                        obj = objArr[AbstractC9264yU0.C(iArr[i + 1] >> 30) + iArr[i + 4]];
                    } else {
                        obj = null;
                    }
                    if (AbstractC2894ag3.b(obj, c1431Nt1)) {
                        C2878ad2 c2878ad4 = this.H;
                        int iP2 = c2878ad4.p(iZ);
                        if (AbstractC9264yU0.t(iP2, c2878ad4.b)) {
                            Object[] objArr2 = c2878ad4.c;
                            int[] iArr2 = c2878ad4.b;
                            obj2 = objArr2[AbstractC9264yU0.C(iArr2[(iP2 * 5) + 1] >> 29) + c2878ad4.f(iP2, iArr2)];
                        } else {
                            obj2 = C6300nQ.a;
                        }
                        AB1 ab4 = (AB1) obj2;
                        this.J = ab4;
                        return ab4;
                    }
                }
                C2878ad2 c2878ad5 = this.H;
                iZ = c2878ad5.z(iZ, c2878ad5.b);
            }
        }
        if (this.F.c > 0) {
            while (iY > 0) {
                C2404Xc2 c2404Xc2 = this.F;
                int[] iArr3 = c2404Xc2.b;
                if (iArr3[iY * 5] == 202 && AbstractC2894ag3.b(c2404Xc2.j(iY, iArr3), c1431Nt1)) {
                    LW1 lw1 = this.u;
                    if (lw1 == null || (ab2 = (AB1) ((SparseArray) lw1.P).get(iY)) == null) {
                        C2404Xc2 c2404Xc3 = this.F;
                        ab1 = (AB1) c2404Xc3.b(iY, c2404Xc3.b);
                    } else {
                        ab1 = ab2;
                    }
                    this.J = ab1;
                    return ab1;
                }
                iY = AbstractC9264yU0.y(iY, this.F.b);
            }
        }
        AB1 ab5 = this.t;
        this.J = ab5;
        return ab5;
    }

    public final int n0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.n;
            return (iArr == null || (i2 = iArr[i]) < 0) ? AbstractC9264yU0.x(i, this.F.b) : i2;
        }
        C1287Mj1 c1287Mj1 = this.o;
        if (c1287Mj1 == null || c1287Mj1.c(i) < 0) {
            return 0;
        }
        return c1287Mj1.d(i);
    }

    public final void o(boolean z) {
        if (!(this.k == 0)) {
            AbstractC5255jW2.c("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.O) {
            return;
        }
        if (!z) {
            U();
            return;
        }
        C2404Xc2 c2404Xc2 = this.F;
        int i = c2404Xc2.g;
        int i2 = c2404Xc2.h;
        C6568oQ c6568oQ = this.L;
        c6568oQ.getClass();
        c6568oQ.h(false);
        C7855tD c7855tD = c6568oQ.b;
        c7855tD.getClass();
        c7855tD.a.C(C8574vu1.c);
        AbstractC5255jW2.a(this.r, i, i2);
        this.F.m();
    }

    public final void o0() {
        if (!this.q) {
            AbstractC5255jW2.c("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (!(!this.O)) {
            AbstractC5255jW2.c("useNode() called while inserting");
            throw null;
        }
        C2404Xc2 c2404Xc2 = this.F;
        Object objI = c2404Xc2.i(c2404Xc2.i);
        C6568oQ c6568oQ = this.L;
        c6568oQ.g();
        c6568oQ.h.a.add(objI);
        if (this.x && (objI instanceof InterfaceC2820aQ)) {
            c6568oQ.f();
            C7855tD c7855tD = c6568oQ.b;
            c7855tD.getClass();
            if (objI instanceof InterfaceC2820aQ) {
                c7855tD.a.C(C2267Vu1.c);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[Catch: all -> 0x0081, LOOP:0: B:9:0x0030->B:29:0x0094, LOOP_END, TryCatch #0 {all -> 0x0081, blocks: (B:5:0x0010, B:9:0x0030, B:11:0x0043, B:13:0x004f, B:15:0x0059, B:17:0x006d, B:20:0x0078, B:25:0x0088, B:29:0x0094, B:30:0x009a, B:53:0x0112, B:58:0x012d, B:59:0x013f, B:31:0x00a5, B:34:0x00b0, B:37:0x00b8, B:51:0x0107, B:56:0x0125, B:57:0x012c), top: B:64:0x0010, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x009a A[EDGE_INSN: B:68:0x009a->B:30:0x009a BREAK  A[LOOP:0: B:9:0x0030->B:29:0x0094], SYNTHETIC] */
    public final void p(RF0 rf0, JN jn) {
        int i;
        if (!(!this.E)) {
            AbstractC5255jW2.c("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.A = AbstractC0757Hg2.k().d();
            this.u = null;
            C4249fk1 c4249fk1 = (C4249fk1) rf0.P;
            Object[] objArr = c4249fk1.b;
            Object[] objArr2 = c4249fk1.c;
            long[] jArr = c4249fk1.a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.r;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j & 255) < 128) {
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                Object obj2 = objArr2[i6];
                                C5695l9 c5695l9 = ((BO1) obj).c;
                                if (c5695l9 != null) {
                                    int i7 = c5695l9.a;
                                    BO1 bo1 = (BO1) obj;
                                    if (obj2 == H53.X) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new BD0(bo1, i7, obj2));
                                }
                                i = 8;
                            } else {
                                i = i3;
                            }
                            j >>= i;
                            i5++;
                            i3 = i;
                        }
                        if (i4 != i3) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            AbstractC7891tM.t(arrayList, AbstractC5255jW2.f);
            this.j = 0;
            this.E = true;
            try {
                g0();
                Object objI = I();
                if (objI != jn && jn != null) {
                    m0(jn);
                }
                C7371rQ c7371rQ = this.C;
                C8266uk1 c8266uk1C = T03.c();
                try {
                    c8266uk1C.c(c7371rQ);
                    C1431Nt1 c1431Nt1 = AbstractC5255jW2.a;
                    if (jn != null) {
                        Y(200, c1431Nt1);
                        ZF2.d(2, jn);
                        jn.j(this, 1);
                        r(false);
                    } else if (!this.v || objI == null || objI.equals(C6300nQ.a)) {
                        T();
                    } else {
                        Y(200, c1431Nt1);
                        ZF2.d(2, objI);
                        InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) objI;
                        ZF2.d(2, interfaceC0555Fi0);
                        interfaceC0555Fi0.j(this, 1);
                        r(false);
                    }
                    c8266uk1C.o(c8266uk1C.Q - 1);
                    x();
                    this.E = false;
                    arrayList.clear();
                    AbstractC5255jW2.l(this.H.w);
                    z();
                    Trace.endSection();
                } catch (Throwable th) {
                    c8266uk1C.o(c8266uk1C.Q - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.E = false;
                arrayList.clear();
                a();
                AbstractC5255jW2.l(this.H.w);
                z();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void p0() {
        if (!this.q) {
            return;
        }
        AbstractC5255jW2.c("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final void q(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        q(AbstractC9264yU0.y(i, this.F.b), i2);
        if (AbstractC9264yU0.v(i, this.F.b)) {
            Object objI = this.F.i(i);
            C6568oQ c6568oQ = this.L;
            c6568oQ.g();
            c6568oQ.h.a.add(objI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:238:0x05de  */
    /* JADX WARN: Code duplicated, block: B:240:0x05e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:246:0x0605  */
    /* JADX WARN: Code duplicated, block: B:248:0x0611 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0613  */
    /* JADX WARN: Code duplicated, block: B:290:0x0726  */
    /* JADX WARN: Code duplicated, block: B:362:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:434:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x061f A[SYNTHETIC] */
    public final void r(boolean z) {
        int iHashCode;
        C0251Ck0 c0251Ck0;
        ArrayList arrayList;
        C6568oQ c6568oQ;
        C7639sQ c7639sQ;
        String str;
        int i;
        C0500Eu1 c0500Eu1;
        C2475Xu1 c2475Xu1;
        int i2;
        int i3;
        int iX;
        int i4;
        StringBuilder sb;
        int i5;
        int i6;
        StringBuilder sb2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        C0251Ck0 c0251Ck1;
        NF0 nf0;
        LinkedHashSet linkedHashSet;
        C4904iB1 c4904iB1;
        ArrayList arrayList2;
        C6568oQ c6568oQ2;
        List list;
        ArrayList arrayList3;
        int i12;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        Object obj;
        Object obj2;
        int iHashCode2;
        C7639sQ c7639sQ2 = this;
        C0251Ck0 c0251Ck2 = c7639sQ2.m;
        int i13 = c0251Ck2.a[c0251Ck2.b - 2] - 1;
        boolean z2 = c7639sQ2.O;
        C6536oI c6536oI = C6300nQ.a;
        if (z2) {
            C2878ad2 c2878ad2 = c7639sQ2.H;
            int i14 = c2878ad2.v;
            int i15 = c2878ad2.b[c2878ad2.p(i14) * 5];
            C2878ad2 c2878ad3 = c7639sQ2.H;
            int iP = c2878ad3.p(i14);
            if (AbstractC9264yU0.u(iP, c2878ad3.b)) {
                Object[] objArr5 = c2878ad3.c;
                int[] iArr = c2878ad3.b;
                int i16 = iP * 5;
                obj = objArr5[AbstractC9264yU0.C(iArr[i16 + 1] >> 30) + iArr[i16 + 4]];
            } else {
                obj = null;
            }
            C2878ad2 c2878ad4 = c7639sQ2.H;
            int iP2 = c2878ad4.p(i14);
            if (AbstractC9264yU0.t(iP2, c2878ad4.b)) {
                Object[] objArr6 = c2878ad4.c;
                int[] iArr2 = c2878ad4.b;
                obj2 = objArr6[AbstractC9264yU0.C(iArr2[(iP2 * 5) + 1] >> 29) + c2878ad4.f(iP2, iArr2)];
            } else {
                obj2 = c6536oI;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(c7639sQ2.P, 3);
            } else if (obj2 == null || i15 != 207 || obj2.equals(c6536oI)) {
                iHashCode2 = Integer.rotateRight(i13 ^ c7639sQ2.P, 3) ^ Integer.hashCode(i15);
            } else {
                c7639sQ2.P = Integer.rotateRight(Integer.rotateRight(i13 ^ c7639sQ2.P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            c7639sQ2.P = Integer.rotateRight(iHashCode2, 3);
        } else {
            C2404Xc2 c2404Xc2 = c7639sQ2.F;
            int i17 = c2404Xc2.i;
            int[] iArr3 = c2404Xc2.b;
            int i18 = iArr3[i17 * 5];
            Object objJ = c2404Xc2.j(i17, iArr3);
            C2404Xc2 c2404Xc3 = c7639sQ2.F;
            Object objB = c2404Xc3.b(i17, c2404Xc3.b);
            if (objJ != null) {
                iHashCode = Integer.hashCode(objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateRight(c7639sQ2.P, 3);
            } else if (objB == null || i18 != 207 || objB.equals(c6536oI)) {
                iHashCode = Integer.rotateRight(i13 ^ c7639sQ2.P, 3) ^ Integer.hashCode(i18);
            } else {
                c7639sQ2.P = Integer.rotateRight(Integer.rotateRight(i13 ^ c7639sQ2.P, 3) ^ Integer.hashCode(objB.hashCode()), 3);
            }
            c7639sQ2.P = Integer.rotateRight(iHashCode, 3);
        }
        int i19 = c7639sQ2.k;
        C4904iB1 c4904iB2 = c7639sQ2.i;
        ArrayList arrayList4 = c7639sQ2.r;
        C6568oQ c6568oQ3 = c7639sQ2.L;
        if (c4904iB2 != null) {
            List list2 = c4904iB2.a;
            if (list2.size() > 0) {
                ArrayList arrayList5 = c4904iB2.d;
                HashSet hashSet = new HashSet(arrayList5.size());
                int size = arrayList5.size();
                for (int i20 = 0; i20 < size; i20++) {
                    hashSet.add(arrayList5.get(i20));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList5.size();
                int size3 = list2.size();
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i23 < size3) {
                    NF0 nf1 = (NF0) list2.get(i23);
                    boolean zContains = hashSet.contains(nf1);
                    hashSet = hashSet;
                    C1495Oj1 c1495Oj1 = c4904iB2.e;
                    size3 = size3;
                    int i24 = c4904iB2.b;
                    if (zContains) {
                        c0251Ck1 = c0251Ck2;
                        if (!linkedHashSet2.contains(nf1)) {
                            if (i22 < size2) {
                                NF0 nf2 = (NF0) arrayList5.get(i22);
                                if (nf2 != nf1) {
                                    C3190bn0 c3190bn0 = (C3190bn0) c1495Oj1.f(nf2.c);
                                    int i25 = c3190bn0 != null ? c3190bn0.b : -1;
                                    linkedHashSet2.add(nf2);
                                    if (i25 != i21) {
                                        linkedHashSet = linkedHashSet2;
                                        C3190bn0 c3190bn1 = (C3190bn0) c1495Oj1.f(nf2.c);
                                        int i26 = c3190bn1 != null ? c3190bn1.c : nf2.d;
                                        c4904iB1 = c4904iB2;
                                        int i27 = i25 + i24;
                                        int i28 = i24 + i21;
                                        if (i26 > 0) {
                                            arrayList3 = arrayList5;
                                            int i29 = c6568oQ3.l;
                                            if (i29 > 0) {
                                                i12 = size2;
                                                arrayList2 = arrayList4;
                                                if (c6568oQ3.j == i27 - i29 && c6568oQ3.k == i28 - i29) {
                                                    c6568oQ3.l = i29 + i26;
                                                }
                                            } else {
                                                arrayList2 = arrayList4;
                                                i12 = size2;
                                            }
                                            c6568oQ3.g();
                                            c6568oQ3.j = i27;
                                            c6568oQ3.k = i28;
                                            c6568oQ3.l = i26;
                                        } else {
                                            arrayList2 = arrayList4;
                                            arrayList3 = arrayList5;
                                            i12 = size2;
                                            c6568oQ3.getClass();
                                        }
                                        char c = 7;
                                        if (i25 <= i21) {
                                            nf0 = nf2;
                                            c6568oQ2 = c6568oQ3;
                                            list = list2;
                                            if (i21 > i25) {
                                                Object[] objArr7 = c1495Oj1.c;
                                                long[] jArr5 = c1495Oj1.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i30 = 0;
                                                    while (true) {
                                                        long j = jArr5[i30];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i31 = 8 - ((~(i30 - length)) >>> 31);
                                                            int i32 = 0;
                                                            while (i32 < i31) {
                                                                if ((j & 255) < 128) {
                                                                    C3190bn0 c3190bn2 = (C3190bn0) objArr7[(i30 << 3) + i32];
                                                                    objArr2 = objArr7;
                                                                    int i33 = c3190bn2.b;
                                                                    jArr2 = jArr5;
                                                                    if (i25 <= i33 && i33 < i25 + i26) {
                                                                        c3190bn2.b = (i33 - i25) + i21;
                                                                    } else if (i25 + 1 <= i33 && i33 < i21) {
                                                                        c3190bn2.b = i33 - i26;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr7;
                                                                    jArr2 = jArr5;
                                                                }
                                                                j >>= 8;
                                                                i32++;
                                                                objArr7 = objArr2;
                                                                jArr5 = jArr2;
                                                            }
                                                            objArr = objArr7;
                                                            jArr = jArr5;
                                                            if (i31 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr7;
                                                            jArr = jArr5;
                                                        }
                                                        if (i30 == length) {
                                                            break;
                                                        }
                                                        i30++;
                                                        objArr7 = objArr;
                                                        jArr5 = jArr;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr8 = c1495Oj1.c;
                                            long[] jArr6 = c1495Oj1.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                c6568oQ2 = c6568oQ3;
                                                list = list2;
                                                int i34 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i34];
                                                    nf0 = nf2;
                                                    if ((((~j2) << c) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i35 = 8 - ((~(i34 - length2)) >>> 31);
                                                        int i36 = 0;
                                                        while (i36 < i35) {
                                                            if ((j2 & 255) < 128) {
                                                                C3190bn0 c3190bn3 = (C3190bn0) objArr8[(i34 << 3) + i36];
                                                                objArr4 = objArr8;
                                                                int i37 = c3190bn3.b;
                                                                jArr4 = jArr6;
                                                                if (i25 <= i37 && i37 < i25 + i26) {
                                                                    c3190bn3.b = (i37 - i25) + i21;
                                                                } else if (i21 <= i37 && i37 < i25) {
                                                                    c3190bn3.b = i37 + i26;
                                                                }
                                                            } else {
                                                                objArr4 = objArr8;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i36++;
                                                            objArr8 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr8;
                                                        jArr3 = jArr6;
                                                        if (i35 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr8;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i34 == length2) {
                                                        break;
                                                    }
                                                    i34++;
                                                    nf2 = nf0;
                                                    objArr8 = objArr3;
                                                    jArr6 = jArr3;
                                                    c = 7;
                                                }
                                            } else {
                                                nf0 = nf2;
                                                c6568oQ2 = c6568oQ3;
                                                list = list2;
                                            }
                                        }
                                    } else {
                                        nf0 = nf2;
                                        linkedHashSet = linkedHashSet2;
                                        c4904iB1 = c4904iB2;
                                        arrayList2 = arrayList4;
                                        c6568oQ2 = c6568oQ3;
                                        list = list2;
                                        arrayList3 = arrayList5;
                                        i12 = size2;
                                    }
                                } else {
                                    nf0 = nf2;
                                    linkedHashSet = linkedHashSet2;
                                    c4904iB1 = c4904iB2;
                                    arrayList2 = arrayList4;
                                    c6568oQ2 = c6568oQ3;
                                    list = list2;
                                    arrayList3 = arrayList5;
                                    i12 = size2;
                                    i23++;
                                }
                                i22++;
                                NF0 nf3 = nf0;
                                C3190bn0 c3190bn4 = (C3190bn0) c1495Oj1.f(nf3.c);
                                i21 += c3190bn4 != null ? c3190bn4.c : nf3.d;
                                c7639sQ2 = this;
                                c0251Ck2 = c0251Ck1;
                                linkedHashSet2 = linkedHashSet;
                                c4904iB2 = c4904iB1;
                                arrayList5 = arrayList3;
                                size2 = i12;
                                arrayList4 = arrayList2;
                                c6568oQ3 = c6568oQ2;
                                list2 = list;
                            } else {
                                c7639sQ2 = this;
                                c0251Ck2 = c0251Ck1;
                            }
                        }
                    } else {
                        c0251Ck1 = c0251Ck2;
                        C3190bn0 c3190bn5 = (C3190bn0) c1495Oj1.f(nf1.c);
                        c6568oQ3.i((c3190bn5 != null ? c3190bn5.b : -1) + i24, nf1.d);
                        int i38 = nf1.c;
                        c4904iB2.a(i38, 0);
                        c6568oQ3.f = (i38 - c6568oQ3.a.F.g) + c6568oQ3.f;
                        c7639sQ2.F.k(i38);
                        N();
                        c7639sQ2.F.l();
                        AbstractC5255jW2.a(arrayList4, i38, AbstractC9264yU0.s(i38, c7639sQ2.F.b) + i38);
                    }
                    i23++;
                    c0251Ck2 = c0251Ck1;
                }
                c0251Ck0 = c0251Ck2;
                arrayList = arrayList4;
                C6568oQ c6568oQ4 = c6568oQ3;
                c6568oQ4.g();
                if (list2.size() > 0) {
                    c7639sQ2 = this;
                    C2404Xc2 c2404Xc4 = c7639sQ2.F;
                    c6568oQ = c6568oQ4;
                    c6568oQ.f = (c2404Xc4.h - c6568oQ.a.F.g) + c6568oQ.f;
                    c2404Xc4.m();
                } else {
                    c7639sQ2 = this;
                    c6568oQ = c6568oQ4;
                }
            } else {
                c0251Ck0 = c0251Ck2;
                arrayList = arrayList4;
                c6568oQ = c6568oQ3;
            }
        } else {
            c0251Ck0 = c0251Ck2;
            arrayList = arrayList4;
            c6568oQ = c6568oQ3;
        }
        int i39 = c7639sQ2.j;
        while (true) {
            C2404Xc2 c2404Xc5 = c7639sQ2.F;
            if (c2404Xc5.k > 0 || (i11 = c2404Xc5.g) == c2404Xc5.h) {
                break;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            N();
            c6568oQ.i(i39, c7639sQ3.F.l());
            ArrayList arrayList6 = arrayList;
            AbstractC5255jW2.a(arrayList6, i11, c7639sQ3.F.g);
            arrayList = arrayList6;
            c7639sQ2 = c7639sQ3;
        }
        boolean z3 = c7639sQ2.O;
        String str2 = ").";
        if (z3) {
            if (z) {
                C4755he0 c4755he0 = c7639sQ2.N;
                C2475Xu1 c2475Xu2 = c4755he0.b;
                if (!c2475Xu2.B()) {
                    AbstractC5255jW2.c("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw null;
                }
                if (c2475Xu2.A()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                AbstractC2371Wu1[] abstractC2371Wu1Arr = c2475Xu2.a;
                int i40 = c2475Xu2.b - 1;
                c2475Xu2.b = i40;
                AbstractC2371Wu1 abstractC2371Wu1 = abstractC2371Wu1Arr[i40];
                abstractC2371Wu1Arr[i40] = null;
                C2475Xu1 c2475Xu3 = c4755he0.a;
                c2475Xu3.D(abstractC2371Wu1);
                int i41 = c2475Xu2.f;
                int i42 = c2475Xu3.f;
                int i43 = 0;
                while (true) {
                    i9 = abstractC2371Wu1.b;
                    if (i43 >= i9) {
                        break;
                    }
                    i42--;
                    i41--;
                    Object[] objArr9 = c2475Xu3.e;
                    String str3 = str2;
                    Object[] objArr10 = c2475Xu2.e;
                    objArr9[i42] = objArr10[i41];
                    objArr10[i41] = null;
                    i43++;
                    str2 = str3;
                }
                str = str2;
                int i44 = c2475Xu2.d;
                int i45 = c2475Xu3.d;
                int i46 = 0;
                while (true) {
                    i10 = abstractC2371Wu1.a;
                    if (i46 >= i10) {
                        break;
                    }
                    i45--;
                    i44--;
                    int[] iArr4 = c2475Xu3.c;
                    C2475Xu1 c2475Xu4 = c2475Xu3;
                    int[] iArr5 = c2475Xu2.c;
                    iArr4[i45] = iArr5[i44];
                    iArr5[i44] = 0;
                    i46++;
                    c2475Xu3 = c2475Xu4;
                }
                c2475Xu2.f -= i9;
                c2475Xu2.d -= i10;
                i19 = 1;
            } else {
                str = ").";
            }
            C2404Xc2 c2404Xc6 = c7639sQ2.F;
            int i47 = c2404Xc6.k;
            if (i47 <= 0) {
                Se3.d("Unbalanced begin/end empty");
                throw null;
            }
            c2404Xc6.k = i47 - 1;
            C2878ad2 c2878ad5 = c7639sQ2.H;
            int i48 = c2878ad5.v;
            c2878ad5.i();
            if (c7639sQ2.F.k > 0) {
                c7639sQ = c7639sQ2;
            } else {
                int i49 = (-2) - i48;
                c7639sQ2.H.j();
                c7639sQ2.H.e(true);
                C5695l9 c5695l9 = c7639sQ2.M;
                if (c7639sQ2.N.a.A()) {
                    C2508Yc2 c2508Yc2 = c7639sQ2.G;
                    c6568oQ.f();
                    c6568oQ.h(false);
                    C2404Xc2 c2404Xc7 = c6568oQ.a.F;
                    if (c2404Xc7.c > 0) {
                        int i50 = c2404Xc7.i;
                        C0251Ck0 c0251Ck3 = c6568oQ.d;
                        int i51 = c0251Ck3.b;
                        i = i19;
                        if ((i51 > 0 ? c0251Ck3.a[i51 - 1] : -2) != i50) {
                            if (!c6568oQ.c && c6568oQ.e) {
                                c6568oQ.h(false);
                                C7855tD c7855tD = c6568oQ.b;
                                c7855tD.getClass();
                                c7855tD.a.C(C0292Cu1.c);
                                c6568oQ.c = true;
                            }
                            if (i50 > 0) {
                                C5695l9 c5695l9A = c2404Xc7.a(i50);
                                c0251Ck3.b(i50);
                                c6568oQ.h(false);
                                C7855tD c7855tD2 = c6568oQ.b;
                                c7855tD2.getClass();
                                C0188Bu1 c0188Bu1 = C0188Bu1.c;
                                C2475Xu1 c2475Xu5 = c7855tD2.a;
                                c2475Xu5.D(c0188Bu1);
                                I83.g(c2475Xu5, 0, c5695l9A);
                                int i52 = c2475Xu5.g;
                                int i53 = c0188Bu1.a;
                                int iX2 = C2475Xu1.x(c2475Xu5, i53);
                                int i54 = c0188Bu1.b;
                                if (i52 != iX2 || c2475Xu5.h != C2475Xu1.x(c2475Xu5, i54)) {
                                    int i55 = 1;
                                    StringBuilder sb3 = new StringBuilder();
                                    int i56 = 0;
                                    int i57 = 0;
                                    while (i56 < i53) {
                                        if ((c2475Xu5.g & (i55 << i56)) != 0) {
                                            if (i57 > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(c0188Bu1.b(i56));
                                            i57++;
                                        }
                                        i56++;
                                        i55 = 1;
                                    }
                                    String string = sb3.toString();
                                    StringBuilder sb4 = new StringBuilder();
                                    int i58 = 0;
                                    for (int i59 = 0; i59 < i54; i59++) {
                                        if (((1 << i59) & c2475Xu5.h) != 0) {
                                            if (i57 > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(c0188Bu1.c(i59));
                                            i58++;
                                        }
                                    }
                                    String string2 = sb4.toString();
                                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                                    sb5.append(c0188Bu1);
                                    sb5.append(". Not all arguments were provided. Missing ");
                                    sb5.append(i57);
                                    sb5.append(" int arguments (");
                                    NK.i(i58, string, ") and ", " object arguments (", sb5);
                                    NK.j(sb5, string2, str);
                                    throw null;
                                }
                                c6568oQ.c = true;
                            }
                        }
                        String str4 = str;
                        c6568oQ.g();
                        C7855tD c7855tD3 = c6568oQ.b;
                        c7855tD3.getClass();
                        c0500Eu1 = C0500Eu1.c;
                        c2475Xu1 = c7855tD3.a;
                        c2475Xu1.D(c0500Eu1);
                        I83.g(c2475Xu1, 0, c5695l9);
                        I83.g(c2475Xu1, 1, c2508Yc2);
                        i2 = c2475Xu1.g;
                        i3 = c0500Eu1.a;
                        iX = C2475Xu1.x(c2475Xu1, i3);
                        i4 = c0500Eu1.b;
                        if (i2 == iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i4)) {
                            sb = new StringBuilder();
                            i6 = 0;
                            for (i5 = 0; i5 < i3; i5++) {
                                if (((1 << i5) & c2475Xu1.g) == 0) {
                                    if (i6 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(c0500Eu1.b(i5));
                                    i6++;
                                }
                            }
                            String string3 = sb.toString();
                            sb2 = new StringBuilder();
                            i7 = 0;
                            i8 = 0;
                            while (i7 < i4) {
                                int i60 = i4;
                                if (((1 << i7) & c2475Xu1.h) == 0) {
                                    if (i6 > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(c0500Eu1.c(i7));
                                    i8++;
                                }
                                i7++;
                                i4 = i60;
                            }
                            String string4 = sb2.toString();
                            StringBuilder sb6 = new StringBuilder("Error while pushing ");
                            sb6.append(c0500Eu1);
                            sb6.append(". Not all arguments were provided. Missing ");
                            sb6.append(i6);
                            sb6.append(" int arguments (");
                            NK.i(i8, string3, ") and ", " object arguments (", sb6);
                            NK.j(sb6, string4, str4);
                            throw null;
                        }
                        c7639sQ = c7639sQ2;
                    } else {
                        i = i19;
                    }
                    String str5 = str;
                    c6568oQ.g();
                    C7855tD c7855tD4 = c6568oQ.b;
                    c7855tD4.getClass();
                    c0500Eu1 = C0500Eu1.c;
                    c2475Xu1 = c7855tD4.a;
                    c2475Xu1.D(c0500Eu1);
                    I83.g(c2475Xu1, 0, c5695l9);
                    I83.g(c2475Xu1, 1, c2508Yc2);
                    i2 = c2475Xu1.g;
                    i3 = c0500Eu1.a;
                    iX = C2475Xu1.x(c2475Xu1, i3);
                    i4 = c0500Eu1.b;
                    if (i2 == iX) {
                    }
                    sb = new StringBuilder();
                    i6 = 0;
                    while (i5 < i3) {
                        if (((1 << i5) & c2475Xu1.g) == 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0500Eu1.b(i5));
                            i6++;
                        }
                    }
                    String string5 = sb.toString();
                    sb2 = new StringBuilder();
                    i7 = 0;
                    i8 = 0;
                    while (i7 < i4) {
                        int i61 = i4;
                        if (((1 << i7) & c2475Xu1.h) == 0) {
                            if (i6 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c0500Eu1.c(i7));
                            i8++;
                        }
                        i7++;
                        i4 = i61;
                    }
                    String string6 = sb2.toString();
                    StringBuilder sb7 = new StringBuilder("Error while pushing ");
                    sb7.append(c0500Eu1);
                    sb7.append(". Not all arguments were provided. Missing ");
                    sb7.append(i6);
                    sb7.append(" int arguments (");
                    NK.i(i8, string5, ") and ", " object arguments (", sb7);
                    NK.j(sb7, string6, str5);
                    throw null;
                }
                i = i19;
                i49 = i49;
                String str6 = str;
                C2508Yc2 c2508Yc3 = c7639sQ2.G;
                C4755he0 c4755he1 = c7639sQ2.N;
                c6568oQ.f();
                c6568oQ.h(false);
                C2404Xc2 c2404Xc8 = c6568oQ.a.F;
                if (c2404Xc8.c > 0) {
                    int i62 = c2404Xc8.i;
                    C0251Ck0 c0251Ck4 = c6568oQ.d;
                    int i63 = c0251Ck4.b;
                    if ((i63 > 0 ? c0251Ck4.a[i63 - 1] : -2) != i62) {
                        if (!c6568oQ.c && c6568oQ.e) {
                            c6568oQ.h(false);
                            C7855tD c7855tD5 = c6568oQ.b;
                            c7855tD5.getClass();
                            c7855tD5.a.C(C0292Cu1.c);
                            c6568oQ.c = true;
                        }
                        if (i62 > 0) {
                            C5695l9 c5695l9A2 = c2404Xc8.a(i62);
                            c0251Ck4.b(i62);
                            c6568oQ.h(false);
                            C7855tD c7855tD6 = c6568oQ.b;
                            c7855tD6.getClass();
                            C0188Bu1 c0188Bu2 = C0188Bu1.c;
                            C2475Xu1 c2475Xu6 = c7855tD6.a;
                            c2475Xu6.D(c0188Bu2);
                            I83.g(c2475Xu6, 0, c5695l9A2);
                            int i64 = c2475Xu6.g;
                            int i65 = c0188Bu2.a;
                            int iX3 = C2475Xu1.x(c2475Xu6, i65);
                            int i66 = c0188Bu2.b;
                            if (i64 != iX3 || c2475Xu6.h != C2475Xu1.x(c2475Xu6, i66)) {
                                int i67 = 1;
                                StringBuilder sb8 = new StringBuilder();
                                int i68 = 0;
                                int i69 = 0;
                                while (i68 < i65) {
                                    if ((c2475Xu6.g & (i67 << i68)) != 0) {
                                        if (i69 > 0) {
                                            sb8.append(", ");
                                        }
                                        sb8.append(c0188Bu2.b(i68));
                                        i69++;
                                    }
                                    i68++;
                                    i67 = 1;
                                }
                                String string7 = sb8.toString();
                                StringBuilder sb9 = new StringBuilder();
                                int i70 = 0;
                                for (int i71 = 0; i71 < i66; i71++) {
                                    if (((1 << i71) & c2475Xu6.h) != 0) {
                                        if (i69 > 0) {
                                            sb9.append(", ");
                                        }
                                        sb9.append(c0188Bu2.c(i71));
                                        i70++;
                                    }
                                }
                                String string8 = sb9.toString();
                                StringBuilder sb10 = new StringBuilder("Error while pushing ");
                                sb10.append(c0188Bu2);
                                sb10.append(". Not all arguments were provided. Missing ");
                                sb10.append(i69);
                                sb10.append(" int arguments (");
                                NK.i(i70, string7, ") and ", " object arguments (", sb10);
                                NK.j(sb10, string8, str6);
                                throw null;
                            }
                            c6568oQ.c = true;
                        }
                    }
                }
                c6568oQ.g();
                C7855tD c7855tD7 = c6568oQ.b;
                c7855tD7.getClass();
                C0604Fu1 c0604Fu1 = C0604Fu1.c;
                C2475Xu1 c2475Xu7 = c7855tD7.a;
                c2475Xu7.D(c0604Fu1);
                I83.g(c2475Xu7, 0, c5695l9);
                I83.g(c2475Xu7, 1, c2508Yc3);
                I83.g(c2475Xu7, 2, c4755he1);
                int i72 = c2475Xu7.g;
                int i73 = c0604Fu1.a;
                int iX4 = C2475Xu1.x(c2475Xu7, i73);
                int i74 = c0604Fu1.b;
                if (i72 != iX4 || c2475Xu7.h != C2475Xu1.x(c2475Xu7, i74)) {
                    StringBuilder sb11 = new StringBuilder();
                    int i75 = 0;
                    for (int i76 = 0; i76 < i73; i76++) {
                        if (((1 << i76) & c2475Xu7.g) != 0) {
                            if (i75 > 0) {
                                sb11.append(", ");
                            }
                            sb11.append(c0604Fu1.b(i76));
                            i75++;
                        }
                    }
                    String string9 = sb11.toString();
                    StringBuilder sb12 = new StringBuilder();
                    int i77 = 0;
                    int i78 = 0;
                    while (i77 < i74) {
                        int i79 = i74;
                        if (((1 << i77) & c2475Xu7.h) != 0) {
                            if (i75 > 0) {
                                sb12.append(", ");
                            }
                            sb12.append(c0604Fu1.c(i77));
                            i78++;
                        }
                        i77++;
                        i74 = i79;
                    }
                    String string10 = sb12.toString();
                    StringBuilder sb13 = new StringBuilder("Error while pushing ");
                    sb13.append(c0604Fu1);
                    sb13.append(". Not all arguments were provided. Missing ");
                    sb13.append(i75);
                    sb13.append(" int arguments (");
                    NK.i(i78, string9, ") and ", " object arguments (", sb13);
                    NK.j(sb13, string10, str6);
                    throw null;
                }
                c7639sQ = this;
                c7639sQ.N = new C4755he0();
                c7639sQ.O = false;
                if (c7639sQ.c.P == 0) {
                    i19 = i;
                } else {
                    int i80 = i49;
                    c7639sQ.i0(i80, 0);
                    i19 = i;
                    c7639sQ.j0(i80, i19);
                }
            }
        } else {
            c7639sQ = c7639sQ2;
            z3 = z3;
            if (z) {
                c6568oQ.e();
            }
            C2404Xc2 c2404Xc9 = c7639sQ.F;
            int i81 = c2404Xc9.m - c2404Xc9.l;
            if (i81 <= 0) {
                i19 = i19;
            } else if (i81 > 0) {
                c6568oQ.h(false);
                C2404Xc2 c2404Xc10 = c6568oQ.a.F;
                if (c2404Xc10.c > 0) {
                    int i82 = c2404Xc10.i;
                    C0251Ck0 c0251Ck5 = c6568oQ.d;
                    int i83 = c0251Ck5.b;
                    if ((i83 > 0 ? c0251Ck5.a[i83 - 1] : -2) != i82) {
                        if (!c6568oQ.c && c6568oQ.e) {
                            c6568oQ.h(false);
                            C7855tD c7855tD8 = c6568oQ.b;
                            c7855tD8.getClass();
                            c7855tD8.a.C(C0292Cu1.c);
                            c6568oQ.c = true;
                        }
                        if (i82 > 0) {
                            C5695l9 c5695l9A3 = c2404Xc10.a(i82);
                            c0251Ck5.b(i82);
                            c6568oQ.h(false);
                            C7855tD c7855tD9 = c6568oQ.b;
                            c7855tD9.getClass();
                            C0188Bu1 c0188Bu3 = C0188Bu1.c;
                            C2475Xu1 c2475Xu8 = c7855tD9.a;
                            c2475Xu8.D(c0188Bu3);
                            I83.g(c2475Xu8, 0, c5695l9A3);
                            int i84 = c2475Xu8.g;
                            int i85 = c0188Bu3.a;
                            int iX5 = C2475Xu1.x(c2475Xu8, i85);
                            int i86 = c0188Bu3.b;
                            if (i84 != iX5 || c2475Xu8.h != C2475Xu1.x(c2475Xu8, i86)) {
                                int i87 = 1;
                                StringBuilder sb14 = new StringBuilder();
                                int i88 = 0;
                                int i89 = 0;
                                while (i88 < i85) {
                                    if (((i87 << i88) & c2475Xu8.g) != 0) {
                                        if (i89 > 0) {
                                            sb14.append(", ");
                                        }
                                        sb14.append(c0188Bu3.b(i88));
                                        i89++;
                                    }
                                    i88++;
                                    i87 = 1;
                                }
                                String string11 = sb14.toString();
                                StringBuilder sb15 = new StringBuilder();
                                int i90 = 0;
                                int i91 = 0;
                                while (i90 < i86) {
                                    int i92 = i86;
                                    if (((1 << i90) & c2475Xu8.h) != 0) {
                                        if (i89 > 0) {
                                            sb15.append(", ");
                                        }
                                        sb15.append(c0188Bu3.c(i90));
                                        i91++;
                                    }
                                    i90++;
                                    i86 = i92;
                                }
                                String string12 = sb15.toString();
                                StringBuilder sb16 = new StringBuilder("Error while pushing ");
                                sb16.append(c0188Bu3);
                                sb16.append(". Not all arguments were provided. Missing ");
                                sb16.append(i89);
                                sb16.append(" int arguments (");
                                NK.i(i91, string11, ") and ", " object arguments (", sb16);
                                NK.j(sb16, string12, ").");
                                throw null;
                            }
                            c6568oQ.c = true;
                        }
                    }
                }
                C7855tD c7855tD10 = c6568oQ.b;
                c7855tD10.getClass();
                C1851Ru1 c1851Ru1 = C1851Ru1.c;
                C2475Xu1 c2475Xu9 = c7855tD10.a;
                c2475Xu9.D(c1851Ru1);
                I83.f(c2475Xu9, 0, i81);
                int i93 = c2475Xu9.g;
                int i94 = c1851Ru1.a;
                int iX6 = C2475Xu1.x(c2475Xu9, i94);
                int i95 = c1851Ru1.b;
                if (i93 != iX6 || c2475Xu9.h != C2475Xu1.x(c2475Xu9, i95)) {
                    StringBuilder sb17 = new StringBuilder();
                    int i96 = 0;
                    for (int i97 = 0; i97 < i94; i97++) {
                        if (((1 << i97) & c2475Xu9.g) != 0) {
                            if (i96 > 0) {
                                sb17.append(", ");
                            }
                            sb17.append(c1851Ru1.b(i97));
                            i96++;
                        }
                    }
                    String string13 = sb17.toString();
                    StringBuilder sb18 = new StringBuilder();
                    int i98 = 0;
                    int i99 = 0;
                    while (i98 < i95) {
                        int i100 = i95;
                        if (((1 << i98) & c2475Xu9.h) != 0) {
                            if (i96 > 0) {
                                sb18.append(", ");
                            }
                            sb18.append(c1851Ru1.c(i98));
                            i99++;
                        }
                        i98++;
                        i95 = i100;
                    }
                    String string14 = sb18.toString();
                    StringBuilder sb19 = new StringBuilder("Error while pushing ");
                    sb19.append(c1851Ru1);
                    sb19.append(". Not all arguments were provided. Missing ");
                    sb19.append(i96);
                    sb19.append(" int arguments (");
                    NK.i(i99, string13, ") and ", " object arguments (", sb19);
                    NK.j(sb19, string14, ").");
                    throw null;
                }
            } else {
                i19 = i19;
                c6568oQ.getClass();
            }
            int i101 = c6568oQ.a.F.i;
            C0251Ck0 c0251Ck6 = c6568oQ.d;
            int i102 = c0251Ck6.b;
            if ((i102 > 0 ? c0251Ck6.a[i102 - 1] : -1) > i101) {
                AbstractC5255jW2.c("Missed recording an endGroup");
                throw null;
            }
            if ((i102 > 0 ? c0251Ck6.a[i102 - 1] : -1) == i101) {
                c6568oQ.h(false);
                c0251Ck6.a();
                C7855tD c7855tD11 = c6568oQ.b;
                c7855tD11.getClass();
                c7855tD11.a.C(C9646zu1.c);
            }
            int i103 = c7639sQ.F.i;
            i19 = i19;
            if (i19 != c7639sQ.n0(i103)) {
                c7639sQ.j0(i103, i19);
            }
            if (z) {
                i19 = 1;
            }
            c7639sQ.F.d();
            c6568oQ.g();
        }
        ArrayList arrayList7 = c7639sQ.h.a;
        C4904iB1 c4904iB3 = (C4904iB1) arrayList7.remove(arrayList7.size() - 1);
        if (c4904iB3 != null && !z3) {
            c4904iB3.c++;
        }
        c7639sQ.i = c4904iB3;
        c7639sQ.j = c0251Ck0.a() + i19;
        c7639sQ.l = c0251Ck0.a();
        c7639sQ.k = c0251Ck0.a() + i19;
    }

    public final void s() {
        r(false);
        BO1 bo1C = C();
        if (bo1C != null) {
            int i = bo1C.a;
            if ((i & 1) != 0) {
                bo1C.a = i | 2;
            }
        }
    }

    public final void t() {
        r(true);
    }

    public final void u() {
        r(false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[LOOP:0: B:19:0x0042->B:31:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[EDGE_INSN: B:32:0x0089->B:33:0x008a BREAK  A[LOOP:0: B:19:0x0042->B:31:0x0085]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0161  */
    /* JADX WARN: Code duplicated, block: B:80:0x0089 A[SYNTHETIC] */
    public final BO1 v() {
        BO1 bo1;
        BO1 bo2;
        C5695l9 c5695l9A;
        C8269ul0 c8269ul0;
        C3571dD c3571dD = this.D;
        if (!c3571dD.a.isEmpty()) {
            ArrayList arrayList = c3571dD.a;
            bo1 = (BO1) arrayList.remove(arrayList.size() - 1);
        } else {
            bo1 = null;
        }
        if (bo1 != null) {
            bo1.a &= -9;
        }
        if (bo1 != null) {
            int i = this.A;
            C2431Xj1 c2431Xj1 = bo1.f;
            if (c2431Xj1 == null || (bo1.a & 16) != 0) {
                c8269ul0 = null;
                break;
            }
            Object[] objArr = c2431Xj1.b;
            int[] iArr = c2431Xj1.c;
            long[] jArr = c2431Xj1.a;
            int length = jArr.length - 2;
            if (length < 0) {
                c8269ul0 = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                c8269ul0 = new C8269ul0(bo1, i, c2431Xj1, 2);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    c8269ul0 = null;
                    break;
                }
                if (i2 == length) {
                    c8269ul0 = null;
                    break;
                }
                i2++;
            }
            if (c8269ul0 != null) {
                C7855tD c7855tD = this.L.b;
                c7855tD.getClass();
                C9378yu1 c9378yu1 = C9378yu1.c;
                C2475Xu1 c2475Xu1 = c7855tD.a;
                c2475Xu1.D(c9378yu1);
                I83.g(c2475Xu1, 0, c8269ul0);
                I83.g(c2475Xu1, 1, this.g);
                int i6 = c2475Xu1.g;
                int i7 = c9378yu1.a;
                int iX = C2475Xu1.x(c2475Xu1, i7);
                int i8 = c9378yu1.b;
                if (i6 != iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i8)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    for (int i10 = 0; i10 < i7; i10++) {
                        if ((c2475Xu1.g & (1 << i10)) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c9378yu1.b(i10));
                            i9++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i11 = 0;
                    for (int i12 = 0; i12 < i8; i12++) {
                        if ((c2475Xu1.h & (1 << i12)) != 0) {
                            if (i9 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c9378yu1.c(i12));
                            i11++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(c9378yu1);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i9);
                    sb3.append(" int arguments (");
                    NK.i(i11, string, ") and ", " object arguments (", sb3);
                    NK.j(sb3, string2, ").");
                    throw null;
                }
            }
        }
        if (bo1 != null) {
            int i13 = bo1.a;
            if ((i13 & 16) == 0 && ((i13 & 1) != 0 || this.p)) {
                if (bo1.c == null) {
                    if (this.O) {
                        C2878ad2 c2878ad2 = this.H;
                        c5695l9A = c2878ad2.b(c2878ad2.v);
                    } else {
                        C2404Xc2 c2404Xc2 = this.F;
                        c5695l9A = c2404Xc2.a(c2404Xc2.i);
                    }
                    bo1.c = c5695l9A;
                }
                bo1.a &= -5;
                bo2 = bo1;
            } else {
                bo2 = null;
            }
        } else {
            bo2 = null;
        }
        r(false);
        return bo2;
    }

    public final void w() {
        if (this.x && this.F.i == this.y) {
            this.y = -1;
            this.x = false;
        }
        r(false);
    }

    public final void x() {
        r(false);
        this.b.b();
        r(false);
        C6568oQ c6568oQ = this.L;
        if (c6568oQ.c) {
            c6568oQ.h(false);
            c6568oQ.h(false);
            C7855tD c7855tD = c6568oQ.b;
            c7855tD.getClass();
            c7855tD.a.C(C9646zu1.c);
            c6568oQ.c = false;
        }
        c6568oQ.f();
        if (!(c6568oQ.d.b == 0)) {
            AbstractC5255jW2.c("Missed recording an endGroup()");
            throw null;
        }
        if (!this.h.a.isEmpty()) {
            AbstractC5255jW2.c("Start/end imbalance");
            throw null;
        }
        j();
        this.F.c();
        this.v = this.w.a() != 0;
    }

    public final void y(boolean z, C4904iB1 c4904iB1) {
        this.h.a.add(this.i);
        this.i = c4904iB1;
        int i = this.k;
        C0251Ck0 c0251Ck0 = this.m;
        c0251Ck0.b(i);
        c0251Ck0.b(this.l);
        c0251Ck0.b(this.j);
        if (z) {
            this.j = 0;
        }
        this.k = 0;
        this.l = 0;
    }

    public final void z() {
        C2508Yc2 c2508Yc2 = new C2508Yc2();
        if (this.B) {
            c2508Yc2.e();
        }
        if (this.b.c()) {
            c2508Yc2.X = new C1495Oj1();
        }
        this.G = c2508Yc2;
        C2878ad2 c2878ad2H = c2508Yc2.h();
        c2878ad2H.e(true);
        this.H = c2878ad2H;
    }
}
