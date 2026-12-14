package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: zX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9546zX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ JJ2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9546zX2(Context context, JJ2 jj2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = jj2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9546zX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9546zX2 c9546zX2 = new C9546zX2(this.U, this.V, interfaceC4174fU);
        c9546zX2.T = obj;
        return c9546zX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.U;
                JJ2 jj2 = this.V;
                C2203Ve1 c2203Ve1E = C2203Ve1.o.e(context);
                long j = jj2.a;
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0748He1(c2203Ve1E, j, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (Boolean) obj;
            nu1.getClass();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
