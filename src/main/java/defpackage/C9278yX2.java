package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: yX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9278yX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ CL1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9278yX2(Context context, CL1 cl1, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = cl1;
        this.V = str;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9278yX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9278yX2(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C9010xX2 c9010xX2 = new C9010xX2(this.T, this.U, this.V, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c9010xX2, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        interfaceC6123mk1.setValue(Integer.valueOf(((Number) interfaceC6123mk1.getValue()).intValue() + 1));
        return UG2.a;
    }
}
