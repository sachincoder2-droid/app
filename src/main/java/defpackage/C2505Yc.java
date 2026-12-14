package defpackage;

/* JADX INFO: renamed from: Yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2505Yc {
    public final UF2 a;
    public final Object b;
    public final C9570zd c;
    public final C9126xy1 d;
    public final C9126xy1 e;
    public final C0252Ck1 f;
    public final C0149Bk2 g;
    public final AbstractC0430Ed h;
    public final AbstractC0430Ed i;
    public final AbstractC0430Ed j;
    public final AbstractC0430Ed k;

    public C2505Yc(Object obj, UF2 uf2, Object obj2) {
        this.a = uf2;
        this.b = obj2;
        C9570zd c9570zd = new C9570zd(uf2, obj, null, 60);
        this.c = c9570zd;
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.d = T03.h(bool, h53);
        this.e = T03.h(obj, h53);
        this.f = new C0252Ck1();
        this.g = new C0149Bk2(obj2, 3);
        AbstractC0430Ed abstractC0430Ed = c9570zd.Q;
        boolean z = abstractC0430Ed instanceof C0014Ad;
        AbstractC0430Ed abstractC0430Ed2 = z ? PU0.e : abstractC0430Ed instanceof C0118Bd ? PU0.f : abstractC0430Ed instanceof C0222Cd ? PU0.g : PU0.h;
        this.h = abstractC0430Ed2;
        AbstractC0430Ed abstractC0430Ed3 = z ? PU0.a : abstractC0430Ed instanceof C0118Bd ? PU0.b : abstractC0430Ed instanceof C0222Cd ? PU0.c : PU0.d;
        this.i = abstractC0430Ed3;
        this.j = abstractC0430Ed2;
        this.k = abstractC0430Ed3;
    }

    public static final Object a(C2505Yc c2505Yc, Object obj) {
        AbstractC0430Ed abstractC0430Ed = c2505Yc.h;
        AbstractC0430Ed abstractC0430Ed2 = c2505Yc.j;
        boolean zB = AbstractC2894ag3.b(abstractC0430Ed2, abstractC0430Ed);
        AbstractC0430Ed abstractC0430Ed3 = c2505Yc.k;
        if (zB && AbstractC2894ag3.b(abstractC0430Ed3, c2505Yc.i)) {
            return obj;
        }
        UF2 uf2 = c2505Yc.a;
        AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) uf2.a.k(obj);
        int iB = abstractC0430Ed4.b();
        boolean z = false;
        for (int i = 0; i < iB; i++) {
            if (abstractC0430Ed4.a(i) < abstractC0430Ed2.a(i) || abstractC0430Ed4.a(i) > abstractC0430Ed3.a(i)) {
                abstractC0430Ed4.e(AbstractC9316yf3.h(abstractC0430Ed4.a(i), abstractC0430Ed2.a(i), abstractC0430Ed3.a(i)), i);
                z = true;
            }
        }
        return z ? uf2.b.k(abstractC0430Ed4) : obj;
    }

    public static final void b(C2505Yc c2505Yc) {
        C9570zd c9570zd = c2505Yc.c;
        c9570zd.Q.d();
        c9570zd.R = Long.MIN_VALUE;
        c2505Yc.d.setValue(Boolean.FALSE);
    }

    public static Object c(C2505Yc c2505Yc, Object obj, InterfaceC9302yd interfaceC9302yd, A1 a1, InterfaceC4174fU interfaceC4174fU, int i) {
        if ((i & 2) != 0) {
            interfaceC9302yd = c2505Yc.g;
        }
        InterfaceC9302yd interfaceC9302yd2 = interfaceC9302yd;
        Object objK = c2505Yc.a.b.k(c2505Yc.c.Q);
        if ((i & 8) != 0) {
            a1 = null;
        }
        Object objD = c2505Yc.d();
        UF2 uf2 = c2505Yc.a;
        return C0252Ck1.a(c2505Yc.f, new C2297Wc(c2505Yc, objK, new C1856Rv2(interfaceC9302yd2, uf2, objD, obj, (AbstractC0430Ed) uf2.a.k(objK)), c2505Yc.c.R, a1, null), interfaceC4174fU);
    }

    public final Object d() {
        return this.c.P.getValue();
    }

    public final Object e(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Object objA = C0252Ck1.a(this.f, new C2401Xc(this, obj, null, 0), interfaceC4174fU);
        return objA == XU.O ? objA : UG2.a;
    }

    public /* synthetic */ C2505Yc(Object obj, UF2 uf2, Object obj2, int i) {
        this(obj, uf2, (i & 4) != 0 ? null : obj2);
    }
}
