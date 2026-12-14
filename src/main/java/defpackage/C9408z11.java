package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: z11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9408z11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3004b6 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9408z11(C3004b6 c3004b6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3004b6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9408z11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9408z11(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(6000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C3004b6 c3004b6 = this.T;
        if (c3004b6 != null) {
            C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
            C3004b6 c3004b7 = (C3004b6) c2544Yl2.getValue();
            if (AbstractC2894ag3.b(c3004b7 != null ? c3004b7.a : null, c3004b6.a)) {
                c2544Yl2.i(null);
            }
        }
        return UG2.a;
    }
}
