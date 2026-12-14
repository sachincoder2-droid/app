package defpackage;

import com.getmaya.android.tapsend.TapSendActivity;

/* JADX INFO: renamed from: Eu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0501Eu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ TapSendActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0501Eu2(TapSendActivity tapSendActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = tapSendActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0501Eu2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0501Eu2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC8368v73.d(this.S.getApplicationContext());
    }
}
