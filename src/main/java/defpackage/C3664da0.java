package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: da0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3664da0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C8322uy1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3664da0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3664da0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3664da0(interfaceC4174fU, this.U, this.V, this.W, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3396ca0 c3396ca0 = new C3396ca0(null, this.U, this.V, this.W, this.T);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c3396ca0, this) == xu) {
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
