package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: pC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6780pC extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, JN jn, C6986pz0 c6986pz0, String str, String str2) {
        super(3);
        this.P = 7;
        this.S = interfaceC0035Ai0;
        this.Q = z;
        this.T = jn;
        this.U = c6986pz0;
        this.R = str;
        this.V = str2;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        C2527Yh1 c2527Yh1;
        NM nm = (NM) obj;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ2.g(nm) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.S;
            float f = 4;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(interfaceC0035Ai0 != null ? androidx.compose.foundation.a.e(c2527Yh2, false, null, null, interfaceC0035Ai0, 7) : c2527Yh2, f, 2, f, 0.0f, 8);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
            int i2 = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            ZH.c((C6986pz0) this.U, 34, 12, false, false, 18, c7639sQ2, 197040, 24);
            AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, 10));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i3 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, mmA);
            Ve3.g(c7639sQ2, mp2, ab1N2);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
            DA2.b((String) this.R, null, AbstractC8407vH.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(17.0f, C1794Rg0.X, 0.0f), c7639sQ2, 0, 0, 65530);
            c7639sQ2.b0(-1207277899);
            String str = (String) this.V;
            if (str != null) {
                c7639sQ = c7639sQ2;
                DA2.b(str, null, AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(13.0f, C1794Rg0.V, 0.0f), c7639sQ, 0, 0, 65530);
            } else {
                c7639sQ = c7639sQ2;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            c7639sQ.b0(-966416830);
            boolean z2 = this.Q;
            if (interfaceC0035Ai0 != null) {
                c2527Yh1 = c2527Yh2;
                AbstractC3760dw0.a(z2 ? AbstractC6726p03.F() : AbstractC6726p03.G(), null, d.l(c2527Yh1, 22), AbstractC8407vH.e(), c7639sQ, 432, 0);
            } else {
                c2527Yh1 = c2527Yh2;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            if (z2) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 14));
                ((InterfaceC0659Gi0) this.T).i(nm, c7639sQ, Integer.valueOf(i & 14));
            }
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-610722015);
            EnumC4567gx enumC4567gx = EnumC4567gx.P;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            boolean z = this.Q;
            if (!z) {
                AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_maya_driving_unlicensed, c7639sQ), null, enumC4567gx, c7639sQ, 384, 2);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
            }
            c7639sQ.r(false);
            String strI = AbstractC5952m63.i(R.string.settings_core_maya_driving_toggle, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.U;
            boolean z2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() && z;
            Context context = (Context) this.S;
            C7273r30 c7273r30 = (C7273r30) this.R;
            AbstractC2904ai3.k(strI, z2, new C7081qK0(c7273r30, context, interfaceC6123mk1, 28), null, null, this.Q, "maya.driving", c7639sQ, 1572864, 24);
            String strI2 = AbstractC5952m63.i(R.string.settings_core_maya_driving_limit, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            String strD = PU1.d(c2527Yh1, 12, c7639sQ, R.string.settings_core_maya_driving_reply_label, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            float f = 6;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.V;
            String str = (String) interfaceC6123mk2.getValue();
            C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            c7639sQ.b0(-610680145);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.T;
            if (objQ == c6536oI) {
                objQ = new C6201n3(interfaceC6123mk2, interfaceC6123mk3, 13);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            IH.i(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D, false, false, null, null, AbstractC7635sP.j, null, null, null, null, null, false, null, null, null, false, 0, 0, null, c1041Jz2N, c7639sQ, 12583344, 0, 0, 2097016);
            AbstractC2904ai3.a(PU1.d(c2527Yh1, f, c7639sQ, R.string.settings_core_maya_driving_reply_note, c7639sQ), null, null, c7639sQ, 0, 6);
            float f2 = 10;
            AbstractC4510gi3.d(((Boolean) AbstractC6494o8.i(c2527Yh1, f2, c7639sQ, interfaceC6123mk3)).booleanValue(), false, null, new TW0(c7273r30, interfaceC6123mk2, interfaceC6123mk3, 24), c7639sQ, 0, 6);
            AbstractC2904ai3.a(PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_core_maya_driving_warn, c7639sQ), null, enumC4567gx, c7639sQ, 384, 2);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C2527Yh1 c2527Yh1;
        boolean z;
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C6956pr2 c6956pr2 = (C6956pr2) this.R;
            boolean z2 = this.Q;
            AbstractC5312ji3.m(c6956pr2, z2, c7639sQ2, 0, 0);
            c7639sQ2.b0(-2083420418);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            Context context = (Context) this.T;
            if (!z2) {
                AbstractC4624h83.b(1, 6, c7639sQ2, null, AbstractC5952m63.i(R.string.shell_setup_guide_step1, c7639sQ2));
                AbstractC4624h83.b(2, 6, c7639sQ2, null, AbstractC5952m63.i(R.string.shell_setup_guide_step2, c7639sQ2));
                AbstractC4624h83.b(3, 6, c7639sQ2, null, AbstractC5952m63.i(R.string.shell_setup_guide_step3, c7639sQ2));
                AbstractC4624h83.b(4, 6, c7639sQ2, null, AbstractC5952m63.i(R.string.shell_setup_guide_step4, c7639sQ2));
                AbstractC4624h83.a(PU1.d(c2527Yh2, 4, c7639sQ2, R.string.shell_common_get_free_key, c7639sQ2), new C3557d92(context, 3), d.d(c2527Yh2, 1.0f), false, false, AbstractC6726p03.a0(), c7639sQ2, 24960, 8);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 20));
            }
            c7639sQ2.r(false);
            C7328rF0 c7328rF0 = (C7328rF0) this.S;
            String strC = c7328rF0.c();
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.U;
            C7081qK0 c7081qK0 = new C7081qK0(c7328rF0, context, interfaceC6123mk1, 29);
            String strI = AbstractC5952m63.i(R.string.shell_setup_key_placeholder, c7639sQ2);
            boolean zD = c7328rF0.d();
            c7639sQ2.b0(-2083372025);
            boolean zG = c7639sQ2.g(c7328rF0);
            Object objQ = c7639sQ2.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (zG || objQ == c6536oI) {
                objQ = new CF0(c7328rF0, 2);
                c7639sQ2.l0(objQ);
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
            c7639sQ2.r(false);
            AbstractC4624h83.d(strC, c7081qK0, strI, zD, interfaceC0035Ai0, c7328rF0.d() ? PU1.c(c7639sQ2, -2083369388, R.string.shell_setup_hide_key, c7639sQ2, false) : PU1.c(c7639sQ2, -2083367244, R.string.shell_setup_show_key, c7639sQ2, false), null, c7639sQ2, 0);
            AbstractC4624h83.a(PU1.d(c2527Yh2, 12, c7639sQ2, R.string.shell_common_paste, c7639sQ2), new C1591Ph1((InterfaceC6268nI) this.V, context, c7328rF0, interfaceC6123mk1, 9), d.d(c2527Yh2, 1.0f), false, false, AbstractC6726p03.R(), c7639sQ2, 24960, 8);
            C3809e62 c3809e62 = S72.g;
            String strC2 = c7328rF0.c();
            c3809e62.getClass();
            String strB = C3809e62.b(strC2);
            C5453kF0 c5453kF0A = c7328rF0.a();
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            EnumC4533go1 enumC4533go1 = EnumC4533go1.Q;
            if (zBooleanValue) {
                c7639sQ2.b0(-158890159);
                AbstractC4624h83.j(PU1.d(c2527Yh2, 10, c7639sQ2, R.string.shell_setup_nothing_to_paste, c7639sQ2), enumC4533go1, null, c7639sQ2, 48);
                c7639sQ2.r(false);
            } else {
                EnumC4533go1 enumC4533go2 = EnumC4533go1.P;
                if (strB != null) {
                    c7639sQ2.b0(-158685218);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 10));
                    AbstractC4624h83.j(strB, enumC4533go2, null, c7639sQ2, 48);
                    c7639sQ2.r(false);
                } else if (((Boolean) c7328rF0.c.getValue()).booleanValue()) {
                    c7639sQ2.b0(-158525227);
                    AbstractC4624h83.j(PU1.d(c2527Yh2, 10, c7639sQ2, R.string.shell_setup_checking_key, c7639sQ2), EnumC4533go1.R, null, c7639sQ2, 48);
                    c7639sQ2.r(false);
                } else if (c5453kF0A != null) {
                    c7639sQ2.b0(-158308010);
                    float f = 10;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                    int i = c5453kF0A.b;
                    int iC = AbstractC0094Ax.C(i);
                    if (iC == 0) {
                        enumC4533go1 = EnumC4533go1.O;
                    } else if (iC == 1) {
                        enumC4533go1 = enumC4533go2;
                    } else if (iC != 2) {
                        throw new C6288nN();
                    }
                    AbstractC4624h83.j(c5453kF0A.c, enumC4533go1, null, c7639sQ2, 0);
                    if (i == 3) {
                        String strD = PU1.d(c2527Yh2, f, c7639sQ2, R.string.shell_setup_check_again, c7639sQ2);
                        C6986pz0 c6986pz0I0 = AbstractC6726p03.i0();
                        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
                        c7639sQ2.b0(-2083301670);
                        boolean zG2 = c7639sQ2.g(c7328rF0);
                        Object objQ2 = c7639sQ2.Q();
                        if (zG2 || objQ2 == c6536oI) {
                            objQ2 = new CF0(c7328rF0, 3);
                            c7639sQ2.l0(objQ2);
                        }
                        c7639sQ2.r(false);
                        AbstractC4624h83.a(strD, (InterfaceC0035Ai0) objQ2, interfaceC3170bi1D, false, false, c6986pz0I0, c7639sQ2, 24960, 8);
                    }
                    c7639sQ2.r(false);
                } else {
                    c7639sQ2.b0(-157582021);
                    c7639sQ2.r(false);
                }
            }
            c7639sQ2.b0(-2083292648);
            if (z2) {
                c2527Yh1 = c2527Yh2;
                z = false;
                c7639sQ = c7639sQ2;
            } else {
                c2527Yh1 = c2527Yh2;
                DA2.b(PU1.d(c2527Yh2, 16, c7639sQ2, R.string.shell_setup_key_privacy, c7639sQ2), null, AbstractC7766st1.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.u, c7639sQ2, 384, 1572864, 65530);
                c7639sQ = c7639sQ2;
                z = false;
            }
            c7639sQ.r(z);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0351  */
    /* JADX WARN: Code duplicated, block: B:114:0x035a  */
    /* JADX WARN: Code duplicated, block: B:115:0x035e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0379  */
    /* JADX WARN: Code duplicated, block: B:123:0x0388  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x03af  */
    /* JADX WARN: Code duplicated, block: B:128:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:139:0x045b  */
    /* JADX WARN: Code duplicated, block: B:141:0x045f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0485  */
    /* JADX WARN: Code duplicated, block: B:146:0x048c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0490  */
    /* JADX WARN: Code duplicated, block: B:152:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:155:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:157:0x04be  */
    /* JADX WARN: Code duplicated, block: B:160:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:161:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:164:0x0507  */
    /* JADX WARN: Code duplicated, block: B:165:0x050a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0522  */
    /* JADX WARN: Code duplicated, block: B:170:0x0526  */
    /* JADX WARN: Code duplicated, block: B:172:0x052a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0536  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a33  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v24 */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        ?? r7;
        Object obj5;
        boolean zG;
        Object obj6;
        Object obj7;
        MP mp;
        C3118bX1 c3118bX1B;
        int i;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i2;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        String str;
        boolean zG2;
        Object objQ;
        Object obj8;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i3;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        long j;
        InterfaceC2232Vl2 interfaceC2232Vl2;
        float f;
        long jB;
        boolean z;
        Object obj9;
        float f2;
        boolean z2;
        int i4 = 20;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        Object obj10 = C6300nQ.a;
        boolean z3 = this.Q;
        UG2 ug2 = UG2.a;
        Object obj11 = this.S;
        Object obj12 = this.T;
        Object obj13 = this.R;
        Object obj14 = this.V;
        Object obj15 = this.U;
        switch (this.P) {
            case 0:
                InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ.g(interfaceC3385cX1) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C3639dU c3639dU = (C3639dU) ((WU) obj11);
                    InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) obj12;
                    int i5 = iIntValue & 14;
                    AbstractC7956tb3.b(interfaceC3385cX1, AbstractC3409cc3.c(), AbstractC5952m63.j(R.string.toolsui_carrom_act_maya, new Object[]{(String) obj13}, c7639sQ), new JB(c3639dU, 3), ((MA) interfaceC2232Vl3.getValue()).a() && !z3, AbstractC4532go0.v, c7639sQ, i5 | 196608, 0);
                    AbstractC7956tb3.b(interfaceC3385cX1, AbstractC9058xh3.a(), AbstractC5952m63.i(R.string.toolsui_carrom_act_suggest, c7639sQ), new JB(c3639dU, 4), ((MA) interfaceC2232Vl3.getValue()).a() && !z3, null, c7639sQ, i5, 16);
                    C6986pz0 c6986pz0E = AbstractC6726p03.e();
                    String strI = AbstractC5952m63.i(R.string.toolsui_carrom_act_new, c7639sQ);
                    c7639sQ.b0(1081779960);
                    Object objQ2 = c7639sQ.Q();
                    if (objQ2 == obj10) {
                        objQ2 = new MB((InterfaceC6123mk1) obj15, 4);
                        c7639sQ.l0(objQ2);
                    }
                    c7639sQ.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0E, strI, (InterfaceC0035Ai0) objQ2, false, null, c7639sQ, i5 | 3072, 24);
                    C6986pz0 c6986pz0R = AbstractC6726p03.r();
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_carrom_act_quit, c7639sQ);
                    c7639sQ.b0(1081783868);
                    Object objQ3 = c7639sQ.Q();
                    if (objQ3 == obj10) {
                        objQ3 = new MB((InterfaceC6123mk1) obj14, 5);
                        c7639sQ.l0(objQ3);
                    }
                    c7639sQ.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0R, strI2, (InterfaceC0035Ai0) objQ3, false, AbstractC4532go0.w, c7639sQ, i5 | 199680, 8);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC3760dw0.a(AbstractC6726p03.s(), null, d.l(c2527Yh1, 32), z3 ? C0247Cj0.n : C0247Cj0.j, c7639sQ2, 432, 0);
                    DA2.b((String) obj13, null, z3 ? C0247Cj0.n : C0247Cj0.i, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.h, c7639sQ2, 0, 1572864, 65018);
                    AbstractC7956tb3.h((String) obj11, null, false, false, null, null, c7639sQ2, 0, 62);
                    ME me = (ME) obj12;
                    int i6 = me.e;
                    int i7 = me.d;
                    int i8 = i6 - i7;
                    AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_rating_change, new Object[]{String.valueOf(i7), String.valueOf(me.e)}, c7639sQ2) + "  (" + (i8 >= 0 ? "+" : "") + i8 + ")", null, false, false, AbstractC0143Bj0.N, new C8427vM(i8 >= 0 ? C0247Cj0.A : C0247Cj0.z), c7639sQ2, 24576, 14);
                    AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_chess_new_game, c7639sQ2), (InterfaceC0035Ai0) obj15, null, AbstractC6726p03.e(), false, c7639sQ2, 0, 20);
                    AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_chess_analyse, c7639sQ2), (InterfaceC0035Ai0) obj14, null, AbstractC6726p03.p(), null, false, c7639sQ2, 0, 52);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(androidx.compose.foundation.a.a(d.d(c2527Yh1, 1.0f), new EN0(AbstractC6820pM.i(new C8427vM(C8427vM.b(0.28f, AbstractC5386k03.f().k)), new C8427vM(C8427vM.b(0.1f, AbstractC5386k03.f().l))), null, 0L, 9187343241974906880L, 0), null, 6), 20);
                    C6536oI c6536oI = AbstractC8255ui.c;
                    C1206Lp c1206Lp = C8289uq0.a0;
                    MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ3, 0);
                    int i9 = c7639sQ3.P;
                    AB1 ab1N4 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z4 = c7639sQ3.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ3, mp2, mmA);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ3, mp3, ab1N4);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i9))) {
                        AbstractC6494o8.n(i9, c7639sQ3, i9, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ3, mp5, interfaceC3170bi1C4);
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                    int i10 = c7639sQ3.P;
                    AB1 ab1N5 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp2, c3118bX1B2);
                    Ve3.g(c7639sQ3, mp3, ab1N5);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i10))) {
                        AbstractC6494o8.n(i10, c7639sQ3, i10, mp4);
                    }
                    Ve3.g(c7639sQ3, mp5, interfaceC3170bi1C5);
                    InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 56);
                    QW1 qw1 = RW1.a;
                    InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(2, AbstractC5386k03.f().k, androidx.compose.foundation.a.b(AbstractC7183qh3.a(interfaceC3170bi1L, qw1), C8427vM.b(0.25f, AbstractC5386k03.f().k), AbstractC5416k63.a), qw1);
                    InterfaceC2611Zc1 interfaceC2611Zc1E3 = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i11 = c7639sQ3.P;
                    AB1 ab1N6 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1B);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp2, interfaceC2611Zc1E3);
                    Ve3.g(c7639sQ3, mp3, ab1N6);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i11))) {
                        AbstractC6494o8.n(i11, c7639sQ3, i11, mp4);
                    }
                    Ve3.g(c7639sQ3, mp5, interfaceC3170bi1C6);
                    AbstractC3760dw0.a(AbstractC6726p03.H(), null, d.l(c2527Yh1, 30), AbstractC5386k03.f().p, c7639sQ3, 432, 0);
                    c7639sQ3.r(true);
                    float f3 = 14;
                    AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh1, f3));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ3, 0);
                    int i12 = c7639sQ3.P;
                    AB1 ab1N7 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp2, mmA2);
                    Ve3.g(c7639sQ3, mp3, ab1N7);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i12))) {
                        AbstractC6494o8.n(i12, c7639sQ3, i12, mp4);
                    }
                    Ve3.g(c7639sQ3, mp5, interfaceC3170bi1C7);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_title, c7639sQ3), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ3, 0, 0, 65530);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_intro, c7639sQ3), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                    DA2.b(AbstractC7896tN0.h(c2527Yh1, 4, c7639sQ3, R.string.settings_safety_faces_say_hint, c7639sQ3), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                    c7639sQ3.r(true);
                    c7639sQ3.r(true);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f3));
                    float f4 = 8;
                    C2628Zg2 c2628Zg2 = (C2628Zg2) obj13;
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(f4), AbstractC8255ui.g(f4), 0, 0, null, ZF2.m(-1619865502, c7639sQ3, new C7689sc(z3, c2628Zg2, 2)), c7639sQ3, 1573296, 57);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 16));
                    MM mmA3 = KM.a(AbstractC8255ui.g(10), c1206Lp, c7639sQ3, 6);
                    int i13 = c7639sQ3.P;
                    AB1 ab1N8 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C8 = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp2, mmA3);
                    Ve3.g(c7639sQ3, mp3, ab1N8);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i13))) {
                        AbstractC6494o8.n(i13, c7639sQ3, i13, mp4);
                    }
                    Ve3.g(c7639sQ3, mp5, interfaceC3170bi1C8);
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C0082Au c0082AuA = AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ3, 14);
                    QW1 qw1B = RW1.b(f3);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ3.b0(-375286817);
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj11;
                    boolean zG3 = c7639sQ3.g(interfaceC0035Ai0);
                    Object objQ4 = c7639sQ3.Q();
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj15;
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj14;
                    if (zG3) {
                        obj4 = obj10;
                    } else {
                        obj4 = obj10;
                        if (objQ4 != obj4) {
                            r7 = 0;
                            obj5 = objQ4;
                        }
                        c7639sQ3.r(r7);
                        IH.c((InterfaceC0035Ai0) obj5, interfaceC3170bi1D, false, qw1B, c0082AuA, null, null, null, null, ZF2.m(165497989, c7639sQ3, new C1670Qb0((C1404Nm2) obj12, r7)), c7639sQ3, 805306416, 484);
                        boolean z5 = !c2628Zg2.isEmpty();
                        QW1 qw1B2 = RW1.b(f3);
                        InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                        c7639sQ3.b0(-375263412);
                        zG = c7639sQ3.g(interfaceC0035Ai0);
                        Object objQ5 = c7639sQ3.Q();
                        obj6 = objQ5;
                        if (zG || objQ5 == obj4) {
                            Object c1566Pb0 = new C1566Pb0((XZ0) interfaceC0035Ai0, interfaceC6123mk1, interfaceC6123mk2, 1);
                            c7639sQ3.l0(c1566Pb0);
                            obj6 = c1566Pb0;
                        }
                        c7639sQ3.r(false);
                        IH.g((InterfaceC0035Ai0) obj6, interfaceC3170bi1D2, z5, qw1B2, null, null, null, null, null, AO.a, c7639sQ3, 805306416, 496);
                        c7639sQ3.r(true);
                        c7639sQ3.r(true);
                    }
                    r7 = 0;
                    Object c1566Pb1 = new C1566Pb0((XZ0) interfaceC0035Ai0, interfaceC6123mk1, interfaceC6123mk2, false ? 1 : 0);
                    c7639sQ3.l0(c1566Pb1);
                    obj5 = c1566Pb1;
                    c7639sQ3.r(r7);
                    IH.c((InterfaceC0035Ai0) obj5, interfaceC3170bi1D, false, qw1B, c0082AuA, null, null, null, null, ZF2.m(165497989, c7639sQ3, new C1670Qb0((C1404Nm2) obj12, r7)), c7639sQ3, 805306416, 484);
                    boolean z6 = !c2628Zg2.isEmpty();
                    QW1 qw1B3 = RW1.b(f3);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                    c7639sQ3.b0(-375263412);
                    zG = c7639sQ3.g(interfaceC0035Ai0);
                    Object objQ6 = c7639sQ3.Q();
                    obj6 = objQ6;
                    if (zG) {
                        Object c1566Pb2 = new C1566Pb0((XZ0) interfaceC0035Ai0, interfaceC6123mk1, interfaceC6123mk2, 1);
                        c7639sQ3.l0(c1566Pb2);
                        obj6 = c1566Pb2;
                    } else {
                        Object c1566Pb3 = new C1566Pb0((XZ0) interfaceC0035Ai0, interfaceC6123mk1, interfaceC6123mk2, 1);
                        c7639sQ3.l0(c1566Pb3);
                        obj6 = c1566Pb3;
                    }
                    c7639sQ3.r(false);
                    IH.g((InterfaceC0035Ai0) obj6, interfaceC3170bi1D3, z6, qw1B3, null, null, null, null, null, AO.a, c7639sQ3, 805306416, 496);
                    c7639sQ3.r(true);
                    c7639sQ3.r(true);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj15;
                    AbstractC2904ai3.j(AbstractC6726p03.j0(), AbstractC5952m63.i(R.string.settings_safety_messages_alerts_title, c7639sQ4), null, AbstractC5952m63.i(R.string.settings_safety_messages_alerts_subtitle, c7639sQ4), 0L, null, false, "messages.alerts", ZF2.m(-1314617376, c7639sQ4, new C7545s4(1, (C3639dU) ((WU) obj11), interfaceC6123mk3, (Context) obj12)), c7639sQ4, 113246208, 116);
                    float f5 = 20;
                    AbstractC3538d53.d(0, c7639sQ4, ((Boolean) AbstractC6494o8.s(c2527Yh1, f5, c7639sQ4, interfaceC6123mk3)).booleanValue());
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f5));
                    if (z3) {
                        c7639sQ4.b0(-1213004092);
                        AbstractC5016ic3.a(0, c7639sQ4);
                        c7639sQ4.r(false);
                    } else {
                        c7639sQ4.b0(-1212922500);
                        AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_autoreply_title, c7639sQ4), null, AbstractC5952m63.i(R.string.settings_safety_autoreply_subtitle, c7639sQ4), 0L, null, false, "messages.autoreply", ZF2.m(1586304700, c7639sQ4, new C9416z3(9, (XZ0) ((InterfaceC0035Ai0) obj14))), c7639sQ4, 113246208, 116);
                        c7639sQ4.r(false);
                    }
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f5));
                    AbstractC2904ai3.h(AbstractC6726p03.L(), AbstractC5952m63.i(R.string.settings_safety_messages_groups_title, c7639sQ4), AbstractC5952m63.i(R.string.settings_safety_messages_groups_subtitle, c7639sQ4), (InterfaceC0035Ai0) obj13, null, 0L, "page.wa_groups", c7639sQ4, 1572864);
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, 24));
                }
                return ug2;
            case 4:
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj;
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= c7639sQ5.i(interfaceC0555Fi0) ? 4 : 2;
                }
                if ((iIntValue2 & 91) == 18 && c7639sQ5.F()) {
                    c7639sQ5.V();
                    return ug2;
                }
                MM mmA4 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ5, 0);
                int i14 = c7639sQ5.P;
                AB1 ab1N9 = c7639sQ5.n();
                InterfaceC3170bi1 interfaceC3170bi1C9 = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
                boolean z7 = c7639sQ5.a instanceof InterfaceC5041ii;
                if (!z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ5.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(interfaceC0035Ai1);
                } else {
                    c7639sQ5.o0();
                }
                MP mp6 = C4962iQ.f;
                Ve3.g(c7639sQ5, mp6, mmA4);
                MP mp7 = C4962iQ.e;
                Ve3.g(c7639sQ5, mp7, ab1N9);
                MP mp8 = C4962iQ.g;
                if (!c7639sQ5.O) {
                    obj7 = obj10;
                    if (!AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i14))) {
                    }
                    mp = C4962iQ.d;
                    Ve3.g(c7639sQ5, mp, interfaceC3170bi1C9);
                    C1309Mp c1309Mp = C8289uq0.Y;
                    InterfaceC3170bi1 interfaceC3170bi1H = d.h(c2527Yh1, 48, 0.0f, 2);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ5, 48);
                    i = c7639sQ5.P;
                    ab1N = c7639sQ5.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1H);
                    if (z7) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, mp6, c3118bX1B);
                    Ve3.g(c7639sQ5, mp7, ab1N);
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ5, i, mp8);
                    }
                    Ve3.g(c7639sQ5, mp, interfaceC3170bi1C);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    i2 = c7639sQ5.P;
                    ab1N2 = c7639sQ5.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, layoutWeightElement2);
                    if (z7) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, mp6, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ5, mp7, ab1N2);
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ5, i2, mp8);
                    }
                    Ve3.g(c7639sQ5, mp, interfaceC3170bi1C2);
                    c7639sQ5.b0(1867413905);
                    if (((String) obj15).length() == 0) {
                        DA2.b((String) obj14, null, AbstractC7766st1.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.s, c7639sQ5, 384, 1572864, 65530);
                    }
                    c7639sQ5.r(false);
                    interfaceC0555Fi0.j(c7639sQ5, Integer.valueOf(iIntValue2 & 14));
                    c7639sQ5.r(true);
                    str = (String) obj13;
                    InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.l(c2527Yh1, AbstractC7231qt1.h), RW1.a), false, str, new C6058mW1(0), (InterfaceC0035Ai0) obj11, 1);
                    c7639sQ5.b0(-431003971);
                    zG2 = c7639sQ5.g(str);
                    objQ = c7639sQ5.Q();
                    if (zG2) {
                        Object by0 = new BY0(str, 9);
                        c7639sQ5.l0(by0);
                        obj8 = by0;
                    } else {
                        obj8 = objQ;
                        if (objQ == obj7) {
                            Object by1 = new BY0(str, 9);
                            c7639sQ5.l0(by1);
                            obj8 = by1;
                        }
                    }
                    c7639sQ5.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) obj8);
                    interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                    i3 = c7639sQ5.P;
                    ab1N3 = c7639sQ5.n();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1B2);
                    if (z7) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, mp6, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ5, mp7, ab1N3);
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ5, i3, mp8);
                    }
                    Ve3.g(c7639sQ5, mp, interfaceC3170bi1C3);
                    C6986pz0 c6986pz0D = AbstractC3707di3.d();
                    if (z3) {
                        j = AbstractC7766st1.d;
                    } else {
                        j = AbstractC7766st1.i;
                    }
                    AbstractC3760dw0.a(c6986pz0D, null, d.l(c2527Yh1, 20), j, c7639sQ5, 432, 0);
                    c7639sQ5.r(true);
                    c7639sQ5.r(true);
                    InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh1, 1.0f);
                    interfaceC2232Vl2 = (InterfaceC2232Vl2) obj12;
                    if (((Boolean) ((InterfaceC6123mk1) interfaceC2232Vl2).getValue()).booleanValue()) {
                        f = 2;
                    } else {
                        f = 1;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1F = d.f(interfaceC3170bi1D4, f);
                    if (((Boolean) interfaceC2232Vl2.getValue()).booleanValue()) {
                        jB = AbstractC7766st1.e;
                    } else {
                        jB = C8427vM.b(0.55f, AbstractC7766st1.c);
                    }
                    AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1F, jB, AbstractC5416k63.a), c7639sQ5, 0);
                    c7639sQ5.r(true);
                    return ug2;
                }
                obj7 = obj10;
                AbstractC6494o8.n(i14, c7639sQ5, i14, mp8);
                mp = C4962iQ.d;
                Ve3.g(c7639sQ5, mp, interfaceC3170bi1C9);
                C1309Mp c1309Mp2 = C8289uq0.Y;
                InterfaceC3170bi1 interfaceC3170bi1H2 = d.h(c2527Yh1, 48, 0.0f, 2);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, c7639sQ5, 48);
                i = c7639sQ5.P;
                ab1N = c7639sQ5.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1H2);
                if (z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ5.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(interfaceC0035Ai1);
                } else {
                    c7639sQ5.o0();
                }
                Ve3.g(c7639sQ5, mp6, c3118bX1B);
                Ve3.g(c7639sQ5, mp7, ab1N);
                if (c7639sQ5.O) {
                    AbstractC6494o8.n(i, c7639sQ5, i, mp8);
                } else {
                    AbstractC6494o8.n(i, c7639sQ5, i, mp8);
                }
                Ve3.g(c7639sQ5, mp, interfaceC3170bi1C);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i2 = c7639sQ5.P;
                ab1N2 = c7639sQ5.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, layoutWeightElement3);
                if (z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ5.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(interfaceC0035Ai1);
                } else {
                    c7639sQ5.o0();
                }
                Ve3.g(c7639sQ5, mp6, interfaceC2611Zc1E);
                Ve3.g(c7639sQ5, mp7, ab1N2);
                if (c7639sQ5.O) {
                    AbstractC6494o8.n(i2, c7639sQ5, i2, mp8);
                } else {
                    AbstractC6494o8.n(i2, c7639sQ5, i2, mp8);
                }
                Ve3.g(c7639sQ5, mp, interfaceC3170bi1C2);
                c7639sQ5.b0(1867413905);
                if (((String) obj15).length() == 0) {
                    DA2.b((String) obj14, null, AbstractC7766st1.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7766st1.s, c7639sQ5, 384, 1572864, 65530);
                }
                c7639sQ5.r(false);
                interfaceC0555Fi0.j(c7639sQ5, Integer.valueOf(iIntValue2 & 14));
                c7639sQ5.r(true);
                str = (String) obj13;
                InterfaceC3170bi1 interfaceC3170bi1E2 = androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.l(c2527Yh1, AbstractC7231qt1.h), RW1.a), false, str, new C6058mW1(0), (InterfaceC0035Ai0) obj11, 1);
                c7639sQ5.b0(-431003971);
                zG2 = c7639sQ5.g(str);
                objQ = c7639sQ5.Q();
                if (zG2) {
                    obj8 = objQ;
                    if (objQ == obj7) {
                        Object by2 = new BY0(str, 9);
                        c7639sQ5.l0(by2);
                        obj8 = by2;
                    }
                } else {
                    Object by3 = new BY0(str, 9);
                    c7639sQ5.l0(by3);
                    obj8 = by3;
                }
                c7639sQ5.r(false);
                InterfaceC3170bi1 interfaceC3170bi1B3 = AbstractC5673l42.b(interfaceC3170bi1E2, false, (InterfaceC0139Bi0) obj8);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                i3 = c7639sQ5.P;
                ab1N3 = c7639sQ5.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1B3);
                if (z7) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ5.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(interfaceC0035Ai1);
                } else {
                    c7639sQ5.o0();
                }
                Ve3.g(c7639sQ5, mp6, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ5, mp7, ab1N3);
                if (c7639sQ5.O) {
                    AbstractC6494o8.n(i3, c7639sQ5, i3, mp8);
                } else {
                    AbstractC6494o8.n(i3, c7639sQ5, i3, mp8);
                }
                Ve3.g(c7639sQ5, mp, interfaceC3170bi1C3);
                C6986pz0 c6986pz0D2 = AbstractC3707di3.d();
                if (z3) {
                    j = AbstractC7766st1.d;
                } else {
                    j = AbstractC7766st1.i;
                }
                AbstractC3760dw0.a(c6986pz0D2, null, d.l(c2527Yh1, 20), j, c7639sQ5, 432, 0);
                c7639sQ5.r(true);
                c7639sQ5.r(true);
                InterfaceC3170bi1 interfaceC3170bi1D5 = d.d(c2527Yh1, 1.0f);
                interfaceC2232Vl2 = (InterfaceC2232Vl2) obj12;
                if (((Boolean) ((InterfaceC6123mk1) interfaceC2232Vl2).getValue()).booleanValue()) {
                    f = 2;
                } else {
                    f = 1;
                }
                InterfaceC3170bi1 interfaceC3170bi1F2 = d.f(interfaceC3170bi1D5, f);
                if (((Boolean) interfaceC2232Vl2.getValue()).booleanValue()) {
                    jB = AbstractC7766st1.e;
                } else {
                    jB = C8427vM.b(0.55f, AbstractC7766st1.c);
                }
                AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1F2, jB, AbstractC5416k63.a), c7639sQ5, 0);
                c7639sQ5.r(true);
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                C5806la1 c5806la1 = new C5806la1(9, (boolean[]) obj12, (InterfaceC0035Ai0) obj14);
                boolean z8 = !AbstractC6230n83.c((InterfaceC6123mk1) obj15);
                c7639sQ6.b0(-1423369838);
                C1396Nk2 c1396Nk2 = (C1396Nk2) obj11;
                boolean zG4 = c7639sQ6.g(c1396Nk2);
                Object objQ7 = c7639sQ6.Q();
                if (zG4 || objQ7 == obj10) {
                    z = false;
                    Object c6963pt1 = new C6963pt1(c1396Nk2, 0);
                    c7639sQ6.l0(c6963pt1);
                    obj9 = c6963pt1;
                } else {
                    z = false;
                    obj9 = objQ7;
                }
                c7639sQ6.r(z);
                AbstractC5312ji3.g((S72) obj13, c5806la1, z8, this.Q, (InterfaceC0139Bi0) obj9, c7639sQ6, 8);
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_screenlock_test_body, c7639sQ7);
                    ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ7, 0, 0, 65530);
                    float f6 = AbstractC7156qc1.c;
                    AbstractC4857i13.a(c7639sQ7, d.f(c2527Yh1, f6));
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj15;
                    String strI4 = AbstractC5952m63.i(((Boolean) interfaceC6123mk4.getValue()).booleanValue() ? R.string.settings_safety_screenlock_testing : R.string.settings_safety_screenlock_test_button, c7639sQ7);
                    if (((Boolean) interfaceC6123mk4.getValue()).booleanValue() || !z3) {
                        f2 = 1.0f;
                        z2 = false;
                    } else {
                        z2 = true;
                        f2 = 1.0f;
                    }
                    AbstractC3248c11.a(strI4, new C0474Eo((C3639dU) ((WU) obj11), (InterfaceC6123mk1) obj15, (InterfaceC6123mk1) obj14, (Context) obj13, (InterfaceC6123mk1) obj12), d.d(c2527Yh1, f2), null, z2, 0L, c7639sQ7, 384, 40);
                    FG0 fg0 = (FG0) ((InterfaceC6123mk1) obj14).getValue();
                    if (fg0 != null) {
                        AbstractC4857i13.a(c7639sQ7, d.f(c2527Yh1, f6));
                        AbstractC2904ai3.a(fg0.b, null, fg0.a ? EnumC4567gx.O : EnumC4567gx.Q, c7639sQ7, 0, 2);
                    }
                }
                return ug2;
            case 7:
                return c(obj, obj2, obj3);
            case 8:
                return e(obj, obj2, obj3);
            case 9:
                return f(obj, obj2, obj3);
            default:
                InterfaceC3385cX1 interfaceC3385cX2 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                if ((iIntValue3 & 14) == 0) {
                    iIntValue3 |= c7639sQ8.g(interfaceC3385cX2) ? 4 : 2;
                }
                if ((iIntValue3 & 91) == 18 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    c7639sQ8.b0(-410325544);
                    C2893ag2 c2893ag2 = (C2893ag2) obj13;
                    if (c2893ag2.b() && !c2893ag2.a()) {
                        c7639sQ8.b0(-410320749);
                        FW1 fw1 = (FW1) obj12;
                        if (!(fw1 != null && fw1.c())) {
                            AbstractC7956tb3.b(interfaceC3385cX2, AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.toolsui_snakes_roll_for_me, c7639sQ8), new JB((C3639dU) ((WU) obj11), i4), z3 && !c2893ag2.q, AbstractC4532go0.v, c7639sQ8, (iIntValue3 & 14) | 196608, 0);
                        }
                        c7639sQ8.r(false);
                        C6986pz0 c6986pz0R2 = AbstractC6726p03.r();
                        String strI5 = AbstractC5952m63.i(R.string.toolsui_snakes_room_resign, c7639sQ8);
                        c7639sQ8.b0(-410308688);
                        Object objQ8 = c7639sQ8.Q();
                        if (objQ8 == obj10) {
                            objQ8 = new C9176y82((InterfaceC6123mk1) obj15, 12);
                            c7639sQ8.l0(objQ8);
                        }
                        c7639sQ8.r(false);
                        AbstractC7956tb3.b(interfaceC3385cX2, c6986pz0R2, strI5, (InterfaceC0035Ai0) objQ8, false, AbstractC4532go0.w, c7639sQ8, (iIntValue3 & 14) | 199680, 8);
                    }
                    c7639sQ8.r(false);
                    C6986pz0 c6986pz0M = AbstractC6726p03.m();
                    String strI6 = AbstractC5952m63.i(R.string.toolsui_proom_act_chat, c7639sQ8);
                    c7639sQ8.b0(-410303893);
                    Object objQ9 = c7639sQ8.Q();
                    if (objQ9 == obj10) {
                        objQ9 = new C9176y82((InterfaceC6123mk1) obj14, 13);
                        c7639sQ8.l0(objQ9);
                    }
                    c7639sQ8.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX2, c6986pz0M, strI6, (InterfaceC0035Ai0) objQ9, false, null, c7639sQ8, (iIntValue3 & 14) | 3072, 24);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(S72 s72, boolean z, C1396Nk2 c1396Nk2, boolean[] zArr, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = 5;
        this.R = s72;
        this.Q = z;
        this.S = c1396Nk2;
        this.T = zArr;
        this.V = interfaceC0035Ai0;
        this.U = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(C2893ag2 c2893ag2, FW1 fw1, boolean z, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = 10;
        this.R = c2893ag2;
        this.T = fw1;
        this.Q = z;
        this.S = c3639dU;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6780pC(Object obj, boolean z, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, Object obj4, int i) {
        super(3);
        this.P = i;
        this.R = obj;
        this.Q = z;
        this.S = obj2;
        this.T = obj3;
        this.U = interfaceC6123mk1;
        this.V = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(String str, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, String str3, boolean z, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = 4;
        this.R = str;
        this.S = interfaceC0035Ai0;
        this.U = str2;
        this.V = str3;
        this.Q = z;
        this.T = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(boolean z, XZ0 xz0, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, Context context, XZ0 xz1) {
        super(3);
        this.P = 3;
        this.Q = z;
        this.R = xz0;
        this.U = interfaceC6123mk1;
        this.S = c3639dU;
        this.T = context;
        this.V = xz1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(boolean z, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = 6;
        this.Q = z;
        this.U = interfaceC6123mk1;
        this.S = c3639dU;
        this.V = interfaceC6123mk2;
        this.R = context;
        this.T = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(boolean z, InterfaceC6123mk1 interfaceC6123mk1, C7273r30 c7273r30, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = 8;
        this.Q = z;
        this.U = interfaceC6123mk1;
        this.R = c7273r30;
        this.S = context;
        this.V = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(boolean z, C2628Zg2 c2628Zg2, XZ0 xz0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C1404Nm2 c1404Nm2) {
        super(3);
        this.P = 2;
        this.Q = z;
        this.R = c2628Zg2;
        this.S = xz0;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.T = c1404Nm2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6780pC(boolean z, String str, String str2, ME me, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1) {
        super(3);
        this.P = 1;
        this.Q = z;
        this.R = str;
        this.S = str2;
        this.T = me;
        this.U = interfaceC0035Ai0;
        this.V = interfaceC0035Ai1;
    }
}
