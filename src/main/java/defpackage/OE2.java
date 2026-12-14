package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OE2 {
    public final C7195qk1 a;
    public final OE2 b;
    public final String c;
    public final C9126xy1 d;
    public final C9126xy1 e;
    public final C8590vy1 f;
    public final C8590vy1 g;
    public final C9126xy1 h;
    public final C2628Zg2 i;
    public final C2628Zg2 j;
    public final C9126xy1 k;

    public OE2(C7195qk1 c7195qk1, OE2 oe2, String str) {
        this.a = c7195qk1;
        this.b = oe2;
        this.c = str;
        Object objC = c();
        H53 h53 = H53.Y;
        this.d = T03.h(objC, h53);
        this.e = T03.h(new LE2(c(), c()), h53);
        this.f = S03.e(0L);
        this.g = S03.e(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.h = T03.h(bool, h53);
        this.i = new C2628Zg2();
        this.j = new C2628Zg2();
        this.k = T03.h(bool, h53);
        T03.d(new C6623od(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    public final void a(Object obj, C7639sQ c7639sQ, int i) {
        int i2;
        Object objQ;
        C6536oI c6536oI;
        WU wu;
        boolean zI;
        Object objQ2;
        c7639sQ.d0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c7639sQ.g(obj) : c7639sQ.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (g()) {
            c7639sQ.b0(1823992347);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(1822507602);
            l(obj);
            if (AbstractC2894ag3.b(obj, c())) {
                if ((this.g.h() != Long.MIN_VALUE) || ((Boolean) this.h.getValue()).booleanValue()) {
                    c7639sQ.b0(1822738893);
                    objQ = c7639sQ.Q();
                    c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                    }
                    wu = ((DQ) objQ).O;
                    zI = c7639sQ.i(wu) | ((i2 & 112) == 32);
                    objQ2 = c7639sQ.Q();
                    if (zI) {
                        objQ2 = new C2080Tz2(6, (C3639dU) wu, this);
                        c7639sQ.l0(objQ2);
                    } else {
                        objQ2 = new C2080Tz2(6, (C3639dU) wu, this);
                        c7639sQ.l0(objQ2);
                    }
                    A03.b(wu, this, (InterfaceC0139Bi0) objQ2, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1823982427);
                    c7639sQ.r(false);
                }
            } else {
                c7639sQ.b0(1822738893);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                wu = ((DQ) objQ).O;
                zI = c7639sQ.i(wu) | ((i2 & 112) == 32);
                objQ2 = c7639sQ.Q();
                if (zI || objQ2 == c6536oI) {
                    objQ2 = new C2080Tz2(6, (C3639dU) wu, this);
                    c7639sQ.l0(objQ2);
                }
                A03.b(wu, this, (InterfaceC0139Bi0) objQ2, c7639sQ);
                c7639sQ.r(false);
            }
            c7639sQ.r(false);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(this, obj, i, 15);
        }
    }

    public final long b() {
        C2628Zg2 c2628Zg2 = this.i;
        int size = c2628Zg2.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((ME2) c2628Zg2.get(i)).X.h());
        }
        C2628Zg2 c2628Zg3 = this.j;
        int size2 = c2628Zg3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((OE2) c2628Zg3.get(i2)).b());
        }
        return jMax;
    }

    public final Object c() {
        return this.a.b.getValue();
    }

    public final boolean d() {
        C2628Zg2 c2628Zg2 = this.i;
        int size = c2628Zg2.size();
        for (int i = 0; i < size; i++) {
            ((ME2) c2628Zg2.get(i)).getClass();
        }
        C2628Zg2 c2628Zg3 = this.j;
        int size2 = c2628Zg3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((OE2) c2628Zg3.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        OE2 oe2 = this.b;
        return oe2 != null ? oe2.e() : this.f.h();
    }

    public final KE2 f() {
        return (KE2) this.e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        C8590vy1 c8590vy1 = this.g;
        long jH = c8590vy1.h();
        C7195qk1 c7195qk1 = this.a;
        if (jH == Long.MIN_VALUE) {
            c8590vy1.i(j);
            c7195qk1.a.setValue(Boolean.TRUE);
        } else if (!((Boolean) c7195qk1.a.getValue()).booleanValue()) {
            c7195qk1.a.setValue(Boolean.TRUE);
        }
        this.h.setValue(Boolean.FALSE);
        C2628Zg2 c2628Zg2 = this.i;
        int size = c2628Zg2.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            ME2 me2 = (ME2) c2628Zg2.get(i);
            boolean zBooleanValue = ((Boolean) me2.S.getValue()).booleanValue();
            C9126xy1 c9126xy1 = me2.S;
            if (!zBooleanValue) {
                long jC = z ? me2.c().c() : j;
                me2.V.setValue(me2.c().b(jC));
                me2.W = me2.c().f(jC);
                if (me2.c().g(jC)) {
                    c9126xy1.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c9126xy1.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        C2628Zg2 c2628Zg3 = this.j;
        int size2 = c2628Zg3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            OE2 oe2 = (OE2) c2628Zg3.get(i2);
            if (!AbstractC2894ag3.b(oe2.d.getValue(), oe2.c())) {
                oe2.h(j, z);
            }
            if (!AbstractC2894ag3.b(oe2.d.getValue(), oe2.c())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.g.i(Long.MIN_VALUE);
        C7195qk1 c7195qk1 = this.a;
        if (c7195qk1 instanceof C7195qk1) {
            c7195qk1.b.setValue(this.d.getValue());
        }
        if (this.b == null) {
            this.f.i(0L);
        }
        c7195qk1.a.setValue(Boolean.FALSE);
        C2628Zg2 c2628Zg2 = this.j;
        int size = c2628Zg2.size();
        for (int i = 0; i < size; i++) {
            ((OE2) c2628Zg2.get(i)).i();
        }
    }

    public final void j() {
        C2628Zg2 c2628Zg2 = this.i;
        int size = c2628Zg2.size();
        for (int i = 0; i < size; i++) {
            ((ME2) c2628Zg2.get(i)).T.i(-2.0f);
        }
        C2628Zg2 c2628Zg3 = this.j;
        int size2 = c2628Zg3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((OE2) c2628Zg3.get(i2)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.g.i(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        C7195qk1 c7195qk1 = this.a;
        c7195qk1.a.setValue(bool);
        boolean zG = g();
        C9126xy1 c9126xy1 = this.d;
        if (!zG || !AbstractC2894ag3.b(c(), obj) || !AbstractC2894ag3.b(c9126xy1.getValue(), obj2)) {
            if (!AbstractC2894ag3.b(c(), obj) && (c7195qk1 instanceof C7195qk1)) {
                c7195qk1.b.setValue(obj);
            }
            c9126xy1.setValue(obj2);
            this.k.setValue(Boolean.TRUE);
            this.e.setValue(new LE2(obj, obj2));
        }
        C2628Zg2 c2628Zg2 = this.j;
        int size = c2628Zg2.size();
        for (int i = 0; i < size; i++) {
            OE2 oe2 = (OE2) c2628Zg2.get(i);
            if (oe2.g()) {
                oe2.k(oe2.c(), oe2.d.getValue());
            }
        }
        C2628Zg2 c2628Zg3 = this.i;
        int size2 = c2628Zg3.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ME2) c2628Zg3.get(i2)).d();
        }
    }

    public final void l(Object obj) {
        C9126xy1 c9126xy1 = this.d;
        if (AbstractC2894ag3.b(c9126xy1.getValue(), obj)) {
            return;
        }
        this.e.setValue(new LE2(c9126xy1.getValue(), obj));
        if (!AbstractC2894ag3.b(c(), c9126xy1.getValue())) {
            this.a.b.setValue(c9126xy1.getValue());
        }
        c9126xy1.setValue(obj);
        if (this.g.h() == Long.MIN_VALUE) {
            this.h.setValue(Boolean.TRUE);
        }
        j();
    }

    public final String toString() {
        C2628Zg2 c2628Zg2 = this.i;
        int size = c2628Zg2.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((ME2) c2628Zg2.get(i)) + ", ";
        }
        return str;
    }
}
