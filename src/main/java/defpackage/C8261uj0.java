package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: uj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8261uj0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8261uj0(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC2232Vl2 interfaceC2232Vl2 = this.Q;
                    AbstractC3760dw0.a(AbstractC4738ha3.c(interfaceC2232Vl2) ? AbstractC6726p03.q0() : AbstractC6726p03.p0(), null, d.l(C2527Yh1.b, AbstractC0039Aj0.l), ((Boolean) interfaceC2232Vl2.getValue()).booleanValue() ? C0247Cj0.i : C0247Cj0.k, c7639sQ, 432, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_play_room_accept_failed, c7639sQ2), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ2, 27648, 38);
                    GF1 gf1 = (GF1) this.Q.getValue();
                    SF1 sf1 = gf1 != null ? gf1.b : null;
                    c7639sQ2.b0(1870331181);
                    String strP = sf1 != null ? AbstractC6622oc3.p(sf1, c7639sQ2) : null;
                    c7639sQ2.r(false);
                    AbstractC6622oc3.c(strP, true, c7639sQ2, 48, 0);
                }
                break;
        }
        return UG2.a;
    }
}
