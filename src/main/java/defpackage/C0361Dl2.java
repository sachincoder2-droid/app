package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Dl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0361Dl2 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public int S;
    public /* synthetic */ String T;
    public /* synthetic */ long U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0361Dl2(Context context, int i, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.V = context;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        C0361Dl2 c0361Dl2 = new C0361Dl2(this.V, this.W, (InterfaceC4174fU) obj3);
        c0361Dl2.T = (String) obj;
        c0361Dl2.U = jLongValue;
        return c0361Dl2.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.T;
            long j = this.U;
            C0673Gl2 c0673Gl2 = C0673Gl2.a;
            this.S = 1;
            obj = C0673Gl2.a(this.V, str, j, this.W, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
