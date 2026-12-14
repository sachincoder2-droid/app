package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: jf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5297jf3 {
    public static final void a(S72 s72, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-542608312);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
        c7639sQ.b0(208280058);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(s72.i(), h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(208282375, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(208284268, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(null, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(208286183, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(208288036, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h("", h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(208289639, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(208291444, c7639sQ, false);
        if (objI6 == c6536oI) {
            objI6 = T03.h(null, h53);
            c7639sQ.l0(objI6);
        }
        c7639sQ.r(false);
        AbstractC2904ai3.d(AbstractC5952m63.i(R.string.settings_voice_images_title, c7639sQ), "optional.images", ZF2.m(209488426, c7639sQ, new C1897Sg(interfaceC6123mk1, interfaceC6123mk3, s72, interfaceC6123mk2, interfaceC6123mk4, cg2H, (C3639dU) wu, interfaceC6123mk5, interfaceC6123mk6, (InterfaceC6123mk1) objI6, context)), c7639sQ, 432);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:105:0x024e  */
    /* JADX WARN: Code duplicated, block: B:106:0x025b  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:111:0x030c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0339  */
    /* JADX WARN: Code duplicated, block: B:117:0x039f  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:122:0x041a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0451  */
    /* JADX WARN: Code duplicated, block: B:126:0x045e  */
    /* JADX WARN: Code duplicated, block: B:129:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:132:0x056f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0576  */
    /* JADX WARN: Code duplicated, block: B:136:0x057e  */
    /* JADX WARN: Code duplicated, block: B:141:0x059c  */
    /* JADX WARN: Code duplicated, block: B:146:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:147:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:150:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:151:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:156:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x0664  */
    public static final void b(C0615Fx0 c0615Fx0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        C0615Fx0 c0615Fx1;
        int i3;
        MP mp;
        MP mp2;
        Object objQ;
        MP mp3;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk1;
        C2527Yh1 c2527Yh1;
        float f;
        C2527Yh1 c2527Yh2;
        Object objQ3;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object obj;
        C2527Yh1 c2527Yh3;
        float f2;
        Object objQ4;
        Object obj2;
        InterfaceC6123mk1 interfaceC6123mk3;
        int i4;
        InterfaceC6123mk1 interfaceC6123mk4;
        Object objQ5;
        C3118bX1 c3118bX1B;
        int i5;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        boolean z;
        boolean z2;
        boolean zG;
        Object objQ6;
        C0615Fx0 c0615Fx2;
        Object objQ7;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        c7639sQ.d0(1498023886);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            c0615Fx1 = c0615Fx0;
        } else if ((i & 14) == 0) {
            c0615Fx1 = c0615Fx0;
            i3 = (c7639sQ.g(c0615Fx1) ? 4 : 2) | i;
        } else {
            c0615Fx1 = c0615Fx0;
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i3;
        if ((i7 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            c0615Fx2 = c0615Fx1;
        } else {
            C0615Fx0 c0615Fx3 = i6 != 0 ? null : c0615Fx1;
            c7639sQ.b0(254674534);
            Object objQ8 = c7639sQ.Q();
            Object obj3 = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ8 == obj3) {
                if (c0615Fx3 == null || (str5 = c0615Fx3.b) == null) {
                    str5 = "";
                }
                objQ8 = T03.h(str5, h53);
                c7639sQ.l0(objQ8);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ8;
            Object objI = AbstractC9355yo2.i(254676606, c7639sQ, false);
            if (objI == obj3) {
                if (c0615Fx3 == null || (str4 = c0615Fx3.c) == null) {
                    str4 = "openai";
                }
                objI = T03.h(str4, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(254679498, c7639sQ, false);
            if (objI2 == obj3) {
                if (c0615Fx3 == null || (str3 = c0615Fx3.d) == null) {
                    str3 = "";
                }
                objI2 = T03.h(str3, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(254681704, c7639sQ, false);
            if (objI3 == obj3) {
                if (c0615Fx3 == null || (str2 = c0615Fx3.f) == null) {
                    str2 = "";
                }
                objI3 = T03.h(str2, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(254683881, c7639sQ, false);
            if (objI4 == obj3) {
                if (c0615Fx3 == null || (str = c0615Fx3.e) == null) {
                    str = "";
                }
                objI4 = T03.h(str, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(254686201, c7639sQ, false);
            if (objI5 == obj3) {
                objI5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(254694145, c7639sQ, false);
            if (objI6 == obj3) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI6;
            c7639sQ.r(false);
            String strI = (String) interfaceC6123mk11.getValue();
            c7639sQ.b0(254696340);
            if (strI == null) {
                strI = AbstractC5952m63.i(c0615Fx3 != null ? R.string.settings_voice_images_edit_fields : R.string.settings_voice_common_pick_preset, c7639sQ);
            }
            String str6 = strI;
            Object objI7 = AbstractC9355yo2.i(254701782, c7639sQ, false);
            if (objI7 == obj3) {
                objI7 = T03.h("", h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI7;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh4 = C2527Yh1.b;
            C0615Fx0 c0615Fx4 = c0615Fx3;
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i8 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh4);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            MP mp4 = C4962iQ.f;
            Ve3.g(c7639sQ, mp4, mmA);
            MP mp5 = C4962iQ.e;
            Ve3.g(c7639sQ, mp5, ab1N2);
            MP mp6 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp4;
            } else {
                mp = mp4;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                c7639sQ.b0(780817035);
                objQ = c7639sQ.Q();
                if (objQ == obj3) {
                    objQ = new C1151Lb0(interfaceC6123mk10, 16);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                mp3 = mp;
                IH.g((InterfaceC0035Ai0) objQ, d.d(c2527Yh4, 1.0f), false, null, null, null, null, null, null, ZF2.m(1334523324, c7639sQ, new C8752wa0(str6, 3)), c7639sQ, 805306422, 508);
                boolean zBooleanValue = ((Boolean) interfaceC6123mk10.getValue()).booleanValue();
                c7639sQ.b0(780822284);
                objQ2 = c7639sQ.Q();
                if (objQ2 == obj3) {
                    interfaceC6123mk1 = interfaceC6123mk10;
                    objQ2 = new C1151Lb0(interfaceC6123mk1, 17);
                    c7639sQ.l0(objQ2);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk10;
                }
                c7639sQ.r(false);
                AbstractC0630Gb.a(zBooleanValue, (InterfaceC0035Ai0) objQ2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ZF2.m(96275603, c7639sQ, new C7530s1(interfaceC6123mk11, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk8, interfaceC6123mk12, interfaceC6123mk5, interfaceC6123mk1)), c7639sQ, 48, 48, 2044);
                c7639sQ.b0(780840371);
                if (!AbstractC8011tn2.o((String) interfaceC6123mk12.getValue())) {
                    String str7 = (String) AbstractC6494o8.i(c2527Yh4, 6, c7639sQ, interfaceC6123mk12);
                    C4506gi.a.a();
                    c2527Yh1 = c2527Yh4;
                    DA2.b(str7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
                } else {
                    c2527Yh1 = c2527Yh4;
                }
                c7639sQ.r(false);
                f = 8;
                c2527Yh2 = c2527Yh1;
                String str8 = (String) AbstractC6494o8.i(c2527Yh2, f, c7639sQ, interfaceC6123mk5);
                C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
                c7639sQ.b0(780847810);
                objQ3 = c7639sQ.Q();
                if (objQ3 == obj3) {
                    objQ3 = new C1770Ra0(interfaceC6123mk5, 12);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                IH.i(str8, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D, false, false, null, null, FO.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 12583344, 12582912, 0, 1965944);
                c7639sQ.b0(780858446);
                if (AbstractC2894ag3.b((String) interfaceC6123mk6.getValue(), "openai")) {
                    String str9 = (String) AbstractC6494o8.i(c2527Yh2, f, c7639sQ, interfaceC6123mk7);
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 1.0f);
                    c7639sQ.b0(780862406);
                    objQ7 = c7639sQ.Q();
                    if (objQ7 == obj3) {
                        objQ7 = new C1770Ra0(interfaceC6123mk7, 13);
                        c7639sQ.l0(objQ7);
                    }
                    c7639sQ.r(false);
                    obj = obj3;
                    f2 = f;
                    c2527Yh3 = c2527Yh2;
                    interfaceC6123mk2 = interfaceC6123mk7;
                    IH.i(str9, (InterfaceC0139Bi0) objQ7, interfaceC3170bi1D2, false, false, null, null, FO.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N2, c7639sQ, 12583344, 12582912, 0, 1965944);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk7;
                    obj = obj3;
                    c2527Yh3 = c2527Yh2;
                    f2 = f;
                }
                c7639sQ.r(false);
                float f3 = f2;
                C2527Yh1 c2527Yh5 = c2527Yh3;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh5, f3));
                String str10 = (String) interfaceC6123mk8.getValue();
                C1041Jz2 c1041Jz2N3 = AbstractC2904ai3.n(c7639sQ);
                InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh5, 1.0f);
                c7639sQ.b0(780872740);
                objQ4 = c7639sQ.Q();
                obj2 = obj;
                if (objQ4 == obj2) {
                    interfaceC6123mk3 = interfaceC6123mk8;
                    i4 = 14;
                    objQ4 = new C1770Ra0(interfaceC6123mk3, i4);
                    c7639sQ.l0(objQ4);
                } else {
                    interfaceC6123mk3 = interfaceC6123mk8;
                    i4 = 14;
                }
                c7639sQ.r(false);
                interfaceC6123mk4 = interfaceC6123mk3;
                IH.i(str10, (InterfaceC0139Bi0) objQ4, interfaceC3170bi1D3, false, false, null, null, ZF2.m(-2083877214, c7639sQ, new C7808t3(interfaceC6123mk6, 21)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N3, c7639sQ, 12583344, 12582912, 0, 1965944);
                String str11 = (String) AbstractC6494o8.i(c2527Yh5, f3, c7639sQ, interfaceC6123mk9);
                C0412Dy1 c0412Dy1 = new C0412Dy1();
                C1041Jz2 c1041Jz2N4 = AbstractC2904ai3.n(c7639sQ);
                InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh5, 1.0f);
                c7639sQ.b0(780895269);
                objQ5 = c7639sQ.Q();
                if (objQ5 == obj2) {
                    objQ5 = new C1770Ra0(interfaceC6123mk9, 15);
                    c7639sQ.l0(objQ5);
                }
                c7639sQ.r(false);
                IH.i(str11, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1D4, false, false, null, null, ZF2.m(-1847707391, c7639sQ, new C7808t3(interfaceC6123mk6, 20)), null, null, null, null, null, false, c0412Dy1, null, null, true, 0, 0, null, c1041Jz2N4, c7639sQ, 12583344, 12582912, 0, 1949560);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh5, 10));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f3), C8289uq0.X, c7639sQ, 6);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh5);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                Ve3.g(c7639sQ, mp5, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                c7639sQ.b0(2061336541);
                if ((i7 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                if ((i7 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zG = z | z2 | c7639sQ.g(str6);
                objQ6 = c7639sQ.Q();
                if (zG || objQ6 == obj2) {
                    objQ6 = new C3430ch(interfaceC0139Bi0, c0615Fx4, interfaceC6123mk5, str6, interfaceC6123mk6, interfaceC6123mk2, interfaceC6123mk9, interfaceC6123mk4);
                    c7639sQ.l0(objQ6);
                }
                c7639sQ.r(false);
                C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                C4506gi.a.a();
                IH.c((InterfaceC0035Ai0) objQ6, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, ZF2.m(-399867512, c7639sQ, new C3410cd(c0615Fx4, 11)), c7639sQ, 805306368, 494);
                IH.g(interfaceC0035Ai0, null, false, null, null, null, null, null, null, FO.d, c7639sQ, ((i7 >> 6) & 14) | 805306368, 510);
                c7639sQ.r(true);
                c7639sQ.r(true);
                c0615Fx2 = c0615Fx4;
            }
            AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
            mp2 = C4962iQ.d;
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
            c7639sQ.b0(780817035);
            objQ = c7639sQ.Q();
            if (objQ == obj3) {
                objQ = new C1151Lb0(interfaceC6123mk10, 16);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            mp3 = mp;
            IH.g((InterfaceC0035Ai0) objQ, d.d(c2527Yh4, 1.0f), false, null, null, null, null, null, null, ZF2.m(1334523324, c7639sQ, new C8752wa0(str6, 3)), c7639sQ, 805306422, 508);
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk10.getValue()).booleanValue();
            c7639sQ.b0(780822284);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj3) {
                interfaceC6123mk1 = interfaceC6123mk10;
                objQ2 = new C1151Lb0(interfaceC6123mk1, 17);
                c7639sQ.l0(objQ2);
            } else {
                interfaceC6123mk1 = interfaceC6123mk10;
            }
            c7639sQ.r(false);
            AbstractC0630Gb.a(zBooleanValue2, (InterfaceC0035Ai0) objQ2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ZF2.m(96275603, c7639sQ, new C7530s1(interfaceC6123mk11, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk8, interfaceC6123mk12, interfaceC6123mk5, interfaceC6123mk1)), c7639sQ, 48, 48, 2044);
            c7639sQ.b0(780840371);
            if (!AbstractC8011tn2.o((String) interfaceC6123mk12.getValue())) {
                String str12 = (String) AbstractC6494o8.i(c2527Yh4, 6, c7639sQ, interfaceC6123mk12);
                C4506gi.a.a();
                c2527Yh1 = c2527Yh4;
                DA2.b(str12, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            } else {
                c2527Yh1 = c2527Yh4;
            }
            c7639sQ.r(false);
            f = 8;
            c2527Yh2 = c2527Yh1;
            String str13 = (String) AbstractC6494o8.i(c2527Yh2, f, c7639sQ, interfaceC6123mk5);
            C1041Jz2 c1041Jz2N5 = AbstractC2904ai3.n(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D5 = d.d(c2527Yh2, 1.0f);
            c7639sQ.b0(780847810);
            objQ3 = c7639sQ.Q();
            if (objQ3 == obj3) {
                objQ3 = new C1770Ra0(interfaceC6123mk5, 12);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            IH.i(str13, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D5, false, false, null, null, FO.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N5, c7639sQ, 12583344, 12582912, 0, 1965944);
            c7639sQ.b0(780858446);
            if (AbstractC2894ag3.b((String) interfaceC6123mk6.getValue(), "openai")) {
                String str14 = (String) AbstractC6494o8.i(c2527Yh2, f, c7639sQ, interfaceC6123mk7);
                C1041Jz2 c1041Jz2N6 = AbstractC2904ai3.n(c7639sQ);
                InterfaceC3170bi1 interfaceC3170bi1D6 = d.d(c2527Yh2, 1.0f);
                c7639sQ.b0(780862406);
                objQ7 = c7639sQ.Q();
                if (objQ7 == obj3) {
                    objQ7 = new C1770Ra0(interfaceC6123mk7, 13);
                    c7639sQ.l0(objQ7);
                }
                c7639sQ.r(false);
                obj = obj3;
                f2 = f;
                c2527Yh3 = c2527Yh2;
                interfaceC6123mk2 = interfaceC6123mk7;
                IH.i(str14, (InterfaceC0139Bi0) objQ7, interfaceC3170bi1D6, false, false, null, null, FO.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N6, c7639sQ, 12583344, 12582912, 0, 1965944);
            } else {
                interfaceC6123mk2 = interfaceC6123mk7;
                obj = obj3;
                c2527Yh3 = c2527Yh2;
                f2 = f;
            }
            c7639sQ.r(false);
            float f4 = f2;
            C2527Yh1 c2527Yh6 = c2527Yh3;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh6, f4));
            String str15 = (String) interfaceC6123mk8.getValue();
            C1041Jz2 c1041Jz2N7 = AbstractC2904ai3.n(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D7 = d.d(c2527Yh6, 1.0f);
            c7639sQ.b0(780872740);
            objQ4 = c7639sQ.Q();
            obj2 = obj;
            if (objQ4 == obj2) {
                interfaceC6123mk3 = interfaceC6123mk8;
                i4 = 14;
                objQ4 = new C1770Ra0(interfaceC6123mk3, i4);
                c7639sQ.l0(objQ4);
            } else {
                interfaceC6123mk3 = interfaceC6123mk8;
                i4 = 14;
            }
            c7639sQ.r(false);
            interfaceC6123mk4 = interfaceC6123mk3;
            IH.i(str15, (InterfaceC0139Bi0) objQ4, interfaceC3170bi1D7, false, false, null, null, ZF2.m(-2083877214, c7639sQ, new C7808t3(interfaceC6123mk6, 21)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N7, c7639sQ, 12583344, 12582912, 0, 1965944);
            String str16 = (String) AbstractC6494o8.i(c2527Yh6, f4, c7639sQ, interfaceC6123mk9);
            C0412Dy1 c0412Dy2 = new C0412Dy1();
            C1041Jz2 c1041Jz2N8 = AbstractC2904ai3.n(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D8 = d.d(c2527Yh6, 1.0f);
            c7639sQ.b0(780895269);
            objQ5 = c7639sQ.Q();
            if (objQ5 == obj2) {
                objQ5 = new C1770Ra0(interfaceC6123mk9, 15);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            IH.i(str16, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1D8, false, false, null, null, ZF2.m(-1847707391, c7639sQ, new C7808t3(interfaceC6123mk6, 20)), null, null, null, null, null, false, c0412Dy2, null, null, true, 0, 0, null, c1041Jz2N8, c7639sQ, 12583344, 12582912, 0, 1949560);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh6, 10));
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f4), C8289uq0.X, c7639sQ, 6);
            i5 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh6);
            if (z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, c3118bX1B);
            Ve3.g(c7639sQ, mp5, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
            c7639sQ.b0(2061336541);
            if ((i7 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            if ((i7 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zG = z | z2 | c7639sQ.g(str6);
            objQ6 = c7639sQ.Q();
            if (zG) {
                objQ6 = new C3430ch(interfaceC0139Bi0, c0615Fx4, interfaceC6123mk5, str6, interfaceC6123mk6, interfaceC6123mk2, interfaceC6123mk9, interfaceC6123mk4);
                c7639sQ.l0(objQ6);
            } else {
                objQ6 = new C3430ch(interfaceC0139Bi0, c0615Fx4, interfaceC6123mk5, str6, interfaceC6123mk6, interfaceC6123mk2, interfaceC6123mk9, interfaceC6123mk4);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
            C4506gi.a.a();
            IH.c((InterfaceC0035Ai0) objQ6, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, ZF2.m(-399867512, c7639sQ, new C3410cd(c0615Fx4, 11)), c7639sQ, 805306368, 494);
            IH.g(interfaceC0035Ai0, null, false, null, null, null, null, null, null, FO.d, c7639sQ, ((i7 >> 6) & 14) | 805306368, 510);
            c7639sQ.r(true);
            c7639sQ.r(true);
            c0615Fx2 = c0615Fx4;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va((Object) c0615Fx2, (Object) interfaceC0139Bi0, interfaceC0035Ai0, i, i2, 4);
        }
    }

    public static final void c(C0615Fx0 c0615Fx0, boolean z, boolean z2, C0927Ix0 c0927Ix0, C1031Jx0 c1031Jx0, C1031Jx0 c1031Jx1, InterfaceC0035Ai0 interfaceC0035Ai0, G80 g80, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(983681496);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c0615Fx0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c0927Ix0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(c1031Jx0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(c1031Jx1) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= c7639sQ.i(g80) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi.a.a();
            IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(12), AbstractC6642og3.b(C8427vM.b(0.5f, C4506gi.c().h), c7639sQ), null, null, ZF2.m(56815180, c7639sQ, new C0719Gx0(z, c1031Jx0, z2, c1031Jx1, interfaceC0035Ai0, g80, c0615Fx0, c0927Ix0)), c7639sQ, 196614, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8191uU(c0615Fx0, z, z2, c0927Ix0, c1031Jx0, c1031Jx1, interfaceC0035Ai0, g80, i);
        }
    }

    public static final void d(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, ArrayList arrayList) throws JSONException {
        interfaceC6123mk1.setValue(arrayList);
        SharedPreferences.Editor editorEdit = s72.l().edit();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0615Fx0 c0615Fx0 = (C0615Fx0) it.next();
            c0615Fx0.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c0615Fx0.a);
            jSONObject.put("tag", c0615Fx0.b);
            jSONObject.put("kind", c0615Fx0.c);
            jSONObject.put("baseUrl", c0615Fx0.d);
            jSONObject.put("apiKey", c0615Fx0.e);
            jSONObject.put("model", c0615Fx0.f);
            jSONObject.put("enabled", c0615Fx0.g);
            jSONArray.put(jSONObject);
        }
        editorEdit.putString("image_providers_json", jSONArray.toString()).apply();
    }

    public static final void e(String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long jB;
        c7639sQ.d0(1724339920);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                C4506gi.a.a();
                jB = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                jB = C8427vM.b(0.3f, C4506gi.c().q);
            }
            long j = jB;
            ZA2 za2R = C6536oI.R();
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(C2527Yh1.b, 5, 0.0f, 2);
            c7639sQ.b0(-57352836);
            boolean z2 = (i3 & 896) == 256;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new K4(7, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            DA2.b(str, androidx.compose.foundation.a.e(interfaceC3170bi1O, z, null, null, (InterfaceC0035Ai0) objQ, 6), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, i3 & 14, 0, 65528);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new AR(str, z, interfaceC0035Ai0, i, 1);
        }
    }

    public static Object f(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC3484cu.a(bundle, str, G2.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (G2.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x006d A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[ORIG_RETURN, RETURN] */
    public static int g(String str) {
        String string;
        String upperCase = (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toUpperCase(Locale.ROOT);
        if (upperCase == null) {
            upperCase = "";
        }
        switch (upperCase) {
            case "QUEUED":
                return 4;
            case "CANCELLED":
                return 3;
            case "BUILDING":
            case "UPLOADING":
                return 4;
            case "ERROR":
                return 2;
            case "READY":
                return 1;
            case "CANCELED":
                return 3;
            case "INITIALIZING":
                return 4;
            default:
                return 5;
        }
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Qg3.j(cCharAt) && cCharAt != '-') {
                char upperCase = Character.toUpperCase(cCharAt);
                if (AbstractC5868ln2.K("23456789ABCDEFGHJKLMNPQRSTUVWXYZ", upperCase, 0, false, 6) < 0) {
                    return null;
                }
                sb.append(upperCase);
                if (sb.length() > 8) {
                    return null;
                }
            }
        }
        if (sb.length() != 8) {
            return null;
        }
        String string = sb.toString();
        return NK.g(string.substring(0, 4), "-", string.substring(4));
    }
}
