package defpackage;

import android.view.ActionMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: t32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7811t32 {
    public final C9151y32 a;
    public final C9126xy1 b;
    public final C9126xy1 c;
    public HH0 d;
    public InterfaceC2142Up0 e;
    public InterfaceC6268nI f;
    public InterfaceC2763aB2 g;
    public final C0335Df0 h;
    public final C9126xy1 i;
    public C1935Sp1 j;
    public InterfaceC7876tI0 k;
    public final C9126xy1 l;
    public final C9126xy1 m;
    public final C9126xy1 n;
    public final C9126xy1 o;
    public final C9126xy1 p;
    public final C9126xy1 q;
    public InterfaceC5400k32 r;
    public boolean s;

    public C7811t32(C9151y32 c9151y32) {
        this.a = c9151y32;
        H53 h53 = H53.Y;
        this.b = T03.h(null, h53);
        this.c = T03.h(Boolean.TRUE, h53);
        this.d = new W22(this, 8);
        this.h = new C0335Df0();
        this.i = T03.h(Boolean.FALSE, h53);
        this.l = T03.h(new C1935Sp1(0L), h53);
        this.m = T03.h(new C1935Sp1(0L), h53);
        this.n = T03.h(null, h53);
        this.o = T03.h(null, h53);
        this.p = T03.h(null, h53);
        this.q = T03.h(null, h53);
        c9151y32.e = new W22(this, 1);
        c9151y32.f = new C1253Mb(this, 4);
        c9151y32.g = new C6740p32(this);
        c9151y32.h = new V22(this, 2);
        c9151y32.i = new W22(this, 2);
        c9151y32.j = new W22(this, 3);
    }

    public static final long a(C7811t32 c7811t32, InterfaceC7876tI0 interfaceC7876tI0, long j) {
        InterfaceC7876tI0 interfaceC7876tI1 = c7811t32.k;
        if (interfaceC7876tI1 == null || !interfaceC7876tI1.J()) {
            return 9205357640488583168L;
        }
        return c7811t32.j().t(interfaceC7876tI0, j);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    public final void b() {
        C0950Jd c0950JdG;
        InterfaceC6268nI interfaceC6268nI;
        if (e() != null) {
            C9151y32 c9151y32 = this.a;
            if (c9151y32.a().e == 0) {
                c0950JdG = null;
            } else {
                C0742Hd c0742Hd = new C0742Hd();
                ArrayList arrayListC = c9151y32.c(j());
                int size = arrayListC.size();
                for (int i = 0; i < size; i++) {
                    C9066xj1 c9066xj1 = (C9066xj1) arrayListC.get(i);
                    R22 r22 = (R22) c9151y32.a().e(c9066xj1.a);
                    if (r22 != null) {
                        C0950Jd c0950JdD = c9066xj1.d();
                        boolean z = r22.c;
                        Q22 q22 = r22.a;
                        Q22 q23 = r22.b;
                        c0742Hd.b(z ? c0950JdD.subSequence(q23.b, q22.b) : c0950JdD.subSequence(q22.b, q23.b));
                    }
                }
                c0950JdG = c0742Hd.g();
            }
        } else {
            c0950JdG = null;
        }
        if (c0950JdG != null) {
            C0950Jd c0950Jd = c0950JdG.O.length() > 0 ? c0950JdG : null;
            if (c0950Jd == null || (interfaceC6268nI = this.f) == null) {
                return;
            }
            ((U9) interfaceC6268nI).b(c0950Jd);
        }
    }

    public final EnumC5338jp0 c() {
        return (EnumC5338jp0) this.p.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final R22 e() {
        return (R22) this.b.getValue();
    }

    public final boolean f() {
        R22 r22;
        InterfaceC7876tI0 interfaceC7876tI0J = j();
        C9151y32 c9151y32 = this.a;
        ArrayList arrayListC = c9151y32.c(interfaceC7876tI0J);
        if (arrayListC.isEmpty()) {
            return true;
        }
        int size = arrayListC.size();
        for (int i = 0; i < size; i++) {
            C9066xj1 c9066xj1 = (C9066xj1) arrayListC.get(i);
            C0950Jd c0950JdD = c9066xj1.d();
            if (c0950JdD.O.length() != 0 && ((r22 = (R22) c9151y32.a().e(c9066xj1.a)) == null || Math.abs(r22.a.b - r22.b.b) != c0950JdD.O.length())) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final boolean h() {
        R22 r22E = e();
        if (r22E == null) {
            return false;
        }
        Q22 q22 = r22E.a;
        Q22 q23 = r22E.b;
        if (AbstractC2894ag3.b(q22, q23)) {
            return false;
        }
        if (q22.c == q23.c) {
            return true;
        }
        InterfaceC7876tI0 interfaceC7876tI0J = j();
        C9151y32 c9151y32 = this.a;
        ArrayList arrayListC = c9151y32.c(interfaceC7876tI0J);
        int size = arrayListC.size();
        for (int i = 0; i < size; i++) {
            R22 r22 = (R22) c9151y32.a().e(((C9066xj1) arrayListC.get(i)).a);
            if (r22 != null && r22.a.b != r22.b.b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Bi0, HH0] */
    public final void i() {
        InterfaceC2142Up0 interfaceC2142Up0;
        this.a.k.setValue(AbstractC6305nR0.a);
        this.s = false;
        p();
        if (e() != null) {
            this.d.k(null);
            if (!g() || (interfaceC2142Up0 = this.e) == null) {
                return;
            }
            ((C3046bF1) interfaceC2142Up0).a(9);
        }
    }

    public final InterfaceC7876tI0 j() {
        InterfaceC7876tI0 interfaceC7876tI0 = this.k;
        if (interfaceC7876tI0 == null) {
            throw new IllegalArgumentException("null coordinates".toString());
        }
        if (interfaceC7876tI0.J()) {
            return interfaceC7876tI0;
        }
        throw new IllegalArgumentException("unattached coordinates".toString());
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [Bi0, HH0] */
    public final void k() {
        R22 r22;
        InterfaceC7876tI0 interfaceC7876tI0J = j();
        C9151y32 c9151y32 = this.a;
        ArrayList arrayListC = c9151y32.c(interfaceC7876tI0J);
        if (arrayListC.isEmpty()) {
            return;
        }
        C2015Tj1 c2015Tj1 = AbstractC6305nR0.a;
        C2015Tj1 c2015Tj2 = new C2015Tj1();
        int size = arrayListC.size();
        int i = 0;
        R22 r23 = null;
        R22 r24 = null;
        while (i < size) {
            C9066xj1 c9066xj1 = (C9066xj1) arrayListC.get(i);
            GA2 ga2 = (GA2) c9066xj1.c.a();
            long j = c9066xj1.a;
            if (ga2 == null) {
                r22 = null;
            } else {
                int length = ga2.a.a.O.length();
                r22 = new R22(new Q22(ga2.a(0), 0, j), new Q22(ga2.a(Math.max(length - 1, 0)), length, j), false);
            }
            if (r22 != null) {
                if (r23 == null) {
                    r23 = r22;
                }
                int iC = c2015Tj2.c(j);
                Object[] objArr = c2015Tj2.c;
                Object obj = objArr[iC];
                c2015Tj2.b[iC] = j;
                objArr[iC] = r22;
                r24 = r22;
            }
            i++;
            arrayListC = arrayListC;
        }
        if (c2015Tj2.e == 0) {
            return;
        }
        if (r23 != r24) {
            r23 = new R22(r23.a, r24.b, false);
        }
        c9151y32.k.setValue(c2015Tj2);
        this.d.k(r23);
        this.r = null;
    }

    public final void l(boolean z) {
        C9126xy1 c9126xy1 = this.c;
        if (((Boolean) c9126xy1.getValue()).booleanValue() != z) {
            c9126xy1.setValue(Boolean.valueOf(z));
            p();
        }
    }

    public final void m(R22 r22) {
        this.b.setValue(r22);
        if (r22 != null) {
            n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    public final void n() {
        C1935Sp1 c1935Sp1;
        Q22 q22;
        Q22 q23;
        R22 r22E = e();
        InterfaceC7876tI0 interfaceC7876tI0 = this.k;
        C9151y32 c9151y32 = this.a;
        C1935Sp1 c1935Sp2 = null;
        C9066xj1 c9066xj1 = (r22E == null || (q23 = r22E.a) == null) ? null : (C9066xj1) c9151y32.c.e(q23.c);
        C9066xj1 c9066xj2 = (r22E == null || (q22 = r22E.b) == null) ? null : (C9066xj1) c9151y32.c.e(q22.c);
        InterfaceC7876tI0 interfaceC7876tI0C = c9066xj1 != null ? c9066xj1.c() : null;
        InterfaceC7876tI0 interfaceC7876tI0C2 = c9066xj2 != null ? c9066xj2.c() : null;
        C9126xy1 c9126xy1 = this.o;
        C9126xy1 c9126xy2 = this.n;
        if (r22E == null || interfaceC7876tI0 == null || !interfaceC7876tI0.J() || (interfaceC7876tI0C == null && interfaceC7876tI0C2 == null)) {
            c9126xy2.setValue(null);
            c9126xy1.setValue(null);
            return;
        }
        C6298nP1 c6298nP1E = AbstractC8363v63.e(interfaceC7876tI0);
        if (interfaceC7876tI0C != null) {
            long jA = c9066xj1.a(r22E, true);
            if (R73.h(jA)) {
                c1935Sp1 = null;
            } else {
                long jT = interfaceC7876tI0.t(interfaceC7876tI0C, jA);
                c1935Sp1 = new C1935Sp1(jT);
                if (c() != EnumC5338jp0.P && !AbstractC8363v63.a(c6298nP1E, jT)) {
                    c1935Sp1 = null;
                }
            }
        } else {
            c1935Sp1 = null;
        }
        c9126xy2.setValue(c1935Sp1);
        if (interfaceC7876tI0C2 != null) {
            long jA2 = c9066xj2.a(r22E, false);
            if (!R73.h(jA2)) {
                long jT2 = interfaceC7876tI0.t(interfaceC7876tI0C2, jA2);
                C1935Sp1 c1935Sp3 = new C1935Sp1(jT2);
                if (c() == EnumC5338jp0.Q || AbstractC8363v63.a(c6298nP1E, jT2)) {
                    c1935Sp2 = c1935Sp3;
                }
            }
        }
        c9126xy1.setValue(c1935Sp2);
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [Bi0, HH0] */
    public final boolean o(long j, long j2, boolean z, S22 s22) {
        ArrayList arrayList;
        InterfaceC5400k32 c1356Na2;
        C9151y32 c9151y32;
        GA2 ga2;
        int iD;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Q22 q22;
        Q22 q23;
        int i7 = 1;
        this.p.setValue(z ? EnumC5338jp0.P : EnumC5338jp0.Q);
        this.q.setValue(new C1935Sp1(j));
        InterfaceC7876tI0 interfaceC7876tI0J = j();
        C9151y32 c9151y33 = this.a;
        ArrayList arrayListC = c9151y33.c(interfaceC7876tI0J);
        int i8 = AbstractC6037mR0.a;
        C1911Sj1 c1911Sj1 = new C1911Sj1(6);
        int size = arrayListC.size();
        for (int i9 = 0; i9 < size; i9++) {
            c1911Sj1.d(i9, ((C9066xj1) arrayListC.get(i9)).a);
        }
        C5668l32 c5668l32 = new C5668l32(j, j2, interfaceC7876tI0J, z, R73.h(j2) ? null : e(), new G30(c1911Sj1, 8));
        int size2 = arrayListC.size();
        int i10 = 0;
        while (true) {
            arrayList = c5668l32.h;
            if (i10 >= size2) {
                break;
            }
            C9066xj1 c9066xj1 = (C9066xj1) arrayListC.get(i10);
            InterfaceC7876tI0 interfaceC7876tI0C = c9066xj1.c();
            if (interfaceC7876tI0C == null || (ga2 = (GA2) c9066xj1.c.a()) == null) {
                i10 = i10;
                arrayListC = arrayListC;
                c5668l32 = c5668l32;
            } else {
                long jT = c5668l32.c.t(interfaceC7876tI0C, 0L);
                long jH = C1935Sp1.h(c5668l32.a, jT);
                long j3 = c5668l32.b;
                long jH2 = R73.h(j3) ? 9205357640488583168L : C1935Sp1.h(j3, jT);
                long j4 = ga2.c;
                float f = (int) (j4 & 4294967295L);
                int i11 = C1935Sp1.e(jH) < 0.0f ? 1 : C1935Sp1.e(jH) > ((int) (j4 >> 32)) ? 3 : 2;
                int i12 = C1935Sp1.f(jH) < 0.0f ? 1 : C1935Sp1.f(jH) > f ? 3 : 2;
                boolean z2 = c5668l32.d;
                long j5 = c9066xj1.a;
                R22 r22 = c5668l32.e;
                if (z2) {
                    iD = AbstractC5952m63.d(i11, i12, c5668l32, j5, r22 != null ? r22.b : null);
                    i2 = i11;
                    i3 = i12;
                    i4 = iD;
                    i = i4;
                } else {
                    c5668l32 = c5668l32;
                    iD = AbstractC5952m63.d(i11, i12, c5668l32, j5, r22 != null ? r22.a : null);
                    i = i12;
                    i2 = iD;
                    i3 = i2;
                    i4 = i11;
                }
                int iE = Lh3.e(i11, i12);
                if (iE == 2 || iE != iD) {
                    int length = ga2.a.a.O.length();
                    Comparator comparator = c5668l32.f;
                    if (z2) {
                        int iG = AbstractC5952m63.g(jH, ga2);
                        if (r22 == null || (q23 = r22.b) == null) {
                            length = iG;
                        } else {
                            int iCompare = ((G30) comparator).compare(Long.valueOf(q23.c), Long.valueOf(j5));
                            if (iCompare < 0) {
                                length = 0;
                            } else if (iCompare <= 0) {
                                length = q23.b;
                            }
                        }
                        i6 = length;
                        i5 = iG;
                    } else {
                        int iG2 = AbstractC5952m63.g(jH, ga2);
                        if (r22 == null || (q22 = r22.a) == null) {
                            length = iG2;
                        } else {
                            int iCompare2 = ((G30) comparator).compare(Long.valueOf(q22.c), Long.valueOf(j5));
                            if (iCompare2 < 0) {
                                length = 0;
                            } else if (iCompare2 <= 0) {
                                length = q22.b;
                            }
                        }
                        i5 = length;
                        i6 = iG2;
                    }
                    int iG3 = R73.h(jH2) ? -1 : AbstractC5952m63.g(jH2, ga2);
                    int i13 = c5668l32.k + 2;
                    c5668l32.k = i13;
                    N22 n22 = new N22(j5, i13, i5, i6, iG3, ga2);
                    c5668l32.i = c5668l32.a(c5668l32.i, i2, i3);
                    c5668l32.j = c5668l32.a(c5668l32.j, i4, i);
                    c5668l32.g.d(arrayList.size(), j5);
                    arrayList.add(n22);
                }
                i7 = 1;
            }
            i10++;
            size2 = size2;
            c5668l32 = c5668l32;
            c9151y33 = c9151y33;
            arrayListC = arrayListC;
        }
        C9151y32 c9151y34 = c9151y33;
        C5668l32 c5668l33 = c5668l32;
        int i14 = c5668l33.k + i7;
        int size3 = arrayList.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 != i7) {
            int i15 = c5668l33.i;
            int i16 = i15 == -1 ? i14 : i15;
            int i17 = c5668l33.j;
            c1356Na2 = new C8798wj1(c5668l33.g, arrayList, i16, i17 == -1 ? i14 : i17, c5668l33.d, c5668l33.e);
        } else {
            N22 n23 = (N22) AbstractC6552oM.g0(arrayList);
            int i18 = c5668l33.i;
            int i19 = i18 == -1 ? i14 : i18;
            int i20 = c5668l33.j;
            c1356Na2 = new C1356Na2(c5668l33.d, i19, i20 == -1 ? i14 : i20, c5668l33.e, n23);
        }
        if (!c1356Na2.g(this.r)) {
            return false;
        }
        R22 r22A = s22.a(c1356Na2);
        if (!AbstractC2894ag3.b(r22A, e())) {
            if (g()) {
                c9151y32 = c9151y34;
                ArrayList arrayList2 = c9151y32.b;
                int size4 = arrayList2.size();
                for (int i21 = 0; i21 < size4; i21++) {
                    if (((C9066xj1) arrayList2.get(i21)).d().O.length() > 0) {
                        InterfaceC2142Up0 interfaceC2142Up0 = this.e;
                        if (interfaceC2142Up0 == null) {
                            break;
                        }
                        ((C3046bF1) interfaceC2142Up0).a(9);
                        break;
                    }
                }
            } else {
                c9151y32 = c9151y34;
            }
            c9151y32.k.setValue(c1356Na2.h(r22A));
            this.d.k(r22A);
        }
        this.r = c1356Na2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    public final void p() {
        InterfaceC2763aB2 interfaceC2763aB2;
        InterfaceC7876tI0 interfaceC7876tI0;
        InterfaceC2763aB2 interfaceC2763aB3;
        C6298nP1 c6298nP1;
        C6298nP1 c6298nP2;
        C6298nP1 c6298nP3;
        InterfaceC7876tI0 interfaceC7876tI0C;
        int[] iArr;
        C9066xj1 c9066xj1;
        C6298nP1 c6298nP4;
        C6298nP1 c6298nP1B;
        C6298nP1 c6298nP1B2;
        if (d() && (interfaceC2763aB2 = this.g) != null) {
            int i = 1;
            if (!this.s || !g()) {
                C9029xc c9029xc = (C9029xc) interfaceC2763aB2;
                if (c9029xc.d == 1) {
                    c9029xc.d = 2;
                    ActionMode actionMode = c9029xc.b;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                    c9029xc.b = null;
                    return;
                }
                return;
            }
            if (e() == null || (interfaceC7876tI0 = this.k) == null || !interfaceC7876tI0.J()) {
                interfaceC2763aB3 = interfaceC2763aB2;
                c6298nP1B2 = null;
            } else {
                InterfaceC7876tI0 interfaceC7876tI0J = j();
                C9151y32 c9151y32 = this.a;
                ArrayList arrayListC = c9151y32.c(interfaceC7876tI0J);
                ArrayList arrayList = new ArrayList(arrayListC.size());
                int size = arrayListC.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C9066xj1 c9066xj2 = (C9066xj1) arrayListC.get(i2);
                    R22 r22 = (R22) c9151y32.a().e(c9066xj2.a);
                    C5911ly1 c5911ly1 = r22 != null ? new C5911ly1(c9066xj2, r22) : null;
                    if (c5911ly1 != null) {
                        arrayList.add(c5911ly1);
                    }
                }
                int size2 = arrayList.size();
                List listI = arrayList;
                listI = arrayList;
                if (size2 != 0 && size2 != 1) {
                    listI = AbstractC6820pM.i(AbstractC6552oM.I(arrayList), AbstractC6552oM.R(arrayList));
                }
                if (listI.isEmpty()) {
                    interfaceC2763aB3 = interfaceC2763aB2;
                } else {
                    boolean zIsEmpty = listI.isEmpty();
                    C6298nP1 c6298nP5 = AbstractC8363v63.a;
                    if (zIsEmpty) {
                        c6298nP1 = c6298nP5;
                        c6298nP2 = c6298nP1;
                        interfaceC2763aB3 = interfaceC2763aB2;
                    } else {
                        int size3 = listI.size();
                        float fMax = Float.NEGATIVE_INFINITY;
                        int i3 = 0;
                        float fMin = Float.POSITIVE_INFINITY;
                        float fMin2 = Float.POSITIVE_INFINITY;
                        float fMax2 = Float.NEGATIVE_INFINITY;
                        List list = listI;
                        while (i3 < size3) {
                            C5911ly1 c5911ly2 = (C5911ly1) list.get(i3);
                            C9066xj1 c9066xj3 = (C9066xj1) c5911ly2.O;
                            R22 r23 = (R22) c5911ly2.P;
                            int i4 = r23.a.b;
                            int i5 = r23.b.b;
                            if (i4 == i5 || (interfaceC7876tI0C = c9066xj3.c()) == null) {
                                c6298nP3 = c6298nP5;
                                list = list;
                            } else {
                                int iMin = Math.min(i4, i5);
                                int iMax = Math.max(i4, i5) - i;
                                if (iMin == iMax) {
                                    iArr = new int[i];
                                    iArr[0] = iMin;
                                } else {
                                    iArr = new int[]{iMin, iMax};
                                }
                                int length = iArr.length;
                                float fMin3 = Float.POSITIVE_INFINITY;
                                float fMin4 = Float.POSITIVE_INFINITY;
                                float fMax3 = Float.NEGATIVE_INFINITY;
                                float fMax4 = Float.NEGATIVE_INFINITY;
                                int i6 = 0;
                                while (i6 < length) {
                                    int i7 = length;
                                    int i8 = iArr[i6];
                                    int[] iArr2 = iArr;
                                    GA2 ga2 = (GA2) c9066xj3.c.a();
                                    C6298nP1 c6298nP6 = C6298nP1.e;
                                    if (ga2 == null) {
                                        c6298nP4 = c6298nP5;
                                        c9066xj1 = c9066xj3;
                                    } else {
                                        c9066xj1 = c9066xj3;
                                        int length2 = ga2.a.a.O.length();
                                        c6298nP4 = c6298nP5;
                                        if (length2 >= 1) {
                                            c6298nP1B = ga2.b(AbstractC9316yf3.i(i8, 0, length2 - 1));
                                        }
                                        fMin3 = Math.min(fMin3, c6298nP1B.a);
                                        fMin4 = Math.min(fMin4, c6298nP1B.b);
                                        fMax3 = Math.max(fMax3, c6298nP1B.c);
                                        fMax4 = Math.max(fMax4, c6298nP1B.d);
                                        i6++;
                                        length = i7;
                                        iArr = iArr2;
                                        c9066xj3 = c9066xj1;
                                        c6298nP5 = c6298nP4;
                                    }
                                    c6298nP1B = c6298nP6;
                                    fMin3 = Math.min(fMin3, c6298nP1B.a);
                                    fMin4 = Math.min(fMin4, c6298nP1B.b);
                                    fMax3 = Math.max(fMax3, c6298nP1B.c);
                                    fMax4 = Math.max(fMax4, c6298nP1B.d);
                                    i6++;
                                    length = i7;
                                    iArr = iArr2;
                                    c9066xj3 = c9066xj1;
                                    c6298nP5 = c6298nP4;
                                }
                                c6298nP3 = c6298nP5;
                                long jA = R73.a(fMin3, fMin4);
                                long jA2 = R73.a(fMax3, fMax4);
                                long jT = interfaceC7876tI0.t(interfaceC7876tI0C, jA);
                                long jT2 = interfaceC7876tI0.t(interfaceC7876tI0C, jA2);
                                fMin = Math.min(fMin, C1935Sp1.e(jT));
                                fMin2 = Math.min(fMin2, C1935Sp1.f(jT));
                                fMax2 = Math.max(fMax2, C1935Sp1.e(jT2));
                                fMax = Math.max(fMax, C1935Sp1.f(jT2));
                            }
                            i3++;
                            size3 = size3;
                            list = list;
                            interfaceC2763aB2 = interfaceC2763aB2;
                            c6298nP5 = c6298nP3;
                            i = 1;
                        }
                        interfaceC2763aB3 = interfaceC2763aB2;
                        c6298nP1 = new C6298nP1(fMin, fMin2, fMax2, fMax);
                        c6298nP2 = c6298nP5;
                    }
                    if (!c6298nP1.equals(c6298nP2)) {
                        C6298nP1 c6298nP1H = AbstractC8363v63.e(interfaceC7876tI0).h(c6298nP1);
                        if (c6298nP1H.g() >= 0.0f && c6298nP1H.d() >= 0.0f) {
                            C6298nP1 c6298nP1L = c6298nP1H.l(interfaceC7876tI0.T(0L));
                            c6298nP1B2 = C6298nP1.b(c6298nP1L, 0.0f, 0.0f, (AbstractC5132j32.b * 4) + c6298nP1L.d, 7);
                        }
                    }
                }
                c6298nP1B2 = null;
            }
            if (c6298nP1B2 == null) {
                return;
            }
            ((C9029xc) interfaceC2763aB3).a(c6298nP1B2, h() ? new C3395ca(0, this, C7811t32.class, "toolbarCopy", "toolbarCopy()V", 0, 9) : null, null, null, f() ? null : new C3395ca(0, this, C7811t32.class, "selectAll", "selectAll$foundation_release()V", 0, 10));
        }
    }
}
