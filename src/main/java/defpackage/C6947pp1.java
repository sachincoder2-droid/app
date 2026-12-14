package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: pp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6947pp1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6947pp1(int i, List list) {
        super(3);
        this.P = i;
        this.Q = list;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_num_alerts_title, c7639sQ);
                    ZA2 za2P = C6536oI.P();
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC7156qc1.b));
                    for (C7069qH0 c7069qH0 : this.Q) {
                        StringBuilder sbI = AbstractC6079mb1.i(c7069qH0.a, ": ");
                        sbI.append(c7069qH0.b);
                        String string = sbI.toString();
                        ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(string, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    }
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    for (String strJ : this.Q) {
                        boolean z = AbstractC7653sT1.a(strJ) != null;
                        C6986pz0 c6986pz0U = z ? AbstractC6726p03.u() : P53.a();
                        c7639sQ2.b0(1741635661);
                        if (z) {
                            strJ = AbstractC5952m63.j(R.string.settings_safety_wagroups_automatic, new Object[]{strJ}, c7639sQ2);
                        }
                        c7639sQ2.r(false);
                        AbstractC8333v03.a(c6986pz0U, strJ, null, null, 0L, null, c7639sQ2, 0, 60);
                    }
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    Iterator it = this.Q.iterator();
                    while (it.hasNext()) {
                        AbstractC8333v03.a(P53.a(), (String) it.next(), null, null, 0L, null, c7639sQ3, 0, 60);
                    }
                }
                break;
        }
        return UG2.a;
    }
}
