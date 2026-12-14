package defpackage;

/* JADX INFO: renamed from: j01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5116j01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5116j01) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5116j01 c5116j01 = new C5116j01(2, interfaceC4174fU);
        c5116j01.T = obj;
        return c5116j01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C4850i01 c4850i01 = new C4850i01(null);
            this.S = 1;
            if (c3738dq2.Q0(c4850i01, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
