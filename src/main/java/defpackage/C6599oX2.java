package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: oX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6599oX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C2837aU0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6599oX2(Context context, C2837aU0 c2837aU0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c2837aU0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6599oX2 c6599oX2 = (C6599oX2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6599oX2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6599oX2 c6599oX2 = new C6599oX2(this.T, this.U, interfaceC4174fU);
        c6599oX2.S = obj;
        return c6599oX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C3907eU0.h.l(this.T).d(this.U.a);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
