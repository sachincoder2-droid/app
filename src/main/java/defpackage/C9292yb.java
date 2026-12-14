package defpackage;

import android.view.View;

/* JADX INFO: renamed from: yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9292yb extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC8401vF1 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ C0006Ab W;
    public final /* synthetic */ ZL0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9292yb(InterfaceC8401vF1 interfaceC8401vF1, Q2 q2, C0006Ab c0006Ab, ZL0 zl0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC8401vF1;
        this.V = q2;
        this.W = c0006Ab;
        this.X = zl0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C9292yb) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9292yb c9292yb = new C9292yb(this.U, (Q2) this.V, this.W, this.X, interfaceC4174fU);
        c9292yb.T = obj;
        return c9292yb;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C0006Ab c0006Ab = this.W;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                throw new C6288nN();
            }
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C3073bM0 c3073bM0 = AbstractC3340cM0.a;
            InterfaceC8401vF1 interfaceC8401vF1 = this.U;
            View viewP = interfaceC8401vF1.p();
            c3073bM0.getClass();
            RA0 ra0 = new RA0(viewP);
            C4143fM0 c4143fM0 = new C4143fM0(interfaceC8401vF1.p(), new C9024xb(this.X), ra0);
            if (AbstractC0161Bn2.a) {
                AbstractC5030if3.f(wu, null, 0, new C8756wb(c0006Ab, ra0, null), 3);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.V;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(c4143fM0);
            }
            c0006Ab.c = c4143fM0;
            this.S = 1;
            interfaceC8401vF1.j(c4143fM0, this);
            return xu;
        } catch (Throwable th) {
            c0006Ab.c = null;
            throw th;
        }
    }
}
