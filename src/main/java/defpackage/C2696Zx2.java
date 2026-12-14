package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Zx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2696Zx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2696Zx2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2696Zx2 c2696Zx2 = (C2696Zx2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2696Zx2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2696Zx2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3770dy2 c3770dy2 = C3770dy2.a;
        C3770dy2.e(this.S, null);
        return UG2.a;
    }
}
