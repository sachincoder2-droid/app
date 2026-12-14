package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: t61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7825t61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ZO0 T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7825t61(ZO0 zo0, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = zo0;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7825t61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7825t61(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2544Yl2 c2544Yl2 = MayaForegroundService.h6;
            EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.P;
            c2544Yl2.getClass();
            c2544Yl2.j(null, enumC5004ia1);
            long j = this.T.c;
            this.S = 1;
            if (R03.b(j, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean z = this.U.o2;
        UG2 ug2 = UG2.a;
        if (z) {
            return ug2;
        }
        C3937eb1 c3937eb1 = this.U.P;
        if (c3937eb1 != null) {
            c3937eb1.F0(true);
        }
        MayaForegroundService mayaForegroundService = this.U;
        mayaForegroundService.P = null;
        MayaForegroundService.G3(mayaForegroundService, true, false, 2);
        return ug2;
    }
}
