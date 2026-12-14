package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: q31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7007q31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9561zb0 S = C9561zb0.a;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7007q31(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7007q31 c7007q31 = (C7007q31) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7007q31.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7007q31(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.getClass();
        C9561zb0.e(this.T);
        return UG2.a;
    }
}
