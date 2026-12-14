package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Arrays;

/* JADX INFO: renamed from: fI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4129fI2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4129fI2(Object obj, int i) {
        super(3);
        this.P = i;
        this.Q = obj;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.shell_comp_update_install_version, new Object[]{((C4665hI2) this.Q).b}, c7639sQ), null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 196608, 0, 131038);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(d.d(C2527Yh1.b, 1.0f), 20);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ2, 48);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    ((InterfaceC0659Gi0) this.Q).i(NM.a, c7639sQ2, 6);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    MK2 mk2 = (MK2) this.Q;
                    DA2.b(mk2.a, null, 0L, Xa3.m(30), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 3072, 0, 131062);
                    AbstractC4857i13.a(c7639sQ3, d.f(C2527Yh1.b, 8));
                    String strI = AbstractC5952m63.i(mk2.b, c7639sQ3);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ3, 0, 0, 65530);
                    String strI2 = AbstractC5952m63.i(mk2.c, c7639sQ3);
                    c4506gi.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strJ = AbstractC5952m63.j(R.string.settings_voice_enroll_twin_same, new Object[]{((C9617zn0) this.Q).a}, c7639sQ4);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 196608, 0, 131034);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strJ2 = AbstractC5952m63.j(R.string.settings_voice_guardian_apply, new Object[]{((C8009tn0) this.Q).a}, c7639sQ5);
                    C4506gi.a.a();
                    DA2.b(strJ2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ5, 0, 3072, 122874);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strJ3 = AbstractC5952m63.j(R.string.settings_voice_guardian_twins_remove, new Object[]{((C1095Kn0) this.Q).c}, c7639sQ6);
                    C4506gi.a.a();
                    DA2.b(strJ3, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ6, 0, 3072, 122874);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String strJ4 = AbstractC5952m63.j(R.string.settings_voice_guardian_twins_remove, new Object[]{((C8702wN2) this.Q).c}, c7639sQ7);
                    C4506gi.a.a();
                    DA2.b(strJ4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ7, 0, 3072, 122874);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    String strJ5 = AbstractC5952m63.j(R.string.settings_voice_guardian_apply, new Object[]{String.format("%.2f", Arrays.copyOf(new Object[]{(Float) this.Q}, 1))}, c7639sQ8);
                    C4506gi.a.a();
                    DA2.b(strJ5, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ8, 0, 3072, 122874);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ9.b0(114694318);
                InterfaceC1967Sx1 interfaceC1967Sx1 = (InterfaceC1967Sx1) this.Q;
                boolean zG = c7639sQ9.g(interfaceC1967Sx1);
                Object objQ = c7639sQ9.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C2071Tx1(interfaceC1967Sx1);
                    c7639sQ9.l0(objQ);
                }
                C2071Tx1 c2071Tx1 = (C2071Tx1) objQ;
                c7639sQ9.r(false);
                return c2071Tx1;
            default:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ10.b0(-1415685722);
                UU2 uu2 = (UU2) this.Q;
                boolean zG2 = c7639sQ10.g(uu2);
                Object objQ2 = c7639sQ10.Q();
                if (zG2 || objQ2 == C6300nQ.a) {
                    objQ2 = new C3029bB0(uu2);
                    c7639sQ10.l0(objQ2);
                }
                C3029bB0 c3029bB0 = (C3029bB0) objQ2;
                c7639sQ10.r(false);
                return c3029bB0;
        }
    }
}
