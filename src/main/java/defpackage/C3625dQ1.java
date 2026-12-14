package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: dQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3625dQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ BB0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3625dQ1(Context context, BB0 bb0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = bb0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3625dQ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3625dQ1 c3625dQ1 = new C3625dQ1(this.U, this.V, interfaceC4174fU);
        c3625dQ1.T = obj;
        return c3625dQ1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C4428gQ1 c4428gQ1 = C4428gQ1.a;
            this.S = 1;
            if (C4428gQ1.a(wu, this.U, this.V, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
