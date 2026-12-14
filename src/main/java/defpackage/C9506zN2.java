package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: zN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9506zN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C9617zn0 T;
    public final /* synthetic */ C2628Zg2 U;
    public final /* synthetic */ C2628Zg2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9506zN2(Context context, C9617zn0 c9617zn0, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c9617zn0;
        this.U = c2628Zg2;
        this.V = c2628Zg3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9506zN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9506zN2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = AbstractC0575Fn0.a;
        return AbstractC0575Fn0.d(this.S, this.T.a, this.U.h().c, this.V.h().c);
    }
}
