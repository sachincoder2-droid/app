package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: tU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7924tU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7924tU0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7924tU0 c7924tU0 = (C7924tU0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7924tU0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7924tU0 c7924tU0 = new C7924tU0(this.T, interfaceC4174fU);
        c7924tU0.S = obj;
        return c7924tU0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C3626dQ2.a.e(this.T);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
