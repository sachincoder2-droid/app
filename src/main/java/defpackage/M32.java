package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class M32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M32(boolean z, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = context;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((M32) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new M32(this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (this.U) {
                AX ax = AbstractC5651l00.a;
                L32 l32 = new L32(this.V, null);
                InterfaceC6123mk1 interfaceC6123mk2 = this.W;
                this.S = interfaceC6123mk2;
                this.T = 1;
                obj = AbstractC5030if3.h(ax, l32, this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC6123mk1 = interfaceC6123mk2;
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC6123mk1 = this.S;
        Gg3.i(obj);
        Boolean bool = (Boolean) obj;
        bool.getClass();
        ExecutorService executorService = S32.b;
        interfaceC6123mk1.setValue(bool);
        return UG2.a;
    }
}
