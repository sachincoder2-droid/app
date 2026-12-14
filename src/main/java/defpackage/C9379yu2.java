package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: yu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9379yu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ List W;
    public final /* synthetic */ List X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9379yu2(List list, Context context, List list2, List list3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = list;
        this.V = context;
        this.W = list2;
        this.X = list3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9379yu2) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9379yu2 c9379yu2 = new C9379yu2(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c9379yu2.T = obj;
        return c9379yu2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9229yL1 c9229yL1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9229yL1 c9229yL2 = (C9229yL1) this.T;
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C9111xu2 c9111xu2 = new C9111xu2(this.U, this.V, this.W, this.X, null);
            this.T = c9229yL2;
            this.S = 1;
            Object objH = AbstractC5030if3.h(executorC8203uX, c9111xu2, this);
            if (objH == xu) {
                return xu;
            }
            c9229yL1 = c9229yL2;
            obj = objH;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9229yL1 = (C9229yL1) this.T;
            Gg3.i(obj);
        }
        c9229yL1.setValue(obj);
        return UG2.a;
    }
}
