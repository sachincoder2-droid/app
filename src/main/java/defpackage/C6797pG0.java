package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: pG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6797pG0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6797pG0(Context context, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = z;
        this.V = z2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6797pG0 c6797pG0 = (C6797pG0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6797pG0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6797pG0 c6797pG0 = new C6797pG0(this.T, this.U, this.V, interfaceC4174fU);
        c6797pG0.S = obj;
        return c6797pG0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Gg3.i(obj);
        try {
            C3809e62 c3809e62 = S72.g;
            Context context = this.T;
            boolean z = !AbstractC8011tn2.o(c3809e62.d(context).q());
            int iD = AbstractC7065qG0.d(context);
            boolean z2 = this.U;
            boolean z3 = this.V;
            if (z2) {
                i = 3;
            } else {
                i = (!z3 || z) ? iD : 4;
            }
            if (i != iD) {
                AbstractC7065qG0.c(context, i);
                C3639dU c3639dU = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(context, "KEYGATE server key " + AbstractC0707Gu0.c(iD) + " -> " + AbstractC0707Gu0.c(i));
            }
            if (z3 && !z) {
                AbstractC7065qG0.b("server_no_key");
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
