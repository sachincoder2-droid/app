package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class J32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ BU0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J32(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = bu0;
        this.U = interfaceC6123mk1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((J32) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new J32(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            E32.b.i(null);
            ExecutorService executorService = S32.b;
            if (!((Boolean) this.U.getValue()).booleanValue()) {
                this.T.f("android.permission.CAMERA");
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            I32 i32 = new I32(this.V, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, i32, this) == xu) {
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
