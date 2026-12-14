package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: uZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8212uZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8212uZ0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8212uZ0 c8212uZ0 = (C8212uZ0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8212uZ0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8212uZ0(interfaceC4174fU, this.T, this.U, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Context context = this.S;
        Gg3.i(obj);
        if (U7.l(this.T) && !((Boolean) this.U.getValue()).booleanValue()) {
            C2544Yl2 c2544Yl2 = C9106xt1.a;
            try {
                z = context.getApplicationContext().getSharedPreferences("maya_first_run", 0).getBoolean("welcome_setup_shown", false);
            } catch (Exception unused) {
                z = false;
            }
            boolean zG = C9106xt1.g(context, new C0184Bt1(EnumC9374yt1.HOME_HELLO, null, 0, 6));
            if (z && !zG) {
                C9106xt1.a(context, EnumC9642zt1.X, 0, null, 12);
            }
        }
        return UG2.a;
    }
}
