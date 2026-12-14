package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Qs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1739Qs1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1739Qs1(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1739Qs1 c1739Qs1 = (C1739Qs1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1739Qs1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1739Qs1 c1739Qs1 = new C1739Qs1(this.T, interfaceC4174fU);
        c1739Qs1.S = obj;
        return c1739Qs1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C2363Ws1.a.o(this.T);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
