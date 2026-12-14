package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: jB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5168jB extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5168jB(String str, int i, boolean z) {
        super(3);
        this.P = i;
        this.Q = z;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(C2527Yh1.b, 11), RW1.a);
            int i = this.P;
            AbstractC1837Rr.a(a.b(interfaceC3170bi1A, Qh3.d(i == 0 ? 4294373087L : 4280689441L), AbstractC5416k63.a), c7639sQ, 0);
            String strI = AbstractC5952m63.i(i == 0 ? R.string.toolsui_carrom_white : R.string.toolsui_carrom_black, c7639sQ);
            ZA2 za2 = AbstractC0143Bj0.M;
            DA2.b(strI, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2, c7639sQ, 0, 1575936, 57338);
            C7639sQ c7639sQ2 = c7639sQ;
            c7639sQ2.b0(-175372014);
            if (this.Q) {
                DA2.b(AbstractC5952m63.i(R.string.toolsui_play_offline, c7639sQ2), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2, c7639sQ2, 0, 1575936, 57338);
                c7639sQ2 = c7639sQ2;
            }
            c7639sQ2.r(false);
            String str = this.R;
            if (str != null) {
                DA2.b(str, null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2, c7639sQ2, 0, 1575984, 55290);
            }
        }
        return UG2.a;
    }
}
