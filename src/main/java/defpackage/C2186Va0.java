package defpackage;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: renamed from: Va0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2186Va0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2186Va0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2186Va0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2186Va0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C9561zb0 c9561zb0 = C9561zb0.a;
            C9561zb0.e(context);
            if (!C9561zb0.d()) {
                return EnumC3195bo1.O;
            }
            if (!AbstractC6078mb0.g(context)) {
                return EnumC3195bo1.P;
            }
            AX ax = AbstractC5651l00.a;
            C2082Ua0 c2082Ua0 = new C2082Ua0(context, null);
            this.S = 1;
            obj = AbstractC5030if3.h(ax, c2082Ua0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (obj == null) {
            return EnumC3195bo1.Q;
        }
        Object systemService = context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
            return EnumC3195bo1.R;
        }
        return null;
    }
}
