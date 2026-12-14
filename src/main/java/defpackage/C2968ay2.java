package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ay2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2968ay2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2968ay2(Context context, Context context2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = context2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2968ay2 c2968ay2 = (C2968ay2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2968ay2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2968ay2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3770dy2 c3770dy2 = C3770dy2.a;
        C3770dy2.e(this.S, this.T);
        return UG2.a;
    }
}
