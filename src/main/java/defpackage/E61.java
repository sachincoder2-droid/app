package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E61(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((E61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new E61(interfaceC4174fU, this.U, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.v("DUET voice restart (", this.T, ")");
            this.U.p2 = null;
            C3937eb1 c3937eb1 = this.U.P;
            if (c3937eb1 != null) {
                List list = C3937eb1.y1;
                c3937eb1.F0(false);
            }
            this.U.P = null;
            this.S = 1;
            if (R03.b(800L, this) == xu) {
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
        MayaForegroundService.G3(this.U, true, false, 2);
        return ug2;
    }
}
