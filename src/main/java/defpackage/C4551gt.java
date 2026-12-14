package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: renamed from: gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4551gt extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ BrowserActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4551gt(BrowserActivity browserActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = browserActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4551gt c4551gt = (C4551gt) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4551gt.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4551gt(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AbstractC3672db3.c(this.S, null);
        return UG2.a;
    }
}
