package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: g61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4344g61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4344g61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4344g61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4344g61(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(600000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean z = this.T.P3;
        UG2 ug2 = UG2.a;
        if (z && !this.T.J2 && !this.T.o2 && this.T.P == null) {
            AbstractC3806e6.c("LIVE park -> standby (no network for 10 min)");
            this.T.P3 = false;
            this.T.p2 = null;
            if (this.T.d0 && this.T.x2()) {
                this.T.A1(MayaForegroundService.Y5);
            } else {
                this.T.w3("no network");
            }
        }
        return ug2;
    }
}
