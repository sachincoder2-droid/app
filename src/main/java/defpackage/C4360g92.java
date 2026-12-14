package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: g92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4360g92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4360g92(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4360g92 c4360g92 = (C4360g92) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4360g92.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4360g92(interfaceC4174fU, this.T, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            interfaceC6123mk1.setValue(Boolean.TRUE);
            C3639dU c3639dU = AbstractC1698Qi0.a;
            AbstractC1698Qi0.b(this.S, "KEYGUIDE opened from=wizard reason=missing");
        }
        return UG2.a;
    }
}
