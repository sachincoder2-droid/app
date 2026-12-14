package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: e91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3823e91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3823e91(MayaForegroundService mayaForegroundService, long j, long j2, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = j;
        this.V = j2;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3823e91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3823e91(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        XU xu = XU.O;
        int i2 = this.S;
        if (i2 == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(25000L, this) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        long j = this.T.H4;
        long j2 = this.U;
        UG2 ug2 = UG2.a;
        if (j == j2 && !this.T.e0) {
            MayaForegroundService mayaForegroundService = this.T;
            C3937eb1 c3937eb1 = mayaForegroundService.P;
            long j3 = this.U;
            long j4 = this.V;
            long j5 = mayaForegroundService.S0;
            long j6 = this.T.K4;
            long j7 = this.T.L4;
            boolean z = this.T.Y0 || (c3937eb1 != null && c3937eb1.g0.i0());
            int i3 = this.W;
            if (j5 >= j3 || z) {
                i = 1;
            } else {
                i = ((j6 >= j4 || j7 >= j4) && i3 < 2) ? 2 : 3;
            }
            int iC = AbstractC0094Ax.C(i);
            if (iC == 1) {
                String str = this.T.L4 >= this.V ? "the ears switched" : "socket dropped";
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("WAKE follow-up window restarted — " + str + " inside it (n=" + (this.W + 1) + ")");
                this.T.g4(this.W + 1);
            } else {
                if (iC != 2 || c3937eb1 == null) {
                    return ug2;
                }
                AbstractC3806e6.c("WAKE no follow-up in 25s — back to standby");
                if (this.T.J4 == this.U) {
                    AbstractC3806e6.c("KILL auto resume unanswered in 25s — back to standby");
                }
                this.T.g2();
            }
        }
        return ug2;
    }
}
