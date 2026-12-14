package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: iu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5091iu1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C5359ju1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5091iu1(Context context, C5359ju1 c5359ju1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c5359ju1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5091iu1) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5091iu1 c5091iu1 = new C5091iu1(this.U, this.V, interfaceC4174fU);
        c5091iu1.T = obj;
        return c5091iu1;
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
            C4825hu1 c4825hu1 = new C4825hu1(this.U, this.V, null);
            this.T = c9229yL2;
            this.S = 1;
            Object objH = AbstractC5030if3.h(executorC8203uX, c4825hu1, this);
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
