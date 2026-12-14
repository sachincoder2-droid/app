package defpackage;

/* JADX INFO: renamed from: Ug1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2107Ug1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2627Zg1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2107Ug1(C2627Zg1 c2627Zg1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2627Zg1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2107Ug1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2107Ug1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5746lL1 c5746lL1 = this.S.f;
        if (c5746lL1 != null) {
            return c5746lL1.d(this.T);
        }
        return null;
    }
}
