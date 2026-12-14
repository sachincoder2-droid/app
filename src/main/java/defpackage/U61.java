package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class U61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((U61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new U61(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C5109iz c5109iz = this.T.T;
            if (c5109iz == null || c5109iz.l != null) {
                return ug2;
            }
            this.S = 1;
            AX ax = AbstractC5651l00.a;
            Object objH = AbstractC5030if3.h(AbstractC8996xU0.a, new C4307fz(c5109iz, null), this);
            if (objH != xu) {
                objH = ug2;
            }
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2544Yl2 c2544Yl2 = MayaForegroundService.I6;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        if (this.T.Z) {
            MayaForegroundService mayaForegroundService = this.T;
            if (mayaForegroundService.P == null && !mayaForegroundService.e0) {
                this.T.Z = false;
                if (this.T.d0) {
                    this.T.d2("after the assistant pick", false, false);
                } else {
                    this.T.w3("scanner closed");
                }
            }
        }
        return ug2;
    }
}
