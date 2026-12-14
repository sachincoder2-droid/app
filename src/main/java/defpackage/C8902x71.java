package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: x71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8902x71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8902x71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8902x71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8902x71 c8902x71 = new C8902x71(this.U, interfaceC4174fU);
        c8902x71.T = obj;
        return c8902x71;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0037 -> B:16:0x003a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
            if (AbstractC8746wY2.j(wu) || !this.U.j1) {
                return UG2.a;
            }
            this.T = wu;
            this.S = 1;
            if (R03.b(1000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        if (this.U.j1 && ((Boolean) MayaForegroundService.R6.getValue()).booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.U.Y0 && MayaForegroundService.h6.getValue() == EnumC5004ia1.Q && jCurrentTimeMillis - this.U.l1 > 800) {
                this.U.l1 = jCurrentTimeMillis;
                this.U.getClass();
                String strI2 = MayaForegroundService.I2("serviceCommentaryContinue", new C5911ly1[0]);
                if (strI2 != null && (c3937eb1 = this.U.P) != null) {
                    C3937eb1.z0(c3937eb1, strI2, false, false, 6);
                }
            }
        }
        if (AbstractC8746wY2.j(wu)) {
        }
        return UG2.a;
    }
}
