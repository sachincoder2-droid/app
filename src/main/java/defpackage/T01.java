package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: loaded from: classes.dex */
public final class T01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ I01 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T01(I01 i01, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = i01;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        T01 t01 = (T01) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        t01.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new T01(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((BrowserActivity) this.S).w(this.T);
        return UG2.a;
    }
}
