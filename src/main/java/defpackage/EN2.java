package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class EN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C2628Zg2 U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ C9617zn0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EN2(Context context, String str, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk1, C9617zn0 c9617zn0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = c2628Zg2;
        this.V = c2628Zg3;
        this.W = interfaceC6123mk1;
        this.X = c9617zn0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new EN2(this.S, this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = AbstractC0575Fn0.a;
        AbstractC0055An0 abstractC0055An0B = AbstractC0575Fn0.b(this.S, this.T, (String) this.W.getValue(), this.U.h().c, this.V.h().c, true);
        if (abstractC0055An0B instanceof C9349yn0) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            C9238yN2.G(((C9349yn0) abstractC0055An0B).a, this.X.a);
        }
        return abstractC0055An0B;
    }
}
