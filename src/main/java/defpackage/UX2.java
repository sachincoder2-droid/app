package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class UX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaAccessibilityService T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UX2(MayaAccessibilityService mayaAccessibilityService, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaAccessibilityService;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new UX2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C0675Gm0 c0675Gm0 = C0675Gm0.Y;
            MayaAccessibilityService mayaAccessibilityService = this.T;
            C2413Xf c2413Xf = new C2413Xf(mayaAccessibilityService, 10);
            this.S = 1;
            obj = c0675Gm0.X(mayaAccessibilityService, c2413Xf, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("YT background ad=" + ((EnumC6357nd1) obj) + " after_ms=" + (System.currentTimeMillis() - this.U));
        return UG2.a;
    }
}
