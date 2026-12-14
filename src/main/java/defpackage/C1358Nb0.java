package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: Nb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1358Nb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ C2628Zg2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1358Nb0(Context context, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = c3639dU;
        this.W = c2628Zg2;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1358Nb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1358Nb0(this.T, this.U, (C3639dU) this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1254Mb0 c1254Mb0 = new C1254Mb0(context, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c1254Mb0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        List list = AbstractC2190Vb0.b;
        this.U.setValue(Boolean.FALSE);
        AbstractC2190Vb0.e(this.V, this.W, context, this.X);
        return UG2.a;
    }
}
