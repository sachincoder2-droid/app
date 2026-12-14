package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class RE2 {
    public static final /* synthetic */ int a = 0;

    static {
        AbstractC3969eh3.a(C8823wp2.i0);
    }

    public static final JE2 a(OE2 oe2, UF2 uf2, String str, C7639sQ c7639sQ, int i, int i2) {
        IE2 ie2;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i3 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && c7639sQ.g(oe2)) || (i & 6) == 4;
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (z2 || objQ == obj) {
            objQ = new JE2(oe2, uf2, str);
            c7639sQ.l0(objQ);
        }
        JE2 je2 = (JE2) objQ;
        if ((i3 <= 4 || !c7639sQ.g(oe2)) && (i & 6) != 4) {
            z = false;
        }
        boolean zI = c7639sQ.i(je2) | z;
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == obj) {
            objQ2 = new C2080Tz2(8, oe2, je2);
            c7639sQ.l0(objQ2);
        }
        A03.a(je2, (InterfaceC0139Bi0) objQ2, c7639sQ);
        if (oe2.g() && (ie2 = (IE2) je2.b.getValue()) != null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = ie2.Q;
            OE2 oe3 = je2.c;
            ie2.O.f(interfaceC0139Bi0.k(oe3.f().a()), ie2.Q.k(oe3.f().c()), (InterfaceC1262Md0) ie2.P.k(oe3.f()));
        }
        return je2;
    }

    public static final ME2 b(OE2 oe2, Object obj, Object obj2, InterfaceC1262Md0 interfaceC1262Md0, UF2 uf2, C7639sQ c7639sQ, int i) {
        boolean zG = c7639sQ.g(oe2);
        Object objQ = c7639sQ.Q();
        Object obj3 = C6300nQ.a;
        if (zG || objQ == obj3) {
            AbstractC0430Ed abstractC0430Ed = (AbstractC0430Ed) uf2.a.k(obj2);
            abstractC0430Ed.d();
            objQ = new ME2(oe2, obj, abstractC0430Ed, uf2);
            c7639sQ.l0(objQ);
        }
        ME2 me2 = (ME2) objQ;
        if (oe2.g()) {
            me2.f(obj, obj2, interfaceC1262Md0);
        } else {
            me2.g(obj2, interfaceC1262Md0);
        }
        boolean zG2 = c7639sQ.g(oe2) | c7639sQ.g(me2);
        Object objQ2 = c7639sQ.Q();
        if (zG2 || objQ2 == obj3) {
            objQ2 = new C2080Tz2(9, oe2, me2);
            c7639sQ.l0(objQ2);
        }
        A03.a(me2, (InterfaceC0139Bi0) objQ2, c7639sQ);
        return me2;
    }

    public static final OE2 c(Object obj, String str, C7639sQ c7639sQ, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = new OE2(new C7195qk1(obj), null, str);
            c7639sQ.l0(objQ);
        }
        OE2 oe2 = (OE2) objQ;
        oe2.a(obj, c7639sQ, (i & 8) | 48 | (i & 14));
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = new C8463vV(oe2, 2);
            c7639sQ.l0(objQ2);
        }
        A03.a(oe2, (InterfaceC0139Bi0) objQ2, c7639sQ);
        return oe2;
    }
}
