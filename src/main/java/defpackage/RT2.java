package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RT2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RT2(InterfaceC6123mk1 interfaceC6123mk1, C9261yT1 c9261yT1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.S = c9261yT1;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_wagroups_gate_note, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 14;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    c7639sQ.b0(245036586);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
                    if (((List) interfaceC6123mk1.getValue()).isEmpty()) {
                        String strI = AbstractC5952m63.i(R.string.settings_safety_wagroups_no_groups, c7639sQ);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    }
                    boolean z = 0;
                    InterfaceC6123mk1 interfaceC6123mk2 = interfaceC6123mk1;
                    Iterator it = ((List) AbstractC6494o8.h(c7639sQ, false, 245045938, interfaceC6123mk2)).iterator();
                    int i3 = 0;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        C1309Mp c1309Mp = C8289uq0.Y;
                        C9261yT1 c9261yT1 = (C9261yT1) this.S;
                        InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
                        if (zHasNext) {
                            Object next = it.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            String str = (String) next;
                            c7639sQ.b0(245046629);
                            if (i3 > 0) {
                                AbstractC2904ai3.f(null, c7639sQ, z);
                            }
                            c7639sQ.r(z);
                            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                            int i5 = c7639sQ.P;
                            AB1 ab1N = c7639sQ.n();
                            C2527Yh1 c2527Yh2 = c2527Yh1;
                            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                            InterfaceC5228jQ.g.getClass();
                            C4643hD0 c4643hD0 = C4962iQ.b;
                            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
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
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                            ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                            C4506gi.a.a();
                            long j = C4506gi.c().p;
                            InterfaceC6123mk1 interfaceC6123mk3 = interfaceC6123mk2;
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65528);
                            Ze3.a(new C0761Hh2(c9261yT1, str, interfaceC6123mk3, 22), null, false, null, null, QP.a, c7639sQ, 196608, 30);
                            c7639sQ.r(true);
                            interfaceC6123mk2 = interfaceC6123mk3;
                            i3 = i4;
                            c2527Yh1 = c2527Yh2;
                            z = 0;
                        } else {
                            C2527Yh1 c2527Yh3 = c2527Yh1;
                            InterfaceC6123mk1 interfaceC6123mk4 = interfaceC6123mk2;
                            c7639sQ.r(z);
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f));
                            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                            int i6 = c7639sQ.P;
                            AB1 ab1N2 = c7639sQ.n();
                            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
                            InterfaceC5228jQ.g.getClass();
                            C4643hD0 c4643hD1 = C4962iQ.b;
                            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD1);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                            Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                            MP mp2 = C4962iQ.g;
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                                AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.R;
                            String str2 = (String) interfaceC6123mk5.getValue();
                            C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                            c7639sQ.b0(-1542886311);
                            Object objQ = c7639sQ.Q();
                            if (objQ == C6300nQ.a) {
                                objQ = new C3819e82(interfaceC6123mk5, 25);
                                c7639sQ.l0(objQ);
                            }
                            c7639sQ.r(false);
                            IH.i(str2, (InterfaceC0139Bi0) objQ, layoutWeightElement, false, false, null, null, QP.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 12582960, 12582912, 0, 1965944);
                            AbstractC3248c11.a(NK.f(c2527Yh3, 10, c7639sQ, R.string.settings_safety_common_add, c7639sQ), new C0761Hh2(c9261yT1, interfaceC6123mk5, interfaceC6123mk4, 23), null, AbstractC6726p03.e(), !AbstractC8011tn2.o((String) interfaceC6123mk5.getValue()), 0L, c7639sQ, 0, 36);
                            c7639sQ.r(true);
                        }
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp2 = C8289uq0.Y;
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, c7639sQ2, 48);
                    int i7 = c7639sQ2.P;
                    AB1 ab1N3 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh4);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD2);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B3);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ2, i7, mp3);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C3);
                    C6986pz0 c6986pz0X = AbstractC6726p03.X();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0X, null, d.l(c2527Yh4, 18), C4506gi.c().m, c7639sQ2, 432, 0);
                    float f2 = AbstractC7156qc1.b;
                    String strF = NK.f(c2527Yh4, f2, c7639sQ2, R.string.shell_wake_health_title, c7639sQ2);
                    ZA2 za2N = C6536oI.N();
                    c4506gi.a();
                    long j2 = C4506gi.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strF, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65528);
                    AbstractC3248c11.b(0, 0L, c7639sQ2, (InterfaceC0035Ai0) this.S, AbstractC6726p03.v(), null, AbstractC5952m63.i(R.string.shell_wake_health_dismiss, c7639sQ2), false);
                    c7639sQ2.r(true);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh4, AbstractC7156qc1.a));
                    EnumC4161fQ2 enumC4161fQ2 = (EnumC4161fQ2) this.Q;
                    switch (enumC4161fQ2) {
                        case MIC_PERMISSION:
                            i = R.string.shell_wake_health_mic_permission;
                            break;
                        case MIC_SILENCED:
                            i = R.string.shell_wake_health_mic_silenced;
                            break;
                        case MIC_BUSY:
                            i = R.string.shell_wake_health_mic_busy;
                            break;
                        case LEASE:
                            i = R.string.shell_wake_health_lease;
                            break;
                        case BATTERY:
                            i = R.string.shell_wake_health_battery;
                            break;
                        case AUTOSTART:
                        case SWIPE_KILL:
                            i = R.string.shell_wake_health_autostart;
                            break;
                        default:
                            throw new C6288nN();
                    }
                    String strI2 = AbstractC5952m63.i(i, c7639sQ2);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh4, f2));
                    switch (enumC4161fQ2) {
                        case MIC_PERMISSION:
                            i2 = R.string.shell_wake_health_button_mic;
                            break;
                        case MIC_SILENCED:
                        case MIC_BUSY:
                            i2 = R.string.shell_wake_health_button_listen;
                            break;
                        case LEASE:
                            i2 = R.string.shell_wake_health_button_rearm;
                            break;
                        case BATTERY:
                            i2 = R.string.shell_wake_health_button_battery;
                            break;
                        case AUTOSTART:
                        case SWIPE_KILL:
                            i2 = R.string.shell_wake_health_button_autostart;
                            break;
                        default:
                            throw new C6288nN();
                    }
                    AbstractC3248c11.a(AbstractC5952m63.i(i2, c7639sQ2), (InterfaceC0035Ai0) this.R, null, null, false, 0L, c7639sQ2, 0, 60);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RT2(EnumC4161fQ2 enumC4161fQ2, C0761Hh2 c0761Hh2, C7038q92 c7038q92) {
        super(3);
        this.Q = enumC4161fQ2;
        this.R = c0761Hh2;
        this.S = c7038q92;
    }
}
