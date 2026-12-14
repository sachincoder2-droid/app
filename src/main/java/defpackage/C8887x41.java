package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: x41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8887x41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8887x41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8887x41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8887x41(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                if (this.T.e0) {
                    mayaForegroundService = this.T;
                    if (mayaForegroundService.P == null && mayaForegroundService.g0 == null) {
                        mayaForegroundService.J3();
                    }
                }
                return UG2.a;
            }
            Gg3.i(obj);
            C4522gl2 c4522gl2 = new C4522gl2(this.T.getApplicationContext());
            C8619w41 c8619w41 = new C8619w41(2, null);
            this.S = 1;
            obj = C4522gl2.c(c4522gl2, 6000L, c8619w41, this);
            if (obj == xu) {
                return xu;
            }
            AbstractC2644Zk2 abstractC2644Zk2 = (AbstractC2644Zk2) obj;
            this.T.C4 = false;
            if (abstractC2644Zk2 instanceof C2332Wk2) {
                AbstractC3806e6.c("APPLOCK SOS words heard with the wake word off - starting a session");
                MayaForegroundService.h1(this.T, ((C2332Wk2) abstractC2644Zk2).a);
            } else if (abstractC2644Zk2 instanceof C2540Yk2) {
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.v("APPLOCK SOS ears unavailable (", ((C2540Yk2) abstractC2644Zk2).a, ") - a session instead, SOS must not be lost");
                MayaForegroundService.h1(this.T, null);
            } else if (AbstractC2894ag3.b(abstractC2644Zk2, C2436Xk2.a)) {
                AbstractC3806e6.c("APPLOCK no SOS words - back to standby");
                this.S = 2;
                if (R03.b(200L, this) == xu) {
                    return xu;
                }
                if (this.T.e0) {
                    mayaForegroundService = this.T;
                    if (mayaForegroundService.P == null) {
                        mayaForegroundService.J3();
                    }
                }
            }
            return UG2.a;
        } catch (Throwable th) {
            this.T.C4 = false;
            throw th;
        }
    }
}
