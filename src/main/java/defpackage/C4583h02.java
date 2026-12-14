package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: h02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4583h02 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ InterfaceC6123mk1 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4583h02(InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, float f, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.P = interfaceC6123mk1;
        this.Q = context;
        this.R = interfaceC6123mk2;
        this.S = f;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, mmA);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
            AbstractC6494o8.n(i, c7639sQ, i, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
        C6986pz0 c6986pz0C = AbstractC3409cc3.c();
        String strI = AbstractC5952m63.i(R.string.settings_safety_screenlock_swipe_title, c7639sQ);
        String strI2 = AbstractC5952m63.i(R.string.settings_safety_screenlock_swipe_subtitle, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1 = this.P;
        Context context = this.Q;
        InterfaceC6123mk1 interfaceC6123mk2 = this.R;
        AbstractC2904ai3.j(c6986pz0C, strI, null, strI2, 0L, null, false, "screenlock.swipe", ZF2.m(230158476, c7639sQ, new C8060u(interfaceC6123mk1, context, interfaceC6123mk2)), c7639sQ, 113246208, 116);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
        AbstractC2904ai3.j(Jg3.f(), AbstractC5952m63.i(R.string.settings_safety_screenlock_dots_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_screenlock_dots_subtitle, c7639sQ), 0L, null, false, "screenlock.dots", ZF2.m(1666968323, c7639sQ, new C4315g02(this.S, this.T, context, this.U, this.V, interfaceC6123mk2, this.W)), c7639sQ, 113246208, 116);
        c7639sQ.r(true);
        return UG2.a;
    }
}
