package defpackage;

/* JADX INFO: renamed from: k30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5398k30 {
    public final C9274yW2 a;
    public final C9126xy1 b = T03.h(null, H53.Y);

    public C5398k30(EnumC5666l30 enumC5666l30, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = new C9274yW2(enumC5666l30, C5120j10.X, new C8864x(this, 22), AbstractC7203qm1.c, interfaceC0139Bi0);
    }

    public static Object a(C5398k30 c5398k30, EnumC5666l30 enumC5666l30, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        RF2 rf2 = AbstractC7203qm1.c;
        float fH = ((C8054ty1) c5398k30.a.k).h();
        c5398k30.getClass();
        Object objB = c5398k30.a.b(enumC5666l30, EnumC8802wk1.O, new C5130j30(c5398k30, fH, rf2, null), interfaceC4174fU);
        return objB == XU.O ? objB : UG2.a;
    }

    public final Object b(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        Object objA = a(this, EnumC5666l30.O, interfaceC4174fU);
        return objA == XU.O ? objA : UG2.a;
    }

    public final boolean c() {
        return ((EnumC5666l30) ((C9126xy1) this.a.g).getValue()) == EnumC5666l30.P;
    }

    public final Object d(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        Object objA = a(this, EnumC5666l30.P, interfaceC4174fU);
        return objA == XU.O ? objA : UG2.a;
    }
}
