package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: uX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8206uX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3952ee1 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8206uX2(Context context, C3952ee1 c3952ee1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c3952ee1;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8206uX2 c8206uX2 = (C8206uX2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8206uX2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8206uX2 c8206uX2 = new C8206uX2(this.T, this.U, this.V, interfaceC4174fU);
        c8206uX2.S = obj;
        return c8206uX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context context = this.T;
        C3952ee1 c3952ee1 = this.U;
        try {
            C6630oe1.u(C6630oe1.r.f(context), c3952ee1.a, this.V);
            C2203Ve1.o.e(context).f();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
