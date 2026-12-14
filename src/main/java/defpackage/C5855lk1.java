package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: lk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5855lk1 extends AbstractC0133Bg2 {
    public static final int[] n = new int[0];
    public final InterfaceC0139Bi0 e;
    public final InterfaceC0139Bi0 f;
    public int g;
    public C5319jk1 h;
    public ArrayList i;
    public C0549Fg2 j;
    public int[] k;
    public int l;
    public boolean m;

    public C5855lk1(int i, C0549Fg2 c0549Fg2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        super(i, c0549Fg2);
        this.e = interfaceC0139Bi0;
        this.f = interfaceC0139Bi1;
        this.j = C0549Fg2.S;
        this.k = n;
        this.l = 1;
    }

    public void A(C5319jk1 c5319jk1) {
        this.h = c5319jk1;
    }

    public C5855lk1 B(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        C1403Nm1 c1403Nm1;
        if (!(!this.c)) {
            Se3.d("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            Se3.e("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = AbstractC0757Hg2.b;
        synchronized (obj) {
            int i = AbstractC0757Hg2.d;
            AbstractC0757Hg2.d = i + 1;
            AbstractC0757Hg2.c = AbstractC0757Hg2.c.i(i);
            C0549Fg2 c0549Fg2E = e();
            r(c0549Fg2E.i(i));
            c1403Nm1 = new C1403Nm1(i, AbstractC0757Hg2.e(c0549Fg2E, d() + 1, i), AbstractC0757Hg2.l(interfaceC0139Bi0, f(), true), AbstractC0757Hg2.b(interfaceC0139Bi1, i()), this);
        }
        if (!this.m && !this.c) {
            int iD = d();
            synchronized (obj) {
                int i2 = AbstractC0757Hg2.d;
                AbstractC0757Hg2.d = i2 + 1;
                q(i2);
                AbstractC0757Hg2.c = AbstractC0757Hg2.c.i(d());
            }
            r(AbstractC0757Hg2.e(e(), iD + 1, d()));
        }
        return c1403Nm1;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void b() {
        AbstractC0757Hg2.c = AbstractC0757Hg2.c.e(d()).d(this.j);
    }

    @Override // defpackage.AbstractC0133Bg2
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (AbstractC0757Hg2.b) {
            int i = this.d;
            if (i >= 0) {
                AbstractC0757Hg2.u(i);
                this.d = -1;
            }
        }
        l();
    }

    @Override // defpackage.AbstractC0133Bg2
    public boolean g() {
        return false;
    }

    @Override // defpackage.AbstractC0133Bg2
    public int h() {
        return this.g;
    }

    @Override // defpackage.AbstractC0133Bg2
    public InterfaceC0139Bi0 i() {
        return this.f;
    }

    @Override // defpackage.AbstractC0133Bg2
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0081 A[LOOP:0: B:19:0x0032->B:36:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a A[EDGE_INSN: B:44:0x008a->B:39:0x008a BREAK  A[LOOP:0: B:19:0x0032->B:36:0x0081], SYNTHETIC] */
    @Override // defpackage.AbstractC0133Bg2
    public void l() {
        int i = this.l;
        if (!(i > 0)) {
            Se3.d("no pending nested snapshots");
            throw null;
        }
        int i2 = i - 1;
        this.l = i2;
        if (i2 != 0 || this.m) {
            return;
        }
        C5319jk1 c5319jk1W = w();
        if (c5319jk1W != null) {
            if (!(true ^ this.m)) {
                Se3.e("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = c5319jk1W.b;
            long[] jArr = c5319jk1W.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                for (AbstractC5061im2 abstractC5061im2D = ((InterfaceC4258fm2) objArr[(i3 << 3) + i5]).d(); abstractC5061im2D != null; abstractC5061im2D = abstractC5061im2D.b) {
                                    int i6 = abstractC5061im2D.a;
                                    if (i6 == iD || AbstractC6552oM.B(this.j, Integer.valueOf(i6))) {
                                        abstractC5061im2D.a = 0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.AbstractC0133Bg2
    public void m() {
        if (this.m || this.c) {
            return;
        }
        u();
    }

    @Override // defpackage.AbstractC0133Bg2
    public void n(InterfaceC4258fm2 interfaceC4258fm2) {
        C5319jk1 c5319jk1W = w();
        if (c5319jk1W == null) {
            int i = DY1.a;
            c5319jk1W = new C5319jk1();
            A(c5319jk1W);
        }
        c5319jk1W.a(interfaceC4258fm2);
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void o() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            AbstractC0757Hg2.u(this.k[i]);
        }
        int i2 = this.d;
        if (i2 >= 0) {
            AbstractC0757Hg2.u(i2);
            this.d = -1;
        }
    }

    @Override // defpackage.AbstractC0133Bg2
    public void s(int i) {
        this.g = i;
    }

    @Override // defpackage.AbstractC0133Bg2
    public AbstractC0133Bg2 t(InterfaceC0139Bi0 interfaceC0139Bi0) {
        C1507Om1 c1507Om1;
        if (!(!this.c)) {
            Se3.d("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            Se3.e("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = AbstractC0757Hg2.b;
        synchronized (obj) {
            int i = AbstractC0757Hg2.d;
            AbstractC0757Hg2.d = i + 1;
            AbstractC0757Hg2.c = AbstractC0757Hg2.c.i(i);
            c1507Om1 = new C1507Om1(i, AbstractC0757Hg2.e(e(), iD + 1, i), AbstractC0757Hg2.l(interfaceC0139Bi0, f(), true), this);
        }
        if (!this.m && !this.c) {
            int iD2 = d();
            synchronized (obj) {
                int i2 = AbstractC0757Hg2.d;
                AbstractC0757Hg2.d = i2 + 1;
                q(i2);
                AbstractC0757Hg2.c = AbstractC0757Hg2.c.i(d());
            }
            r(AbstractC0757Hg2.e(e(), iD2 + 1, d()));
        }
        return c1507Om1;
    }

    public final void u() {
        z(d());
        if (this.m || this.c) {
            return;
        }
        int iD = d();
        synchronized (AbstractC0757Hg2.b) {
            int i = AbstractC0757Hg2.d;
            AbstractC0757Hg2.d = i + 1;
            q(i);
            AbstractC0757Hg2.c = AbstractC0757Hg2.c.i(d());
        }
        r(AbstractC0757Hg2.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0120 A[Catch: all -> 0x0115, LOOP:2: B:48:0x00eb->B:60:0x0120, LOOP_END, TryCatch #0 {all -> 0x0115, blocks: (B:43:0x00cf, B:45:0x00e1, B:48:0x00eb, B:50:0x00f7, B:52:0x0101, B:54:0x0109, B:57:0x0118, B:60:0x0120, B:62:0x0128, B:65:0x0132, B:67:0x013c, B:69:0x0146, B:71:0x014e, B:72:0x0159, B:78:0x0166, B:79:0x0169, B:81:0x016d, B:83:0x0174, B:84:0x0180), top: B:92:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0126 A[EDGE_INSN: B:98:0x0126->B:61:0x0126 BREAK  A[LOOP:2: B:48:0x00eb->B:60:0x0120], SYNTHETIC] */
    public G03 v() {
        HashMap mapC;
        C5319jk1 c5319jk1;
        C5319jk1 c5319jk1W = w();
        if (c5319jk1W != null) {
            AtomicReference atomicReference = AbstractC0757Hg2.i;
            mapC = AbstractC0757Hg2.c((C5855lk1) atomicReference.get(), this, AbstractC0757Hg2.c.e(((C8273um0) atomicReference.get()).b));
        } else {
            mapC = null;
        }
        List list = Q50.O;
        synchronized (AbstractC0757Hg2.b) {
            try {
                AbstractC0757Hg2.d(this);
                if (c5319jk1W == null || c5319jk1W.d == 0) {
                    b();
                    C8273um0 c8273um0 = (C8273um0) AbstractC0757Hg2.i.get();
                    AbstractC0757Hg2.v(c8273um0, C0653Gg2.R);
                    c5319jk1 = c8273um0.h;
                    if (c5319jk1 == null || !c5319jk1.h()) {
                        c5319jk1 = null;
                    } else {
                        list = AbstractC0757Hg2.g;
                    }
                } else {
                    C8273um0 c8273um1 = (C8273um0) AbstractC0757Hg2.i.get();
                    G03 g03Y = y(AbstractC0757Hg2.d, mapC, AbstractC0757Hg2.c.e(c8273um1.b));
                    if (!g03Y.equals(C0341Dg2.b)) {
                        return g03Y;
                    }
                    b();
                    AbstractC0757Hg2.v(c8273um1, C0653Gg2.R);
                    c5319jk1 = c8273um1.h;
                    A(null);
                    c8273um1.h = null;
                    list = AbstractC0757Hg2.g;
                }
                this.m = true;
                if (c5319jk1 != null) {
                    FY1 fy1 = new FY1(c5319jk1);
                    if (true ^ c5319jk1.g()) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((InterfaceC0555Fi0) list.get(i)).j(fy1, this);
                        }
                    }
                }
                if (c5319jk1W != null && c5319jk1W.h()) {
                    FY1 fy2 = new FY1(c5319jk1W);
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((InterfaceC0555Fi0) list.get(i2)).j(fy2, this);
                    }
                }
                synchronized (AbstractC0757Hg2.b) {
                    try {
                        o();
                        AbstractC0757Hg2.g();
                        if (c5319jk1 != null) {
                            Object[] objArr = c5319jk1.b;
                            long[] jArr = c5319jk1.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                while (true) {
                                    long j = jArr[i3];
                                    long[] jArr2 = jArr;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i3 != length) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                        jArr = jArr2;
                                    } else {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j & 255) < 128) {
                                                AbstractC0757Hg2.q((InterfaceC4258fm2) objArr[(i3 << 3) + i5]);
                                            }
                                            j >>= 8;
                                        }
                                        if (i4 != 8) {
                                            break;
                                        }
                                        if (i3 != length) {
                                            break;
                                        }
                                        i3++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                        }
                        if (c5319jk1W != null) {
                            Object[] objArr2 = c5319jk1W.b;
                            long[] jArr3 = c5319jk1W.a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j2 = jArr3[i6];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j2 & 255) < 128) {
                                                AbstractC0757Hg2.q((InterfaceC4258fm2) objArr2[(i6 << 3) + i8]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                    }
                                    if (i6 == length2) {
                                        break;
                                    }
                                    i6++;
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                AbstractC0757Hg2.q((InterfaceC4258fm2) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C0341Dg2.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C5319jk1 w() {
        return this.h;
    }

    @Override // defpackage.AbstractC0133Bg2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public InterfaceC0139Bi0 f() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179 A[LOOP:3: B:75:0x0177->B:76:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final G03 y(int i, HashMap map, C0549Fg2 c0549Fg2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListC0;
        ArrayList arrayList3;
        int size;
        int i2;
        ArrayList arrayList4;
        int size2;
        int i3;
        InterfaceC4258fm2 interfaceC4258fm2;
        AbstractC5061im2 abstractC5061im2;
        C0549Fg2 c0549Fg3;
        Object[] objArr;
        long[] jArr;
        C0549Fg2 c0549Fg4;
        int i4;
        AbstractC5061im2 abstractC5061im2S;
        AbstractC5061im2 abstractC5061im2E;
        C0549Fg2 c0549Fg2H = e().i(d()).h(this.j);
        C5319jk1 c5319jk1W = w();
        Object[] objArr2 = c5319jk1W.b;
        long[] jArr2 = c5319jk1W.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            arrayList3 = null;
            arrayListC0 = null;
            while (true) {
                long j = jArr2[i5];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j & 255) < 128) {
                            InterfaceC4258fm2 interfaceC4258fm3 = (InterfaceC4258fm2) objArr2[(i5 << 3) + i8];
                            AbstractC5061im2 abstractC5061im2D = interfaceC4258fm3.d();
                            AbstractC5061im2 abstractC5061im2S2 = AbstractC0757Hg2.s(abstractC5061im2D, i, c0549Fg2);
                            if (abstractC5061im2S2 == null || (abstractC5061im2S = AbstractC0757Hg2.s(abstractC5061im2D, d(), c0549Fg2H)) == null) {
                                c0549Fg4 = c0549Fg2H;
                            } else {
                                c0549Fg4 = c0549Fg2H;
                                if (abstractC5061im2S.a != 1 && !abstractC5061im2S2.equals(abstractC5061im2S)) {
                                    AbstractC5061im2 abstractC5061im2S3 = AbstractC0757Hg2.s(abstractC5061im2D, d(), e());
                                    if (abstractC5061im2S3 == null) {
                                        AbstractC0757Hg2.r();
                                        throw null;
                                    }
                                    if (map == null || (abstractC5061im2E = (AbstractC5061im2) map.get(abstractC5061im2S2)) == null) {
                                        abstractC5061im2E = interfaceC4258fm3.e(abstractC5061im2S, abstractC5061im2S2, abstractC5061im2S3);
                                    }
                                    if (abstractC5061im2E == null) {
                                        return new C0237Cg2();
                                    }
                                    if (!abstractC5061im2E.equals(abstractC5061im2S3)) {
                                        if (abstractC5061im2E.equals(abstractC5061im2S2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new C5911ly1(interfaceC4258fm3, abstractC5061im2S2.b()));
                                            if (arrayListC0 == null) {
                                                arrayListC0 = new ArrayList();
                                            }
                                            arrayListC0.add(interfaceC4258fm3);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!abstractC5061im2E.equals(abstractC5061im2S) ? new C5911ly1(interfaceC4258fm3, abstractC5061im2E) : new C5911ly1(interfaceC4258fm3, abstractC5061im2S.b()));
                                        }
                                    }
                                }
                            }
                            i4 = 8;
                        } else {
                            c0549Fg4 = c0549Fg2H;
                            i4 = i6;
                        }
                        j >>= i4;
                        i8++;
                        i6 = i4;
                        objArr2 = objArr2;
                        jArr2 = jArr2;
                        c0549Fg2H = c0549Fg4;
                    }
                    c0549Fg3 = c0549Fg2H;
                    objArr = objArr2;
                    jArr = jArr2;
                    if (i7 != i6) {
                        break;
                    }
                } else {
                    c0549Fg3 = c0549Fg2H;
                    objArr = objArr2;
                    jArr = jArr2;
                }
                if (i5 != length) {
                    i5++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    c0549Fg2H = c0549Fg3;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListC0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i3 = 0; i3 < size2; i3++) {
                    C5911ly1 c5911ly1 = (C5911ly1) arrayList3.get(i3);
                    interfaceC4258fm2 = (InterfaceC4258fm2) c5911ly1.O;
                    abstractC5061im2 = (AbstractC5061im2) c5911ly1.P;
                    abstractC5061im2.a = d();
                    synchronized (AbstractC0757Hg2.b) {
                        abstractC5061im2.b = interfaceC4258fm2.d();
                        interfaceC4258fm2.f(abstractC5061im2);
                    }
                }
            }
            if (arrayListC0 != null) {
                size = arrayListC0.size();
                for (i2 = 0; i2 < size; i2++) {
                    c5319jk1W.j((InterfaceC4258fm2) arrayListC0.get(i2));
                }
                arrayList4 = this.i;
                if (arrayList4 != null) {
                    arrayListC0 = AbstractC6552oM.c0(arrayListC0, arrayList4);
                }
                this.i = arrayListC0;
            }
            return C0341Dg2.b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayListC0 = arrayList;
        arrayList3 = arrayList2;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i3 < size2) {
                C5911ly1 c5911ly2 = (C5911ly1) arrayList3.get(i3);
                interfaceC4258fm2 = (InterfaceC4258fm2) c5911ly2.O;
                abstractC5061im2 = (AbstractC5061im2) c5911ly2.P;
                abstractC5061im2.a = d();
                synchronized (AbstractC0757Hg2.b) {
                    abstractC5061im2.b = interfaceC4258fm2.d();
                    interfaceC4258fm2.f(abstractC5061im2);
                }
            }
        }
        if (arrayListC0 != null) {
            size = arrayListC0.size();
            while (i2 < size) {
                c5319jk1W.j((InterfaceC4258fm2) arrayListC0.get(i2));
            }
            arrayList4 = this.i;
            if (arrayList4 != null) {
                arrayListC0 = AbstractC6552oM.c0(arrayListC0, arrayList4);
            }
            this.i = arrayListC0;
        }
        return C0341Dg2.b;
    }

    public final void z(int i) {
        synchronized (AbstractC0757Hg2.b) {
            this.j = this.j.i(i);
        }
    }
}
