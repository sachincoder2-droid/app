package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GX implements InterfaceC6462o12 {
    public final InterfaceC0139Bi0 a;
    public final FX b = new FX(this);
    public final C0148Bk1 c = new C0148Bk1();
    public final C9126xy1 d;
    public final C9126xy1 e;
    public final C9126xy1 f;

    public GX(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = interfaceC0139Bi0;
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.d = T03.h(bool, h53);
        this.e = T03.h(bool, h53);
        this.f = T03.h(bool, h53);
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean b() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final Object c(EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC8746wY2.h(new EX(this, enumC8802wk1, interfaceC0555Fi0, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }

    @Override // defpackage.InterfaceC6462o12
    public final float e(float f) {
        return ((Number) this.a.k(Float.valueOf(f))).floatValue();
    }
}
