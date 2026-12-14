package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: wa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8752wa0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8752wa0(String str, int i) {
        super(3);
        this.P = i;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(859908614);
                    String strI = this.Q;
                    if (strI == null) {
                        strI = AbstractC5952m63.i(R.string.settings_safety_lock_use_pin, c7639sQ);
                    }
                    c7639sQ.r(false);
                    DA2.b(strI, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(this.Q, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ2, 0, 1572864, 65530);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    Bb3.b(this.Q, (ZA2) c7639sQ3.l(DA2.a), ((C8427vM) c7639sQ3.l(RS.a)).a, null, 0, 0L, c7639sQ3, 0, 56);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C4506gi.a.a();
                    DA2.b(this.Q, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ5, 0, 3456, 118778);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.Z.M(), c7639sQ6, 0, 0, 65534);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(this.Q, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.Z.M(), c7639sQ7, 0, 0, 65534);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.h(10), C8289uq0.Y, c7639sQ8, 54);
                    int i = c7639sQ8.P;
                    AB1 ab1N = c7639sQ8.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ8, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ8.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ8.f0();
                    if (c7639sQ8.O) {
                        c7639sQ8.m(c4643hD0);
                    } else {
                        c7639sQ8.o0();
                    }
                    Ve3.g(c7639sQ8, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ8, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ8.O || !AbstractC2894ag3.b(c7639sQ8.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ8, i, mp);
                    }
                    Ve3.g(c7639sQ8, C4962iQ.d, interfaceC3170bi1C);
                    AbstractC7956tb3.o(null, c7639sQ8, 0);
                    DA2.b(this.Q, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.a0, c7639sQ8, 0, 1572864, 65530);
                    c7639sQ8.r(true);
                }
                return UG2.a;
        }
    }
}
