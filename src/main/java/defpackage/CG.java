package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class CG extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CG(int i, boolean z) {
        super(3);
        this.Q = i;
        this.R = z;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else if (this.R) {
                    c7639sQ.b0(786856659);
                    AbstractC3760dw0.a(AbstractC6726p03.n(), null, d.l(C2527Yh1.b, 20), C0247Cj0.s, c7639sQ, 432, 0);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(786955239);
                    DA2.b(String.valueOf(this.Q + 1), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.Z, c7639sQ, 0, 1572864, 65530);
                    c7639sQ.r(false);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(C2527Yh1.b, 10), RW1.a);
                    int i = this.Q;
                    AbstractC1837Rr.a(a.b(interfaceC3170bi1A, i == 0 ? FG.a : FG.b, AbstractC5416k63.a), c7639sQ2, 0);
                    String strI = AbstractC5952m63.i(i == 0 ? R.string.toolsui_proom_white : R.string.toolsui_proom_black, c7639sQ2);
                    ZA2 za2 = AbstractC0143Bj0.M;
                    DA2.b(strI, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2, c7639sQ2, 0, 1575936, 57338);
                    if (this.R) {
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_play_offline, c7639sQ2), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2, c7639sQ2, 0, 1575936, 57338);
                    }
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CG(boolean z, int i) {
        super(3);
        this.R = z;
        this.Q = i;
    }
}
