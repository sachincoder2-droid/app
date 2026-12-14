package defpackage;

import com.getmaya.android.ring.RingActivity;
import java.io.File;

/* JADX INFO: renamed from: jV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5250jV1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ RingActivity Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5250jV1(RingActivity ringActivity, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = ringActivity;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                BV1 bv1 = BV1.a;
                int i = RingActivity.j0;
                String strI = UF0.i((AbstractC9537zV1) this.R.getValue());
                int length = strI.length();
                RingActivity ringActivity = this.Q;
                if (length == 0) {
                    strI = ringActivity.i0;
                }
                bv1.c(ringActivity, strI);
                break;
            case 1:
                BV1 bv2 = BV1.a;
                int i2 = RingActivity.j0;
                String strI2 = UF0.i((AbstractC9537zV1) this.R.getValue());
                int length2 = strI2.length();
                RingActivity ringActivity2 = this.Q;
                if (length2 == 0) {
                    strI2 = ringActivity2.i0;
                }
                bv2.e(ringActivity2);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("RING end tapped id=".concat(strI2));
                NR1.e0.j(ringActivity2).D(strI2, "hangup");
                break;
            default:
                BV1 bv3 = BV1.a;
                RingActivity ringActivity3 = this.Q;
                boolean z = !((Boolean) ((InterfaceC6123mk1) this.R).getValue()).booleanValue();
                C2544Yl2 c2544Yl2 = BV1.f;
                Boolean boolValueOf = Boolean.valueOf(z);
                c2544Yl2.getClass();
                c2544Yl2.j(null, boolValueOf);
                C1414Np0 c1414Np0 = BV1.l;
                if (c1414Np0 != null) {
                    c1414Np0.g = z;
                }
                NR1 nr1J = NR1.e0.j(ringActivity3);
                nr1J.F = z;
                AbstractC5030if3.f(nr1J.A, null, 0, new C6306nR1(nr1J, null), 3);
                break;
        }
        return UG2.a;
    }
}
