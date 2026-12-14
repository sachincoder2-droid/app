package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: eX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3921eX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3921eX2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3921eX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3921eX2 c3921eX2 = new C3921eX2(interfaceC4174fU, this.U, this.T);
        c3921eX2.S = obj;
        return c3921eX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        try {
            C6630oe1 c6630oe1F = C6630oe1.r.f(context);
            nu1 = new C7866tF2(AbstractC6552oM.e0(C3907eU0.h.l(context).a()), AbstractC6552oM.e0(c6630oe1F.m(((Number) interfaceC6123mk1.getValue()).intValue())), new Integer(c6630oe1F.v().size()));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
