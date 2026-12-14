package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: xX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9010xX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ CL1 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9010xX2(Context context, CL1 cl1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = cl1;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9010xX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9010xX2 c9010xX2 = new C9010xX2(this.T, this.U, this.V, interfaceC4174fU);
        c9010xX2.S = obj;
        return c9010xX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        CL1 cl1 = this.U;
        String str = this.V;
        try {
            C7781sx0 c7781sx0 = C2203Ve1.o;
            c7781sx0.e(context).m(cl1.a, str, true);
            c7781sx0.e(context).f();
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
