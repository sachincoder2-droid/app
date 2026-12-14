package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: l81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5692l81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4205fb1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ WM0 U;
    public final /* synthetic */ C5766lQ1 V;
    public final /* synthetic */ C5498kQ1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5692l81(C4205fb1 c4205fb1, Context context, WM0 wm0, C5766lQ1 c5766lQ1, C5498kQ1 c5498kQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4205fb1;
        this.T = context;
        this.U = wm0;
        this.V = c5766lQ1;
        this.W = c5498kQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5692l81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5692l81(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        FC0 fc0;
        String str;
        XR xrB;
        String strName;
        Gg3.i(obj);
        C4205fb1 c4205fb1 = this.S;
        boolean zB = AbstractC2894ag3.b(c4205fb1.j, "female");
        boolean z = c4205fb1.o;
        boolean z2 = c4205fb1.u;
        FC0 fc1 = FC0.O;
        FC0 fc2 = FC0.Q;
        if (!zB && z) {
            fc0 = z2 ? fc2 : FC0.P;
        } else {
            fc0 = fc1;
        }
        if (zB) {
            str = "user_female";
        } else if (z || !z2) {
            str = !z ? "not_chosen" : "";
        } else {
            str = "stale_rrated";
        }
        C1799Rh1 c1799Rh1 = TR.f;
        Context context = this.T;
        TR trQ = c1799Rh1.q(context);
        synchronized (trQ.d) {
            xrB = AbstractC5580ki3.b(trQ.m());
        }
        boolean zF = this.U.F();
        S72.g.getClass();
        BC0 bc0 = new BC0(zF, (c4205fb1.q || c4205fb1.p > 0) && c4205fb1.r > 0, c4205fb1.s, (xrB.b ? null : xrB.a) != null, xrB.b, c4205fb1.t, Zf3.d(context));
        StringBuilder sb = new StringBuilder(" stored=");
        sb.append(fc0.a());
        if (fc0 == fc1 && (!AbstractC8011tn2.o(str))) {
            sb.append(" why=");
            sb.append(str);
        }
        if (Yf3.g(fc0, bc0) != fc0) {
            Xf3 xf3A = Yf3.a(fc0, bc0);
            AC0 ac0 = xf3A instanceof AC0 ? (AC0) xf3A : null;
            CC0 cc0 = ac0 != null ? ac0.a : null;
            sb.append(" clamp=");
            if (cc0 == null || (strName = cc0.name()) == null) {
                strName = "UNKNOWN";
            }
            sb.append(strName);
        }
        this.V.O = sb.toString();
        Xf3 xf3A2 = Yf3.a(fc2, bc0);
        AC0 ac1 = xf3A2 instanceof AC0 ? (AC0) xf3A2 : null;
        if (fc0 == fc2) {
            if ((ac1 != null ? ac1.a : null) == CC0.R) {
                this.W.O = AbstractC9316yf3.c(xrB.c, 1L);
            }
        }
        return Yf3.g(fc0, bc0);
    }
}
