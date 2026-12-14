package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: Qn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1720Qn2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0265Cn2 S;
    public final /* synthetic */ C2240Vn2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1720Qn2(C0265Cn2 c0265Cn2, C2240Vn2 c2240Vn2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c0265Cn2;
        this.T = c2240Vn2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1720Qn2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1720Qn2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0265Cn2 c0265Cn2 = this.S;
        boolean zC = c0265Cn2.c();
        C2240Vn2 c2240Vn2 = this.T;
        if (!zC) {
            HashMap map = C2240Vn2.d;
            if (AbstractC8011tn2.o(c2240Vn2.h(c0265Cn2))) {
                return new C0993Jn2(C2240Vn2.c(c2240Vn2, c0265Cn2), "API key khaali hai.", false);
            }
        }
        C0681Gn2 c0681Gn2E = C2240Vn2.e(this.T, this.S, "Reply with the single word: OK", "ping", null, null, true, 24);
        String str = c0681Gn2E.a;
        if (str != null && (!AbstractC8011tn2.o(str))) {
            return new C0993Jn2(C2240Vn2.c(c2240Vn2, c0265Cn2), AbstractC0094Ax.g(str, 80), true);
        }
        String strC = C2240Vn2.c(c2240Vn2, c0265Cn2);
        String str2 = c0681Gn2E.b;
        if (str2 == null) {
            str2 = "Koi jawab nahi aaya.";
        }
        return new C0993Jn2(strC, str2, false);
    }
}
