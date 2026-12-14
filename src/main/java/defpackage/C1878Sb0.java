package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Sb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1878Sb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1878Sb0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1878Sb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1878Sb0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        C9561zb0.e(this.S);
        C3669db0 c3669db0 = AbstractC6078mb0.a;
        AbstractC6078mb0.g(this.S);
        return C9561zb0.j;
    }
}
