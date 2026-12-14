package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class AL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2801aL0 T;
    public final /* synthetic */ JK0 U;
    public final /* synthetic */ C5625ku V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AL0(C2801aL0 c2801aL0, JK0 jk0, C5625ku c5625ku, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2801aL0;
        this.U = jk0;
        this.V = c5625ku;
        this.W = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AL0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        JK0 jk0A = JK0.a(this.U, 0L, this.V.a, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131069);
        this.S = 1;
        C2801aL0 c2801aL0 = this.T;
        c2801aL0.getClass();
        if (AbstractC5030if3.h(AbstractC5651l00.b, new OK0(c2801aL0, jk0A, null), this) == xu) {
            return xu;
        }
        C3639dU c3639dU = MW0.a;
        this.S = 2;
        if (MW0.c(this.W, this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
