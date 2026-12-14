package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: h92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4628h92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ C7328rF0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4628h92(Context context, S72 s72, C7328rF0 c7328rF0, C1591Ph1 c1591Ph1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = s72;
        this.V = c7328rF0;
        this.W = c1591Ph1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4628h92) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4628h92(this.T, this.U, this.V, (C1591Ph1) this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = Dg3.l(this.T, this.U, this.V, "wizard", this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.W.a();
        }
        return UG2.a;
    }
}
