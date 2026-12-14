package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: cK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3331cK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3331cK(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C3331cK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3331cK(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        do {
            QK qk = QK.a;
            this.T.setValue(Boolean.valueOf(QK.d() || MayaForegroundService.U6.O.getValue() != null));
            this.S = 1;
        } while (R03.b(1000L, this) != xu);
        return xu;
    }
}
