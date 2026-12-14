package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: m41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5940m41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5940m41(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5940m41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5940m41(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C5706lB1 c5706lB1 = null;
        MayaForegroundService mayaForegroundService = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                StringBuilder sb = new StringBuilder("↩ ");
                String str = this.U;
                sb.append(str);
                C3307cE c3307cE = new C3307cE(sb.toString(), false, false);
                GD0 gd0 = MayaForegroundService.T5;
                mayaForegroundService.X2(c3307cE);
                C2544Yl2 c2544Yl2 = MayaForegroundService.t6;
                Boolean bool = Boolean.TRUE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                this.S = 1;
                obj = MayaForegroundService.n0(mayaForegroundService, str, null, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            VO2 vo2 = (VO2) obj;
            C2544Yl2 c2544Yl3 = MayaForegroundService.t6;
            Boolean bool2 = Boolean.FALSE;
            c2544Yl3.getClass();
            c2544Yl3.j(null, bool2);
            if (vo2 instanceof RO2) {
                c5706lB1 = ((RO2) vo2).a;
            } else if (vo2 instanceof UO2) {
                c5706lB1 = ((UO2) vo2).a;
            }
            if (c5706lB1 != null) {
                StringBuilder sb2 = new StringBuilder("↩ '");
                sb2.append(c5706lB1.a);
                sb2.append("' ko ");
                sb2.append(c5706lB1.b);
                sb2.append(" me jayega.\n\nMatlab: ");
                mayaForegroundService.X2(new C3307cE(NK.h(sb2, c5706lB1.e, "\n\nNeeche **Bhejo** dabao — tab tak kuch bheja NAHI hai."), true, false));
            } else if (vo2 instanceof SO2) {
                mayaForegroundService.X2(new C3307cE(((SO2) vo2).a, true, false));
            } else {
                mayaForegroundService.X2(new C3307cE("Reply taiyar nahi ho paaya — dobara likho.", true, false));
            }
            return UG2.a;
        } catch (Throwable th) {
            C2544Yl2 c2544Yl4 = MayaForegroundService.t6;
            Boolean bool3 = Boolean.FALSE;
            c2544Yl4.getClass();
            c2544Yl4.j(null, bool3);
            throw th;
        }
    }
}
