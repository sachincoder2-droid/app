package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class RY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5398k30 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RY0(C5398k30 c5398k30, String str, WU wu, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5398k30;
        this.T = str;
        this.U = wu;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        RY0 ry0 = (RY0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        ry0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RY0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S.c() || AbstractC2894ag3.b(this.T, "settings")) {
            AbstractC5030if3.f(this.U, null, 0, new QY0(this.V, null), 3);
        }
        return UG2.a;
    }
}
