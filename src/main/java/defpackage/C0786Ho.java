package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0786Ho extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0786Ho(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0786Ho) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0786Ho c0786Ho = new C0786Ho(this.T, interfaceC4174fU);
        c0786Ho.S = obj;
        return c0786Ho;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        int size;
        int size2;
        Gg3.i(obj);
        Context context = this.T;
        try {
            C6630oe1 c6630oe1F = C6630oe1.r.f(context);
            synchronized (c6630oe1F.e) {
                size = c6630oe1F.g().size();
            }
            Integer num = new Integer(size);
            Integer num2 = new Integer(C2772aE.k.i(context).f().size());
            C6887pc0 c6887pc0F = C6887pc0.e.F(context);
            synchronized (c6887pc0F.b) {
                size2 = c6887pc0F.c().size();
            }
            nu1 = new C7866tF2(num, num2, new Integer(size2));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
