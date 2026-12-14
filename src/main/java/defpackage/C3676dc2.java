package defpackage;

/* JADX INFO: renamed from: dc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3676dc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5281jc2 S;
    public final /* synthetic */ YC T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3676dc2(C5281jc2 c5281jc2, YC yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5281jc2;
        this.T = yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3676dc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3676dc2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        YC yc = this.T;
        String str = yc.c;
        GD0 gd0 = C5281jc2.g;
        C5281jc2 c5281jc2 = this.S;
        c5281jc2.getClass();
        String strB = C5281jc2.b(yc);
        return strB == null ? "Ye skill abhi phone pe nahi pahunchi. Internet chalu rakh ke app ek baar band karke kholo, phir dobara Install dabao." : c5281jc2.f(strB, "store", yc.d);
    }
}
