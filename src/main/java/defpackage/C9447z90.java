package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: z90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9447z90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C7843tA T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9447z90(Context context, C7843tA c7843tA, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c7843tA;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9447z90 c9447z90 = (C9447z90) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9447z90.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9447z90(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        C9561zb0.e(this.S);
        this.T.e = C9561zb0.c();
        C3669db0 c3669db0 = AbstractC6078mb0.a;
        if (!AbstractC6078mb0.g(this.S)) {
            AbstractC6078mb0.c(this.S);
        }
        return UG2.a;
    }
}
