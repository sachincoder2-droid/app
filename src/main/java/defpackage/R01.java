package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: loaded from: classes.dex */
public final class R01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ I01 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R01(I01 i01, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i01;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R01) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        R01 r01 = new R01(this.T, interfaceC4174fU);
        r01.S = obj;
        return r01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            ((BrowserActivity) this.T).finish();
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
