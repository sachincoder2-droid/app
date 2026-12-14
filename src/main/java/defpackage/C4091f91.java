package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: f91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4091f91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4091f91(long j, InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4091f91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4091f91(this.U, interfaceC4174fU, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(8000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        GD0 gd0 = MayaForegroundService.T5;
        this.T.V3(this.U);
        return UG2.a;
    }
}
