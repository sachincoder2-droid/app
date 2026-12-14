package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ha1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0732Ha1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3937eb1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0732Ha1(C3937eb1 c3937eb1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C0732Ha1 c0732Ha1 = (C0732Ha1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c0732Ha1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0732Ha1 c0732Ha1 = new C0732Ha1(this.T, this.U, interfaceC4174fU);
        c0732Ha1.S = obj;
        return c0732Ha1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3937eb1 c3937eb1 = this.T;
        String str = this.U;
        try {
            C1799Rh1 c1799Rh1 = C1799Rh1.Z;
            Context context = c3937eb1.a;
            FU0 fu0 = C1200Ln1.a;
            c1799Rh1.s(context, C1200Ln1.f(str, c3937eb1.M.f).a);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
