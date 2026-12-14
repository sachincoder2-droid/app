package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5911ly1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C2628Zg2 U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BN2(C5911ly1 c5911ly1, Context context, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5911ly1;
        this.T = context;
        this.U = c2628Zg2;
        this.V = c2628Zg3;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BN2(this.S, this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5911ly1 c5911ly1 = this.S;
        C2628Zg2 c2628Zg2 = this.V;
        C2628Zg2 c2628Zg3 = this.U;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        if (c5911ly1 != null) {
            List list = AbstractC0575Fn0.a;
            return AbstractC0575Fn0.c(this.T, AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString(), (String) interfaceC6123mk1.getValue(), c2628Zg3.h().c, c2628Zg2.h().c);
        }
        List list2 = AbstractC0575Fn0.a;
        return AbstractC0575Fn0.b(this.T, AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString(), (String) interfaceC6123mk1.getValue(), c2628Zg3.h().c, c2628Zg2.h().c, false);
    }
}
