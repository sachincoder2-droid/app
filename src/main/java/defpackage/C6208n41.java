package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: n41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6208n41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C5706lB1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6208n41(MayaForegroundService mayaForegroundService, C5706lB1 c5706lB1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = c5706lB1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6208n41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6208n41(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MayaForegroundService mayaForegroundService = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C4133fJ2 c4133fJ2 = C4133fJ2.a;
                C4133fJ2.b.incrementAndGet();
                C2544Yl2 c2544Yl2 = MayaForegroundService.t6;
                Boolean bool = Boolean.TRUE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                String str = this.U.c;
                this.S = 1;
                obj = MayaForegroundService.H0(this, mayaForegroundService, str);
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
            if (vo2 instanceof TO2) {
                TO2 to2 = (TO2) vo2;
                mayaForegroundService.X2(new C3307cE(NK.h(AbstractC2868ab2.b("✓ Bhej diya — '", to2.a, "' ki chat me, "), to2.b, " me."), true, false));
            } else if (vo2 instanceof SO2) {
                mayaForegroundService.X2(new C3307cE(((SO2) vo2).a, true, false));
            } else if (vo2 instanceof PO2) {
                mayaForegroundService.X2(new C3307cE("Ye reply abhi-abhi bheja ja chuka hai — dobara NAHI bheja.", true, false));
            } else {
                mayaForegroundService.X2(new C3307cE("Preview purana ho gaya tha, isliye bheja NAHI. Dobara likho, main phir se dikha dungi.", true, false));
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
