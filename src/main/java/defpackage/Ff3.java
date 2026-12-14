package defpackage;

import android.content.Context;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ff3 {
    public static final void a(S72 s72, boolean z, C7639sQ c7639sQ, int i, int i2) {
        c7639sQ.d0(1686153197);
        boolean z2 = (i2 & 2) != 0 ? false : z;
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(-787241489);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(-787237142, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h("Aoede", h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-787234612, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h("", h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-787233044, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h("", h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(-787231444, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h("", h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C2819aP2(s72, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk1, null), UG2.a);
        if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3087bP2(s72, z2, i, i2, 0);
                return;
            }
            return;
        }
        c((String) interfaceC6123mk2.getValue(), (String) interfaceC6123mk3.getValue(), (String) interfaceC6123mk4.getValue(), (String) interfaceC6123mk5.getValue(), z2, new C3945ed((C3639dU) wu, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, s72, 10), c7639sQ, (i << 9) & 57344);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C3087bP2(s72, z2, i, i2, 1);
        }
    }

    public static final void b(long j, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-810854215);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "bars"), 0.0f, 1.0f, Ea3.d(Ea3.h(700, 0, null, 6), 1, 4), "barPhase", c7639sQ, 29112, 0);
            InterfaceC3170bi1 interfaceC3170bi1M = d.m(C2527Yh1.b, 16, 20);
            c7639sQ.b0(-1497884213);
            boolean zG = c7639sQ.g(c9184yA0C) | ((i2 & 14) == 4);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C1072Kh1(j, c9184yA0C, 2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(interfaceC3170bi1M, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WD(j, i, 10);
        }
    }

    public static final void c(String str, String str2, String str3, String str4, boolean z, C3945ed c3945ed, C7639sQ c7639sQ, int i) {
        String str5;
        int i2;
        String str6;
        String str7;
        String strI;
        int i3 = 2;
        c7639sQ.d0(-617226881);
        if ((i & 14) == 0) {
            str5 = str;
            i2 = (c7639sQ.g(str5) ? 4 : 2) | i;
        } else {
            str5 = str;
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(str4) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= c7639sQ.h(z) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(c3945ed) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-31991680);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new C4961iP2(context);
                c7639sQ.l0(objQ);
            }
            C4961iP2 c4961iP2 = (C4961iP2) objQ;
            c7639sQ.r(false);
            Object[] objArr = new Object[0];
            c7639sQ.b0(-31988418);
            boolean z2 = (i2 & 57344) == 16384;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new C3397ca1(z, i3);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(objArr, null, (InterfaceC0035Ai0) objQ2, c7639sQ, 8, 6);
            c7639sQ.b0(-31986743);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(EnumC4104fC1.MAYA, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ3;
            Object objI = AbstractC9355yo2.i(-31984728, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-31975635, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(V50.O, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C3889eP2(interfaceC6123mk2, c4961iP2, interfaceC6123mk4, null), (EnumC4104fC1) interfaceC6123mk2.getValue());
            A03.a(UG2.a, new C2316Wg2(c4961iP2, 13), c7639sQ);
            List list = BM2.a;
            EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) interfaceC6123mk2.getValue();
            int iOrdinal = ((EnumC4104fC1) interfaceC6123mk2.getValue()).ordinal();
            if (iOrdinal == 0) {
                str6 = str5;
            } else if (iOrdinal == 1) {
                str6 = str2;
            } else if (iOrdinal == 2) {
                str6 = str3;
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                str6 = str4;
            }
            YO2 yo2A = BM2.a(str6);
            String str8 = "Kore";
            if (yo2A == null) {
                int iOrdinal2 = enumC4104fC1.ordinal();
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        str8 = iOrdinal2 != 3 ? "Aoede" : "Charon";
                    } else {
                        str8 = "Algenib";
                    }
                }
            } else {
                if (yo2A.c == AbstractC4640hC1.b(enumC4104fC1)) {
                    str7 = yo2A.a;
                } else {
                    int iOrdinal3 = enumC4104fC1.ordinal();
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            str8 = iOrdinal3 != 3 ? "Aoede" : "Charon";
                        } else {
                            str8 = "Algenib";
                        }
                    }
                    str7 = str8;
                }
                str8 = str7;
            }
            C5442kC1 c5442kC1D = AbstractC4743hb3.d((EnumC4104fC1) interfaceC6123mk2.getValue());
            C6986pz0 c6986pz0A = Hf3.a();
            String strI2 = AbstractC5952m63.i(R.string.settings_core_voicepick_title, c7639sQ);
            c7639sQ.b0(-31946478);
            if (!z || ((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                strI = AbstractC5952m63.i(R.string.settings_core_voicepick_sub, c7639sQ);
            } else {
                List list2 = AbstractC4640hC1.a;
                strI = AbstractC1329Mu.i(AbstractC4640hC1.a((EnumC4104fC1) interfaceC6123mk2.getValue()).b, ": ", str8, new StringBuilder());
            }
            c7639sQ.r(false);
            C0761Hh2 c0761Hh2 = z ? new C0761Hh2(c4961iP2, interfaceC6123mk1, interfaceC6123mk3, 15) : null;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            long j = c5442kC1D.a;
            AbstractC2904ai3.j(c6986pz0A, strI2, null, strI, j, c0761Hh2, zBooleanValue, "voice_engine.voice", ZF2.m(537298656, c7639sQ, new C4425gP2(str8, j, c3945ed, interfaceC6123mk2, c4961iP2, interfaceC6123mk3, interfaceC6123mk4)), c7639sQ, 113246208, 4);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0798Hr(str, str2, str3, str4, z, c3945ed, i);
        }
    }

    public static final void d(EnumC4104fC1 enumC4104fC1, C0317Da2 c0317Da2, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-238485050);
        int i3 = 2;
        if ((i & 14) == 0) {
            i2 = (c7639sQ2.g(enumC4104fC1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ2.i(c0317Da2) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 1.0f;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
            float f2 = 14;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1D, RW1.b(C4506gi.b().P * f2));
            c4506gi.a();
            long j2 = C4506gi.c().f;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, j2, gd0);
            float f3 = AbstractC7156qc1.a;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(interfaceC3170bi1B, f3);
            int i5 = 6;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f3), C8289uq0.X, c7639sQ2, 6);
            int i6 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
            InterfaceC5939m40 interfaceC5939m40 = null;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ2, i6, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(1604359390);
            C5954m70 c5954m70 = EnumC4104fC1.W;
            C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
            while (c2974b0K.hasNext()) {
                EnumC4104fC1 enumC4104fC2 = (EnumC4104fC1) c2974b0K.next();
                boolean z2 = enumC4104fC2 == enumC4104fC1;
                long j3 = AbstractC4743hb3.d(enumC4104fC2).a;
                boolean z3 = z;
                int i7 = i5;
                InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(z2 ? C8427vM.b(0.18f, j3) : C8427vM.g, Ea3.h(200, 0, interfaceC5939m40, i5), "tabBg", c7639sQ, 432, 8);
                if (f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true);
                C4506gi c4506gi2 = C4506gi.a;
                c4506gi2.a();
                InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(layoutWeightElement, RW1.b((C4506gi.b().P * f2) - i3)), ((C8427vM) interfaceC2232Vl2A.getValue()).a, gd0);
                c7639sQ2.b0(1604375799);
                Object objQ = c7639sQ.Q();
                C6536oI c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                C1703Qj1 c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ2.r(false);
                c7639sQ2.b0(1604379135);
                boolean zG = c7639sQ2.g(enumC4104fC2) | ((i4 & 112) == 32);
                Object objQ2 = c7639sQ.Q();
                if (zG || objQ2 == c6536oI) {
                    objQ2 = new C7038q92(22, c0317Da2, enumC4104fC2);
                    c7639sQ2.l0(objQ2);
                }
                c7639sQ2.r(false);
                InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(a.d(interfaceC3170bi1B2, c1703Qj1, null, false, null, null, (InterfaceC0035Ai0) objQ2, 28), 0.0f, AbstractC7156qc1.c, 1);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                int i8 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1O);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                MP mp2 = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                    AbstractC6494o8.n(i8, c7639sQ2, i8, mp2);
                }
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                UB1 ub1A = AbstractC4640hC1.a(enumC4104fC2);
                ZA2 za2L = C6536oI.L();
                if (z2) {
                    j = j3;
                } else {
                    c4506gi2.a();
                    j = C4506gi.c().q;
                }
                DA2.b(ub1A.b, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                c7639sQ2 = c7639sQ;
                gd0 = gd0;
                z = z3;
                i5 = i7;
                f2 = f2;
                f = f;
                i3 = i3;
                interfaceC5939m40 = null;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(false);
            c7639sQ3.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2462Xr0(enumC4104fC1, c0317Da2, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0226  */
    /* JADX WARN: Code duplicated, block: B:105:0x0230  */
    /* JADX WARN: Code duplicated, block: B:106:0x0239  */
    /* JADX WARN: Code duplicated, block: B:109:0x0243  */
    /* JADX WARN: Code duplicated, block: B:110:0x024c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0256  */
    /* JADX WARN: Code duplicated, block: B:114:0x025f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0269  */
    /* JADX WARN: Code duplicated, block: B:118:0x0272  */
    /* JADX WARN: Code duplicated, block: B:121:0x027c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0285  */
    /* JADX WARN: Code duplicated, block: B:125:0x028f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0298  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:134:0x02be  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:141:0x02db  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:149:0x0301  */
    /* JADX WARN: Code duplicated, block: B:150:0x030a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0314  */
    /* JADX WARN: Code duplicated, block: B:154:0x031d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0327  */
    /* JADX WARN: Code duplicated, block: B:158:0x0330  */
    /* JADX WARN: Code duplicated, block: B:161:0x033a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0343  */
    /* JADX WARN: Code duplicated, block: B:165:0x034d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0356  */
    /* JADX WARN: Code duplicated, block: B:169:0x035f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0367  */
    /* JADX WARN: Code duplicated, block: B:173:0x0370  */
    /* JADX WARN: Code duplicated, block: B:174:0x0378  */
    /* JADX WARN: Code duplicated, block: B:177:0x0381  */
    /* JADX WARN: Code duplicated, block: B:178:0x0389  */
    /* JADX WARN: Code duplicated, block: B:181:0x0392  */
    /* JADX WARN: Code duplicated, block: B:182:0x039a  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:188:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:191:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:194:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:196:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:199:0x03da  */
    /* JADX WARN: Code duplicated, block: B:200:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:203:0x0465  */
    /* JADX WARN: Code duplicated, block: B:205:0x047c  */
    /* JADX WARN: Code duplicated, block: B:208:0x048f  */
    /* JADX WARN: Code duplicated, block: B:210:0x049e  */
    /* JADX WARN: Code duplicated, block: B:212:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:215:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:218:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:220:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:221:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:226:0x0519  */
    /* JADX WARN: Code duplicated, block: B:229:0x0521  */
    /* JADX WARN: Code duplicated, block: B:231:0x0527  */
    /* JADX WARN: Code duplicated, block: B:233:0x052e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0532  */
    /* JADX WARN: Code duplicated, block: B:236:0x0557  */
    /* JADX WARN: Code duplicated, block: B:238:0x055b  */
    /* JADX WARN: Code duplicated, block: B:241:0x056c  */
    /* JADX WARN: Code duplicated, block: B:247:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:249:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:253:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:98:0x020f  */
    public static final void e(YO2 yo2, boolean z, boolean z2, long j, boolean z3, C1591Ph1 c1591Ph1, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        long j2;
        C2527Yh1 c2527Yh1;
        MP mp;
        MM mmA;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        String str;
        Integer numValueOf;
        String strI;
        String str2;
        long j3;
        int i3;
        C2527Yh1 c2527Yh2;
        float f;
        float f2;
        float f3;
        int i4;
        C2527Yh1 c2527Yh3;
        boolean z4;
        boolean z5;
        float f4;
        int i5;
        Object objQ;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i6;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C6986pz0 c6986pz0F0;
        int i7;
        c7639sQ.d0(-1094587530);
        int i8 = (i & 14) == 0 ? (c7639sQ.g(yo2) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i8 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i8 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i8 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i8 |= c7639sQ.h(z3) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i8 |= c7639sQ.i(c1591Ph1) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i8 |= c7639sQ.i(interfaceC0035Ai0) ? 1048576 : 524288;
        }
        int i9 = i8;
        if ((2995931 & i9) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                j2 = j;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().j;
            }
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(j2, Ea3.h(200, 0, null, 6), "rowBorder", c7639sQ, 432, 8);
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh4 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh4, 1.0f);
            float f5 = 14;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1D, RW1.b(C4506gi.b().P * f5));
            float f6 = z ? (float) 1.5d : 1;
            long j4 = ((C8427vM) interfaceC2232Vl2A.getValue()).a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(f6, j4, interfaceC3170bi1A, RW1.b(C4506gi.b().P * f5));
            long jB = z ? C8427vM.b(0.07f, j) : C8427vM.g;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1B, jB, gd0);
            c7639sQ.b0(-102210296);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D2 = a.d(interfaceC3170bi1B2, (C1703Qj1) objQ2, null, false, null, null, interfaceC0035Ai0, 28);
            float f7 = AbstractC7156qc1.c;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1D2, f7, f7);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i10 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z6 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z6) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N3);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O) {
                c2527Yh1 = c2527Yh4;
            } else {
                c2527Yh1 = c2527Yh4;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i2 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                if (z6) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                c7639sQ.b0(8491071);
                str = yo2.b;
                switch (str) {
                    case "Lively":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_lively);
                        break;
                    case "Mature":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_mature);
                        break;
                    case "Smooth":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_smooth);
                        break;
                    case "Upbeat":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_upbeat);
                        break;
                    case "Friendly":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_friendly);
                        break;
                    case "Excitable":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_excitable);
                        break;
                    case "Informative":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_informative);
                        break;
                    case "Youthful":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_youthful);
                        break;
                    case "Even":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_even);
                        break;
                    case "Firm":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_firm);
                        break;
                    case "Soft":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_soft);
                        break;
                    case "Warm":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_warm);
                        break;
                    case "Easy-going":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_easy_going);
                        break;
                    case "Clear":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_clear);
                        break;
                    case "Gravelly":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_gravelly);
                        break;
                    case "Knowledgeable":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_knowledgeable);
                        break;
                    case "Forward":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_forward);
                        break;
                    case "Breathy":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_breathy);
                        break;
                    case "Breezy":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_breezy);
                        break;
                    case "Bright":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_bright);
                        break;
                    case "Casual":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_casual);
                        break;
                    case "Gentle":
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_gentle);
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
                if (numValueOf == null) {
                    strI = null;
                } else {
                    strI = AbstractC5952m63.i(numValueOf.intValue(), c7639sQ);
                }
                if (strI == null) {
                    str2 = str;
                } else {
                    str2 = strI;
                }
                c7639sQ.r(false);
                ZA2 za2N = C6536oI.N();
                if (z) {
                    c4506gi.a();
                    j3 = C4506gi.c().p;
                } else {
                    c4506gi.a();
                    j3 = C4506gi.c().q;
                }
                DA2.b(str2, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(yo2.a, null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                c7639sQ.b0(-1383983031);
                if (z2) {
                    i3 = i9;
                    b(j, c7639sQ, (i3 >> 9) & 14);
                    c2527Yh2 = c2527Yh1;
                    f = f7;
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f));
                } else {
                    i3 = i9;
                    c2527Yh2 = c2527Yh1;
                    f = f7;
                }
                c7639sQ.r(false);
                f2 = f;
                c7639sQ.b0(-1383978517);
                if (z3) {
                    InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(d.l(c2527Yh2, 38), RW1.a);
                    if (z2) {
                        f4 = 0.28f;
                    } else {
                        f4 = 0.14f;
                    }
                    i5 = i3;
                    InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(interfaceC3170bi1A2, C8427vM.b(f4, j), gd0);
                    c7639sQ.b0(-1383970073);
                    objQ = c7639sQ.Q();
                    if (objQ == c6536oI) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    c7639sQ.r(false);
                    c2527Yh3 = c2527Yh2;
                    InterfaceC3170bi1 interfaceC3170bi1D3 = a.d(interfaceC3170bi1B3, (C1703Qj1) objQ, null, false, null, null, c1591Ph1, 28);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    i6 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
                    if (z6) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, mp3, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                    if (z2) {
                        c6986pz0F0 = AbstractC6726p03.r0();
                    } else {
                        c6986pz0F0 = AbstractC6726p03.f0();
                    }
                    C6986pz0 c6986pz0 = c6986pz0F0;
                    if (z2) {
                        i7 = R.string.settings_core_voicepick_stop;
                    } else {
                        i7 = R.string.settings_core_voicepick_play;
                    }
                    i4 = i5;
                    z5 = true;
                    f3 = f2;
                    z4 = false;
                    AbstractC3760dw0.a(c6986pz0, AbstractC5952m63.i(i7, c7639sQ), d.l(c2527Yh3, 19), j, c7639sQ, (i4 & 7168) | 384, 0);
                    c7639sQ.r(true);
                } else {
                    f3 = f2;
                    i4 = i3;
                    c2527Yh3 = c2527Yh2;
                    z4 = false;
                    z5 = true;
                }
                c7639sQ.r(z4);
                c7639sQ.b0(-1383948770);
                if (z) {
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, f3));
                    AbstractC3760dw0.a(AbstractC6726p03.w0(), AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ), d.l(c2527Yh3, 20), j, c7639sQ, (i4 & 7168) | 384, 0);
                }
                c7639sQ.r(z4);
                c7639sQ.r(z5);
            }
            AbstractC6494o8.n(i10, c7639sQ, i10, mp4);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i2 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
            if (z6) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, mmA);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            } else {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            c7639sQ.b0(8491071);
            str = yo2.b;
            switch (str) {
                case -2018566247:
                    if (str.equals("Lively")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_lively);
                    }
                    break;
                case -1997369304:
                    if (str.equals("Mature")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_mature);
                    }
                    break;
                case -1814666802:
                    if (str.equals("Smooth")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_smooth);
                    }
                    break;
                case -1755035407:
                    if (str.equals("Upbeat")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_upbeat);
                    }
                    break;
                case -1358410549:
                    if (str.equals("Friendly")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_friendly);
                    }
                    break;
                case -691735819:
                    if (str.equals("Excitable")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_excitable);
                    }
                    break;
                case -658498084:
                    if (str.equals("Informative")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_informative);
                    }
                    break;
                case -615070230:
                    if (str.equals("Youthful")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_youthful);
                    }
                    break;
                case 2172218:
                    if (str.equals("Even")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_even);
                    }
                    break;
                case 2189918:
                    if (str.equals("Firm")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_firm);
                    }
                    break;
                case 2582602:
                    if (str.equals("Soft")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_soft);
                    }
                    break;
                case 2688677:
                    if (str.equals("Warm")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_warm);
                    }
                    break;
                case 56380559:
                    if (str.equals("Easy-going")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_easy_going);
                    }
                    break;
                case 65193517:
                    if (str.equals("Clear")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_clear);
                    }
                    break;
                case 170806004:
                    if (str.equals("Gravelly")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_gravelly);
                    }
                    break;
                case 875151032:
                    if (str.equals("Knowledgeable")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_knowledgeable);
                    }
                    break;
                case 987507365:
                    if (str.equals("Forward")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_forward);
                    }
                    break;
                case 1805704185:
                    if (str.equals("Breathy")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_breathy);
                    }
                    break;
                case 1997915215:
                    if (str.equals("Breezy")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_breezy);
                    }
                    break;
                case 1998035738:
                    if (str.equals("Bright")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_bright);
                    }
                    break;
                case 2011276171:
                    if (str.equals("Casual")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_casual);
                    }
                    break;
                case 2129337277:
                    if (str.equals("Gentle")) {
                        numValueOf = Integer.valueOf(R.string.settings_core_voicepick_char_gentle);
                    }
                    break;
                default:
                    numValueOf = null;
                    break;
            }
            if (numValueOf == null) {
                strI = null;
            } else {
                strI = AbstractC5952m63.i(numValueOf.intValue(), c7639sQ);
            }
            if (strI == null) {
                str2 = str;
            } else {
                str2 = strI;
            }
            c7639sQ.r(false);
            ZA2 za2N2 = C6536oI.N();
            if (z) {
                c4506gi.a();
                j3 = C4506gi.c().p;
            } else {
                c4506gi.a();
                j3 = C4506gi.c().q;
            }
            DA2.b(str2, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N2, c7639sQ, 0, 0, 65530);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(yo2.a, null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.b0(-1383983031);
            if (z2) {
                i3 = i9;
                b(j, c7639sQ, (i3 >> 9) & 14);
                c2527Yh2 = c2527Yh1;
                f = f7;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f));
            } else {
                i3 = i9;
                c2527Yh2 = c2527Yh1;
                f = f7;
            }
            c7639sQ.r(false);
            f2 = f;
            c7639sQ.b0(-1383978517);
            if (z3) {
                InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(d.l(c2527Yh2, 38), RW1.a);
                if (z2) {
                    f4 = 0.28f;
                } else {
                    f4 = 0.14f;
                }
                i5 = i3;
                InterfaceC3170bi1 interfaceC3170bi1B4 = a.b(interfaceC3170bi1A3, C8427vM.b(f4, j), gd0);
                c7639sQ.b0(-1383970073);
                objQ = c7639sQ.Q();
                if (objQ == c6536oI) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c7639sQ.r(false);
                c2527Yh3 = c2527Yh2;
                InterfaceC3170bi1 interfaceC3170bi1D4 = a.d(interfaceC3170bi1B4, (C1703Qj1) objQ, null, false, null, null, c1591Ph1, 28);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i6 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
                if (z6) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp3, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                if (z2) {
                    c6986pz0F0 = AbstractC6726p03.r0();
                } else {
                    c6986pz0F0 = AbstractC6726p03.f0();
                }
                C6986pz0 c6986pz1 = c6986pz0F0;
                if (z2) {
                    i7 = R.string.settings_core_voicepick_stop;
                } else {
                    i7 = R.string.settings_core_voicepick_play;
                }
                i4 = i5;
                z5 = true;
                f3 = f2;
                z4 = false;
                AbstractC3760dw0.a(c6986pz1, AbstractC5952m63.i(i7, c7639sQ), d.l(c2527Yh3, 19), j, c7639sQ, (i4 & 7168) | 384, 0);
                c7639sQ.r(true);
            } else {
                f3 = f2;
                i4 = i3;
                c2527Yh3 = c2527Yh2;
                z4 = false;
                z5 = true;
            }
            c7639sQ.r(z4);
            c7639sQ.b0(-1383948770);
            if (z) {
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, f3));
                AbstractC3760dw0.a(AbstractC6726p03.w0(), AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ), d.l(c2527Yh3, 20), j, c7639sQ, (i4 & 7168) | 384, 0);
            }
            c7639sQ.r(z4);
            c7639sQ.r(z5);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4693hP2(yo2, z, z2, j, z3, c1591Ph1, interfaceC0035Ai0, i);
        }
    }

    public static void f(C2878ad2 c2878ad2, List list, C8979xQ c8979xQ) {
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int iC = c2878ad2.c((C5695l9) list.get(i));
                int iH = c2878ad2.H(c2878ad2.p(iC), c2878ad2.b);
                Object obj = iH < c2878ad2.f(c2878ad2.p(iC + 1), c2878ad2.b) ? c2878ad2.c[c2878ad2.g(iH)] : C6300nQ.a;
                BO1 bo1 = obj instanceof BO1 ? (BO1) obj : null;
                if (bo1 != null) {
                    bo1.b = c8979xQ;
                }
            }
        }
    }

    public static boolean g(String str, List list) {
        int i;
        int size;
        ArrayList arrayListI = i(str);
        if (arrayListI.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayListI2 = i((String) it.next());
            if (!arrayListI2.isEmpty()) {
                if (arrayListI.size() <= arrayListI2.size() && (size = arrayListI2.size() - arrayListI.size()) >= 0) {
                    int i2 = 0;
                    while (true) {
                        int size2 = arrayListI.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            if (!AbstractC2894ag3.b(arrayListI2.get(i2 + i3), arrayListI.get(i3))) {
                                if (i2 == size) {
                                    break;
                                }
                                i2++;
                            }
                        }
                        return true;
                    }
                }
                if (arrayListI.size() >= 2) {
                    HashSet hashSetO0 = AbstractC6552oM.o0(arrayListI2);
                    if (arrayListI.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it2 = arrayListI.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if (hashSetO0.contains((String) it2.next()) && (i = i + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                    if (((double) i) / ((double) arrayListI.size()) >= 0.75d) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public static final ExtractedText h(C6775pA2 c6775pA2) {
        ExtractedText extractedText = new ExtractedText();
        String str = c6775pA2.a.O;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = c6775pA2.b;
        extractedText.selectionStart = SA2.e(j);
        extractedText.selectionEnd = SA2.d(j);
        extractedText.flags = !AbstractC5868ln2.y(c6775pA2.a.O, '\n') ? 1 : 0;
        return extractedText;
    }

    public static ArrayList i(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        int i = 0;
        while (true) {
            char c = ' ';
            if (i >= length) {
                break;
            }
            char cCharAt = lowerCase.charAt(i);
            int type = Character.getType(cCharAt);
            if (Character.isLetterOrDigit(cCharAt) || type == 6 || type == 8 || type == 7) {
                c = cCharAt;
            }
            sb.append(c);
            i++;
        }
        List listD0 = AbstractC5868ln2.d0(sb.toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
