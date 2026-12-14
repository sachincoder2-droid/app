package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: s22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7538s22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public TR S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ S72 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7538s22(InterfaceC4174fU interfaceC4174fU, S72 s72, Context context) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = s72;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7538s22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7538s22 c7538s22 = new C7538s22(interfaceC4174fU, this.W, this.V);
        c7538s22.U = obj;
        return c7538s22;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        TR tr;
        FC0 fc0;
        XU xu = XU.O;
        int i = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.V;
                S72 s72 = this.W;
                TR trQ = TR.f.q(context);
                FC0 fc1 = FC0.Q;
                this.U = fc1;
                this.S = trQ;
                this.T = 1;
                Object objJ = s72.j(this);
                if (objJ == xu) {
                    return xu;
                }
                tr = trQ;
                obj = objJ;
                fc0 = fc1;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tr = this.S;
                fc0 = (FC0) this.U;
                Gg3.i(obj);
            }
            tr.d(fc0, (String) obj, false, false, "revoke");
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
