package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: eg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3963eg2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C4499gg2 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Set R;
    public final /* synthetic */ Set S;
    public final /* synthetic */ List T;
    public final /* synthetic */ Integer U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3963eg2(C4499gg2 c4499gg2, int i, Set set, Set set2, ArrayList arrayList, Integer num) {
        super(3);
        this.P = c4499gg2;
        this.Q = i;
        this.R = set;
        this.S = set2;
        this.T = arrayList;
        this.U = num;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        String strJ;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            List list = AbstractC8779wf2.a;
            int i2 = this.Q;
            AbstractC7956tb3.n(((C8427vM) list.get(i2)).a, null, c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 4));
            if (i2 >= 0) {
                List list2 = this.T;
                if (i2 <= AbstractC6820pM.f(list2)) {
                    obj4 = list2.get(i2);
                } else {
                    obj4 = "";
                }
            } else {
                obj4 = "";
            }
            String str = (String) obj4;
            Integer num = this.U;
            ZA2 za2 = (num != null && i2 == num.intValue()) ? AbstractC0143Bj0.N : AbstractC0143Bj0.M;
            Integer numValueOf = Integer.valueOf(i2);
            Set set = this.R;
            DA2.b(str, null, set.contains(numValueOf) ? C0247Cj0.k : C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2, c7639sQ, 0, 3120, 55290);
            c7639sQ.r(true);
            int iIntValue = ((Number) this.P.b.get(i2)).intValue();
            if (set.contains(Integer.valueOf(i2))) {
                strJ = AbstractC7896tN0.g(c7639sQ, -812366533, R.string.toolsui_plobby_seat_left, c7639sQ, false);
            } else if (iIntValue == 0) {
                strJ = AbstractC7896tN0.g(c7639sQ, -812363813, R.string.toolsui_snakes_off_board, c7639sQ, false);
            } else {
                c7639sQ.b0(-812361177);
                strJ = AbstractC5952m63.j(R.string.toolsui_snakes_square, new Object[]{String.valueOf(iIntValue)}, c7639sQ);
                c7639sQ.r(false);
            }
            DA2.b(strJ, null, (this.S.contains(Integer.valueOf(i2)) || set.contains(Integer.valueOf(i2))) ? C0247Cj0.z : C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.U, c7639sQ, 0, 1575936, 57338);
        }
        return UG2.a;
    }
}
