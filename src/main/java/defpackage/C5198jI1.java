package defpackage;

/* JADX INFO: renamed from: jI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5198jI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ X02 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5198jI1(X02 x02, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = x02;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5198jI1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5198jI1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            X02 x02 = this.T;
            int iH = x02.d.h();
            this.S = 1;
            Object objB = AbstractC8522vh3.b(x02, iH - x02.a.h(), new C0149Bk2(null, 7), this);
            if (objB != xu) {
                objB = ug2;
            }
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
