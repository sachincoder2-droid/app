package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Kc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1052Kc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2195Vc1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1052Kc1(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C1052Kc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1052Kc1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ZN1 zn1 = MayaForegroundService.b7;
            C0324Dc1 c0324Dc1 = new C0324Dc1(this.T, 4);
            this.S = 1;
            if (zn1.O.b(c0324Dc1, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
