package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6389nk extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ ST2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6389nk(Context context, ST2 st2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = st2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6389nk) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6389nk c6389nk = new C6389nk(this.U, this.V, interfaceC4174fU);
        c6389nk.T = obj;
        return c6389nk;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                ST2 st2 = this.V;
                C7728sk c7728sk = C7728sk.a;
                Context context = this.U;
                this.S = 1;
                if (C7728sk.b(context, st2, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        OU1.a(nu1);
        return ug2;
    }
}
