package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JE2 {
    public final UF2 a;
    public final C9126xy1 b = T03.h(null, H53.Y);
    public final /* synthetic */ OE2 c;

    public JE2(OE2 oe2, UF2 uf2, String str) {
        this.c = oe2;
        this.a = uf2;
    }

    public final IE2 a(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        C9126xy1 c9126xy1 = this.b;
        IE2 ie2 = (IE2) c9126xy1.getValue();
        OE2 oe2 = this.c;
        if (ie2 == null) {
            Object objK = interfaceC0139Bi1.k(oe2.c());
            Object objK2 = interfaceC0139Bi1.k(oe2.c());
            UF2 uf2 = this.a;
            AbstractC0430Ed abstractC0430Ed = (AbstractC0430Ed) uf2.a.k(objK2);
            abstractC0430Ed.d();
            ME2 me2 = new ME2(oe2, objK, abstractC0430Ed, uf2);
            ie2 = new IE2(this, me2, interfaceC0139Bi0, interfaceC0139Bi1);
            c9126xy1.setValue(ie2);
            oe2.i.add(me2);
        }
        ie2.Q = interfaceC0139Bi1;
        ie2.P = interfaceC0139Bi0;
        ie2.c(oe2.f());
        return ie2;
    }
}
