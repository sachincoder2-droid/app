package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Xu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2474Xu0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2474Xu0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2474Xu0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2474Xu0 c2474Xu0 = new C2474Xu0(interfaceC4174fU, this.T, this.U);
        c2474Xu0.S = obj;
        return c2474Xu0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Context context = this.T;
        Gg3.i(obj);
        String str = this.U;
        try {
            C2363Ws1 c2363Ws1 = C2363Ws1.a;
            nu1 = Boolean.valueOf(C2363Ws1.c(context, str));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        Boolean bool = (Boolean) nu1;
        C4545gr1 c4545gr1 = C4545gr1.a;
        C4545gr1.h(context);
        return bool;
    }
}
