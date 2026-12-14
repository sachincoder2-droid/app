package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ht1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4821ht1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1396Nk2 S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4821ht1(C1396Nk2 c1396Nk2, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1396Nk2;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4821ht1 c4821ht1 = (C4821ht1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4821ht1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4821ht1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Context context = this.T;
        Gg3.i(obj);
        C1396Nk2 c1396Nk2 = this.S;
        c1396Nk2.b = 1.0f;
        c1396Nk2.a.setValue(EnumC0773Hk2.T);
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
        return UG2.a;
    }
}
