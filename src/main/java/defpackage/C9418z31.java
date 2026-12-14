package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: z31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9418z31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9418z31(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9418z31 c9418z31 = (C9418z31) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9418z31.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9418z31(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        C9561zb0.e(this.S);
        return UG2.a;
    }
}
