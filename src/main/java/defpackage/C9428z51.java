package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: z51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9428z51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9428z51(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9428z51 c9428z51 = (C9428z51) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9428z51.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9428z51(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3937eb1 c3937eb1 = this.S.P;
        if (c3937eb1 != null) {
            AO2 ao2 = c3937eb1.g0;
            if (ao2.l) {
                boolean z = ao2.N0 != null;
                if (z) {
                    ao2.L0();
                }
                ao2.l = false;
                if (z) {
                    ao2.I0();
                }
            }
        }
        return UG2.a;
    }
}
