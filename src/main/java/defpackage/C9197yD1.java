package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: renamed from: yD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9197yD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Uri V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9197yD1(Context context, Uri uri, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = uri;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9197yD1) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9197yD1 c9197yD1 = new C9197yD1(this.U, this.V, this.W, interfaceC4174fU);
        c9197yD1.T = obj;
        return c9197yD1;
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
            C8929xD1 c8929xD1 = new C8929xD1(this.U, this.V, this.W, null);
            this.T = c9229yL2;
            this.S = 1;
            Object objH = AbstractC5030if3.h(executorC8203uX, c8929xD1, this);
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
