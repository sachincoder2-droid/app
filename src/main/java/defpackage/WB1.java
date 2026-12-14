package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class WB1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ EnumC4104fC1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WB1(boolean z, Context context, EnumC4104fC1 enumC4104fC1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z;
        this.T = context;
        this.U = enumC4104fC1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        WB1 wb1 = (WB1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        wb1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WB1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S) {
            C1590Ph0 c1590Ph0 = C1590Ph0.a;
            Context context = this.T;
            String str = this.U.O;
            Context applicationContext = context.getApplicationContext();
            synchronized (C1590Ph0.c) {
                C2020Tk2 c2020Tk2 = C1590Ph0.d;
                if (c2020Tk2 == null || !c2020Tk2.c()) {
                    C1590Ph0.e = "";
                    C1590Ph0.d = AbstractC5030if3.f(C1590Ph0.b, null, 0, new C0655Gh0(null, applicationContext, str), 3);
                }
            }
        }
        return UG2.a;
    }
}
