package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: pN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6827pN2 {
    public static final ArrayList a;
    public static final Set b;
    public static final LinkedHashSet c;
    public static final DateTimeFormatter d;
    public static final DateTimeFormatter e;
    public static final DateTimeFormatter f;

    static {
        EnumC2746a8 enumC2746a8 = EnumC2746a8.S;
        List listSingletonList = Collections.singletonList(enumC2746a8);
        EnumC2746a8[] enumC2746a8ArrValues = EnumC2746a8.values();
        ArrayList arrayList = new ArrayList();
        for (EnumC2746a8 enumC2746a9 : enumC2746a8ArrValues) {
            if (enumC2746a9 != enumC2746a8) {
                arrayList.add(enumC2746a9);
            }
        }
        a = AbstractC6552oM.c0(arrayList, listSingletonList);
        Set setI = B52.i(EnumC4878i6.U, EnumC4878i6.X, EnumC4878i6.Y, EnumC4878i6.Z, EnumC4878i6.a0, EnumC4878i6.b0);
        b = setI;
        c = B52.g(setI, B52.i(EnumC4878i6.V, EnumC4878i6.W));
        Locale locale = Locale.ENGLISH;
        d = DateTimeFormatter.ofPattern("d MMM yyyy", locale);
        e = DateTimeFormatter.ofPattern("EEE d MMM, h:mm a", locale);
        f = DateTimeFormatter.ofPattern("h:mm a", locale);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:114:0x0320  */
    /* JADX WARN: Code duplicated, block: B:116:0x0327  */
    /* JADX WARN: Code duplicated, block: B:117:0x032b  */
    /* JADX WARN: Code duplicated, block: B:120:0x033e  */
    /* JADX WARN: Code duplicated, block: B:122:0x034c  */
    /* JADX WARN: Code duplicated, block: B:126:0x035e  */
    /* JADX WARN: Code duplicated, block: B:128:0x037c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0381  */
    /* JADX WARN: Code duplicated, block: B:132:0x0390  */
    /* JADX WARN: Code duplicated, block: B:133:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:138:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:140:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:149:0x0401  */
    /* JADX WARN: Code duplicated, block: B:150:0x0405  */
    /* JADX WARN: Code duplicated, block: B:153:0x041a  */
    /* JADX WARN: Code duplicated, block: B:154:0x042a  */
    /* JADX WARN: Code duplicated, block: B:94:0x029e  */
    public static final void a(S72 s72, C5412k6 c5412k6, C1833Rq c1833Rq, C7639sQ c7639sQ, int i) {
        InterfaceC4174fU interfaceC4174fU;
        boolean z;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk1;
        CG2 cg2;
        boolean z2;
        int i2;
        int i3;
        int i4;
        float f2;
        boolean z3;
        C7639sQ c7639sQ2;
        String strA;
        String str;
        C9214yH2 c9214yH2;
        String strJ;
        AH2 ah2;
        C9214yH2 c9214yH3;
        char c2;
        C9214yH2 c9214yH4;
        int i5;
        long jC;
        String strA2;
        C3118bX1 c3118bX1B;
        int i6;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        c7639sQ.d0(-1823293096);
        C7204qm2 c7204qm2 = AndroidCompositionLocals_androidKt.b;
        Context context = (Context) c7639sQ.l(c7204qm2);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI2 = C6300nQ.a;
        if (objQ == c6536oI2) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
        c7639sQ.b0(1309627769);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI2) {
            objQ2 = T03.h(c5412k6.b, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(1309629719, c7639sQ, false);
        if (objI == c6536oI2) {
            objI = T03.h(c5412k6.c, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(1309631629, c7639sQ, false);
        if (objI2 == c6536oI2) {
            objI2 = T03.h("", h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(1309633261, c7639sQ, false);
        if (objI3 == c6536oI2) {
            objI3 = T03.h("", h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(1309634928, c7639sQ, false);
        if (objI4 == c6536oI2) {
            objI4 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(1309636656, c7639sQ, false);
        if (objI5 == c6536oI2) {
            objI5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(1309638503, c7639sQ, false);
        if (objI6 == c6536oI2) {
            objI6 = T03.h(null, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI6;
        Object objI7 = AbstractC9355yo2.i(1309640926, c7639sQ, false);
        if (objI7 == c6536oI2) {
            objI7 = T03.h(null, h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI7;
        Object objI8 = AbstractC9355yo2.i(1309643280, c7639sQ, false);
        if (objI8 == c6536oI2) {
            objI8 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI8);
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI8;
        Object objI9 = AbstractC9355yo2.i(1309651027, c7639sQ, false);
        if (objI9 == c6536oI2) {
            objI9 = AbstractC1329Mu.b(AbstractC9450z93.c(c5412k6.b) == null, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI9;
        Object objI10 = AbstractC9355yo2.i(1309659337, c7639sQ, false);
        if (objI10 == c6536oI2) {
            objI10 = T03.h(AbstractC8646w93.b(context), h53);
            c7639sQ.l0(objI10);
        }
        InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI10;
        Object objI11 = AbstractC9355yo2.i(1309661840, c7639sQ, false);
        if (objI11 == c6536oI2) {
            objI11 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI11);
        }
        InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI11;
        Object objI12 = AbstractC9355yo2.i(1309663687, c7639sQ, false);
        if (objI12 == c6536oI2) {
            objI12 = T03.h(null, h53);
            c7639sQ.l0(objI12);
        }
        InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI12;
        Object objI13 = AbstractC9355yo2.i(1309668492, c7639sQ, false);
        if (objI13 == c6536oI2) {
            objI13 = AbstractC7896tN0.f(0, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objI13;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C7833t8.c, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(C7833t8.f, c7639sQ);
        c7639sQ.b0(1309684688);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == c6536oI2) {
            objQ3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objQ3;
        WU wu2 = wu;
        Object objI14 = AbstractC9355yo2.i(1309686456, c7639sQ, false);
        if (objI14 == c6536oI2) {
            objI14 = T03.h(null, h53);
            c7639sQ.l0(objI14);
        }
        InterfaceC6123mk1 interfaceC6123mk17 = (InterfaceC6123mk1) objI14;
        Object objI15 = AbstractC9355yo2.i(1309690792, c7639sQ, false);
        if (objI15 == c6536oI2) {
            interfaceC4174fU = null;
            objI15 = T03.h(null, h53);
            c7639sQ.l0(objI15);
        } else {
            interfaceC4174fU = null;
        }
        InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) objI15;
        c7639sQ.r(false);
        A03.e(c7639sQ, new IM2(interfaceC4174fU, interfaceC6123mk5, s72, context), UG2.a);
        InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(C8933xE1.c, c7639sQ);
        List list = AbstractC2110Uh0.a;
        boolean z4 = AbstractC2110Uh0.c((String) interfaceC6123mk2.getValue()) && AbstractC8011tn2.o((String) interfaceC6123mk3.getValue());
        int iIntValue = ((Number) interfaceC6123mk15.getValue()).intValue();
        AH2 ah3 = (AH2) interfaceC6123mk1F.getValue();
        Bb3 bb3 = ((SE1) interfaceC6123mk1F3.getValue()).a;
        InterfaceC6123mk1 interfaceC6123mk19 = interfaceC6123mk5;
        c7639sQ.b0(1309864414);
        int i7 = i & 112;
        C7204qm2 c7204qm3 = c7204qm2;
        boolean zE = c7639sQ.e(iIntValue) | (((i7 ^ 48) > 32 && c7639sQ.g(c5412k6)) || (i & 48) == 32) | c7639sQ.g(ah3) | c7639sQ.g(bb3);
        Object objQ4 = c7639sQ.Q();
        if (zE || objQ4 == c6536oI2) {
            z = false;
            objQ4 = C0675Gm0.u(6, context, false);
            c7639sQ.l0(objQ4);
        } else {
            z = false;
        }
        AbstractC5144j6 abstractC5144j6 = (AbstractC5144j6) objQ4;
        c7639sQ.r(z);
        c7639sQ.b0(1309873442);
        boolean zG = c7639sQ.g(s72);
        Object objQ5 = c7639sQ.Q();
        if (zG || objQ5 == c6536oI2) {
            objQ5 = new C7555s6(s72.f, 17);
            c7639sQ.l0(objQ5);
        }
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1D = I2.d((InterfaceC9308ye0) objQ5, "hinglish", c7639sQ, 56);
        boolean z5 = abstractC5144j6 instanceof C4610h6;
        InterfaceC6123mk1 interfaceC6123mk20 = interfaceC6123mk15;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        if (z5) {
            c7639sQ.b0(1951614142);
            C4610h6 c4610h6 = (C4610h6) abstractC5144j6;
            C4084f8 c4084f8 = c4610h6.a;
            if (c4084f8.f) {
                C2221Vj c2221Vj = (C2221Vj) interfaceC6123mk12.getValue();
                if (c2221Vj != null) {
                    String str2 = c2221Vj.a;
                    strA = AbstractC8011tn2.o(str2) ? cg2H.a(new Object[0], R.string.settings_voice_auto_not_picked) : cg2H.a(new Object[]{str2}, R.string.settings_voice_auto_named);
                }
            } else {
                strA = c4084f8.a.c;
            }
            String str3 = (String) interfaceC6123mk1D.getValue();
            C4084f8 c4084f9 = c4610h6.a;
            int iG = c4084f9.a(str3).g();
            EnumC2746a8 enumC2746a8C = AbstractC9450z93.c(c4084f9.a.b);
            String str4 = enumC2746a8C != null ? enumC2746a8C.O : null;
            boolean zG2 = AbstractC6647oh3.g();
            String str5 = "Hunter TTS";
            switch (iG) {
                case 1:
                    str5 = "Gemini voice";
                    str = str5;
                    if (zG2) {
                        c7639sQ.b0(1951856996);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                        i6 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        String strI = AbstractC5952m63.i(R.string.settings_voice_ready_word, c7639sQ);
                        if (str4 != null) {
                            strA = str4;
                        }
                        ZH.f(0, c7639sQ, AbstractC1258Mc0.k(strI, " · ", strA, " · ", str), false);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        c9214yH2 = null;
                    } else {
                        c9214yH2 = null;
                        c7639sQ.b0(1309896987);
                        if (str4 != null) {
                            c7639sQ.b0(1309898178);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready_via, new Object[]{strA, str4, str}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1309901561);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready, new Object[]{strA, str}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        AbstractC2904ai3.a(strJ, null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    }
                    ah2 = (AH2) interfaceC6123mk1F.getValue();
                    if (ah2 instanceof C9214yH2) {
                        c9214yH3 = (C9214yH2) ah2;
                    } else {
                        c9214yH3 = c9214yH2;
                    }
                    if (c9214yH3 != null) {
                        c2 = 2;
                        if (c9214yH3.b == 2) {
                            c9214yH4 = c9214yH3;
                        }
                        if (c9214yH4 != null) {
                            if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                                i5 = R.string.settings_voice_agentic_grace_checking;
                            } else {
                                i5 = R.string.settings_voice_agentic_grace_waiting;
                            }
                            jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                            if (jC < 120) {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                            } else {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                            }
                            String strJ2 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.r(false);
                        context = context;
                        c2527Yh1 = c2527Yh1;
                        interfaceC6123mk1 = interfaceC6123mk9;
                        c7204qm3 = c7204qm3;
                        interfaceC6123mk20 = interfaceC6123mk20;
                        z2 = false;
                        i2 = 1;
                    } else {
                        c2 = 2;
                    }
                    c9214yH4 = c9214yH2;
                    if (c9214yH4 != null) {
                        if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                            i5 = R.string.settings_voice_agentic_grace_checking;
                        } else {
                            i5 = R.string.settings_voice_agentic_grace_waiting;
                        }
                        jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                        if (jC < 120) {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                        } else {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                        }
                        String strJ3 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    context = context;
                    c2527Yh1 = c2527Yh1;
                    interfaceC6123mk1 = interfaceC6123mk9;
                    c7204qm3 = c7204qm3;
                    interfaceC6123mk20 = interfaceC6123mk20;
                    z2 = false;
                    i2 = 1;
                    break;
                case 2:
                case 3:
                    str = str5;
                    if (zG2) {
                        c7639sQ.b0(1951856996);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                        i6 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        } else {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        String strI2 = AbstractC5952m63.i(R.string.settings_voice_ready_word, c7639sQ);
                        if (str4 != null) {
                            strA = str4;
                        }
                        ZH.f(0, c7639sQ, AbstractC1258Mc0.k(strI2, " · ", strA, " · ", str), false);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        c9214yH2 = null;
                    } else {
                        c9214yH2 = null;
                        c7639sQ.b0(1309896987);
                        if (str4 != null) {
                            c7639sQ.b0(1309898178);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready_via, new Object[]{strA, str4, str}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1309901561);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready, new Object[]{strA, str}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        AbstractC2904ai3.a(strJ, null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    }
                    ah2 = (AH2) interfaceC6123mk1F.getValue();
                    if (ah2 instanceof C9214yH2) {
                        c9214yH3 = (C9214yH2) ah2;
                    } else {
                        c9214yH3 = c9214yH2;
                    }
                    if (c9214yH3 != null) {
                        c2 = 2;
                        if (c9214yH3.b == 2) {
                            c9214yH4 = c9214yH3;
                        }
                        if (c9214yH4 != null) {
                            if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                                i5 = R.string.settings_voice_agentic_grace_checking;
                            } else {
                                i5 = R.string.settings_voice_agentic_grace_waiting;
                            }
                            jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                            if (jC < 120) {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                            } else {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                            }
                            String strJ4 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                            ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strJ4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.r(false);
                        context = context;
                        c2527Yh1 = c2527Yh1;
                        interfaceC6123mk1 = interfaceC6123mk9;
                        c7204qm3 = c7204qm3;
                        interfaceC6123mk20 = interfaceC6123mk20;
                        z2 = false;
                        i2 = 1;
                    } else {
                        c2 = 2;
                    }
                    c9214yH4 = c9214yH2;
                    if (c9214yH4 != null) {
                        if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                            i5 = R.string.settings_voice_agentic_grace_checking;
                        } else {
                            i5 = R.string.settings_voice_agentic_grace_waiting;
                        }
                        jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                        if (jC < 120) {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                        } else {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                        }
                        String strJ5 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                        ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strJ5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    context = context;
                    c2527Yh1 = c2527Yh1;
                    interfaceC6123mk1 = interfaceC6123mk9;
                    c7204qm3 = c7204qm3;
                    interfaceC6123mk20 = interfaceC6123mk20;
                    z2 = false;
                    i2 = 1;
                    break;
                case 4:
                    str5 = "Gemini TTS";
                    str = str5;
                    if (zG2) {
                        c7639sQ.b0(1951856996);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                        i6 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        } else {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        String strI3 = AbstractC5952m63.i(R.string.settings_voice_ready_word, c7639sQ);
                        if (str4 != null) {
                            strA = str4;
                        }
                        ZH.f(0, c7639sQ, AbstractC1258Mc0.k(strI3, " · ", strA, " · ", str), false);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        c9214yH2 = null;
                    } else {
                        c9214yH2 = null;
                        c7639sQ.b0(1309896987);
                        if (str4 != null) {
                            c7639sQ.b0(1309898178);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready_via, new Object[]{strA, str4, str}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1309901561);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready, new Object[]{strA, str}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        AbstractC2904ai3.a(strJ, null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    }
                    ah2 = (AH2) interfaceC6123mk1F.getValue();
                    if (ah2 instanceof C9214yH2) {
                        c9214yH3 = (C9214yH2) ah2;
                    } else {
                        c9214yH3 = c9214yH2;
                    }
                    if (c9214yH3 != null) {
                        c2 = 2;
                        if (c9214yH3.b == 2) {
                            c9214yH4 = c9214yH3;
                        }
                        if (c9214yH4 != null) {
                            if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                                i5 = R.string.settings_voice_agentic_grace_checking;
                            } else {
                                i5 = R.string.settings_voice_agentic_grace_waiting;
                            }
                            jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                            if (jC < 120) {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                            } else {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                            }
                            String strJ6 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                            ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strJ6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.r(false);
                        context = context;
                        c2527Yh1 = c2527Yh1;
                        interfaceC6123mk1 = interfaceC6123mk9;
                        c7204qm3 = c7204qm3;
                        interfaceC6123mk20 = interfaceC6123mk20;
                        z2 = false;
                        i2 = 1;
                    } else {
                        c2 = 2;
                    }
                    c9214yH4 = c9214yH2;
                    if (c9214yH4 != null) {
                        if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                            i5 = R.string.settings_voice_agentic_grace_checking;
                        } else {
                            i5 = R.string.settings_voice_agentic_grace_waiting;
                        }
                        jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                        if (jC < 120) {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                        } else {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                        }
                        String strJ7 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                        ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strJ7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    context = context;
                    c2527Yh1 = c2527Yh1;
                    interfaceC6123mk1 = interfaceC6123mk9;
                    c7204qm3 = c7204qm3;
                    interfaceC6123mk20 = interfaceC6123mk20;
                    z2 = false;
                    i2 = 1;
                    break;
                case 5:
                    str5 = "OpenRouter TTS";
                    str = str5;
                    if (zG2) {
                        c7639sQ.b0(1951856996);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                        i6 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        } else {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        String strI4 = AbstractC5952m63.i(R.string.settings_voice_ready_word, c7639sQ);
                        if (str4 != null) {
                            strA = str4;
                        }
                        ZH.f(0, c7639sQ, AbstractC1258Mc0.k(strI4, " · ", strA, " · ", str), false);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        c9214yH2 = null;
                    } else {
                        c9214yH2 = null;
                        c7639sQ.b0(1309896987);
                        if (str4 != null) {
                            c7639sQ.b0(1309898178);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready_via, new Object[]{strA, str4, str}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1309901561);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready, new Object[]{strA, str}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        AbstractC2904ai3.a(strJ, null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    }
                    ah2 = (AH2) interfaceC6123mk1F.getValue();
                    if (ah2 instanceof C9214yH2) {
                        c9214yH3 = (C9214yH2) ah2;
                    } else {
                        c9214yH3 = c9214yH2;
                    }
                    if (c9214yH3 != null) {
                        c2 = 2;
                        if (c9214yH3.b == 2) {
                            c9214yH4 = c9214yH3;
                        }
                        if (c9214yH4 != null) {
                            if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                                i5 = R.string.settings_voice_agentic_grace_checking;
                            } else {
                                i5 = R.string.settings_voice_agentic_grace_waiting;
                            }
                            jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                            if (jC < 120) {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                            } else {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                            }
                            String strJ8 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                            ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strJ8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B6, c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.r(false);
                        context = context;
                        c2527Yh1 = c2527Yh1;
                        interfaceC6123mk1 = interfaceC6123mk9;
                        c7204qm3 = c7204qm3;
                        interfaceC6123mk20 = interfaceC6123mk20;
                        z2 = false;
                        i2 = 1;
                    } else {
                        c2 = 2;
                    }
                    c9214yH4 = c9214yH2;
                    if (c9214yH4 != null) {
                        if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                            i5 = R.string.settings_voice_agentic_grace_checking;
                        } else {
                            i5 = R.string.settings_voice_agentic_grace_waiting;
                        }
                        jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                        if (jC < 120) {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                        } else {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                        }
                        String strJ9 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                        ZA2 za2B7 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strJ9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B7, c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    context = context;
                    c2527Yh1 = c2527Yh1;
                    interfaceC6123mk1 = interfaceC6123mk9;
                    c7204qm3 = c7204qm3;
                    interfaceC6123mk20 = interfaceC6123mk20;
                    z2 = false;
                    i2 = 1;
                    break;
                case 6:
                    str5 = "Hunter TTS Ultra Premium";
                    str = str5;
                    if (zG2) {
                        c7639sQ.b0(1951856996);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                        i6 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        } else {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        String strI5 = AbstractC5952m63.i(R.string.settings_voice_ready_word, c7639sQ);
                        if (str4 != null) {
                            strA = str4;
                        }
                        ZH.f(0, c7639sQ, AbstractC1258Mc0.k(strI5, " · ", strA, " · ", str), false);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        c9214yH2 = null;
                    } else {
                        c9214yH2 = null;
                        c7639sQ.b0(1309896987);
                        if (str4 != null) {
                            c7639sQ.b0(1309898178);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready_via, new Object[]{strA, str4, str}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1309901561);
                            strJ = AbstractC5952m63.j(R.string.settings_voice_agentic_ready, new Object[]{strA, str}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        cg2 = cg2H;
                        c6536oI = c6536oI2;
                        AbstractC2904ai3.a(strJ, null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    }
                    ah2 = (AH2) interfaceC6123mk1F.getValue();
                    if (ah2 instanceof C9214yH2) {
                        c9214yH3 = (C9214yH2) ah2;
                    } else {
                        c9214yH3 = c9214yH2;
                    }
                    if (c9214yH3 != null) {
                        c2 = 2;
                        if (c9214yH3.b == 2) {
                            c9214yH4 = c9214yH3;
                        }
                        if (c9214yH4 != null) {
                            if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                                i5 = R.string.settings_voice_agentic_grace_checking;
                            } else {
                                i5 = R.string.settings_voice_agentic_grace_waiting;
                            }
                            jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                            if (jC < 120) {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                            } else {
                                strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                            }
                            String strJ10 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                            ZA2 za2B8 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strJ10, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B8, c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.r(false);
                        context = context;
                        c2527Yh1 = c2527Yh1;
                        interfaceC6123mk1 = interfaceC6123mk9;
                        c7204qm3 = c7204qm3;
                        interfaceC6123mk20 = interfaceC6123mk20;
                        z2 = false;
                        i2 = 1;
                    } else {
                        c2 = 2;
                    }
                    c9214yH4 = c9214yH2;
                    if (c9214yH4 != null) {
                        if (((Boolean) AbstractC6494o8.i(c2527Yh1, 6, c7639sQ, interfaceC6123mk1F2)).booleanValue()) {
                            i5 = R.string.settings_voice_agentic_grace_checking;
                        } else {
                            i5 = R.string.settings_voice_agentic_grace_waiting;
                        }
                        jC = AbstractC9316yf3.c(c9214yH4.c / 60000, 0L);
                        if (jC < 120) {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC)}, R.string.settings_voice_common_minutes);
                        } else {
                            strA2 = cg2.a(new Object[]{String.valueOf(jC / ((long) 60))}, R.string.settings_voice_common_hours);
                        }
                        String strJ11 = AbstractC5952m63.j(i5, new Object[]{strA2}, c7639sQ);
                        ZA2 za2B9 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strJ11, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B9, c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    context = context;
                    c2527Yh1 = c2527Yh1;
                    interfaceC6123mk1 = interfaceC6123mk9;
                    c7204qm3 = c7204qm3;
                    interfaceC6123mk20 = interfaceC6123mk20;
                    z2 = false;
                    i2 = 1;
                    break;
                default:
                    throw null;
            }
        } else {
            c6536oI = c6536oI2;
            interfaceC6123mk11 = interfaceC6123mk11;
            interfaceC6123mk1 = interfaceC6123mk9;
            wu2 = wu2;
            interfaceC6123mk19 = interfaceC6123mk19;
            cg2 = cg2H;
            if (abstractC5144j6 instanceof C4074f6) {
                c7639sQ.b0(1953244308);
                EnumC4878i6 enumC4878i6 = ((C4074f6) abstractC5144j6).a;
                if (((Boolean) interfaceC6123mk1F2.getValue()).booleanValue() && b.contains(enumC4878i6)) {
                    c7639sQ.b0(1953470577);
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_voice_agentic_connecting, c7639sQ), null, null, c7639sQ, 0, 6);
                    c7639sQ.r(false);
                    context = context;
                    c2527Yh1 = c2527Yh1;
                    interfaceC6123mk1 = interfaceC6123mk1;
                    c7204qm3 = c7204qm3;
                    interfaceC6123mk20 = interfaceC6123mk20;
                    z2 = false;
                    i2 = 1;
                } else {
                    c7639sQ.b0(1953593802);
                    AbstractC2904ai3.a(p(cg2, enumC4878i6, (AH2) interfaceC6123mk1F.getValue(), AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(c5412k6.b).toString(), '/'), "maya-plan://agentic") ? ((SE1) interfaceC6123mk1F3.getValue()).a : null), null, enumC4878i6 == EnumC4878i6.U ? EnumC4567gx.O : EnumC4567gx.P, c7639sQ, 0, 2);
                    if (c.contains(enumC4878i6)) {
                        i2 = 1;
                        AbstractC3248c11.c(PU1.d(c2527Yh1, 6, c7639sQ, R.string.settings_voice_common_try_again, c7639sQ), new C0761Hh2((C3639dU) wu2, c5412k6, context, 14), null, null, !((Boolean) interfaceC6123mk1F2.getValue()).booleanValue(), 0L, c7639sQ, 0, 44);
                    } else {
                        i2 = 1;
                    }
                    z2 = false;
                    c7639sQ.r(false);
                }
                c7639sQ.r(z2);
            } else {
                context = context;
                c2527Yh1 = c2527Yh1;
                interfaceC6123mk1 = interfaceC6123mk1;
                c7204qm3 = c7204qm3;
                interfaceC6123mk20 = interfaceC6123mk20;
                z2 = false;
                i2 = 1;
                if (AbstractC2894ag3.b(abstractC5144j6, C4342g6.a)) {
                    c7639sQ.b0(1309968562);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1954329556);
                    c7639sQ.r(false);
                }
            }
        }
        Context context2 = context;
        int i8 = i7 | 8;
        Y83.a(s72, c5412k6, ((Number) AbstractC6494o8.i(c2527Yh1, AbstractC6647oh3.g() ? 22 : 12, c7639sQ, interfaceC6123mk20)).intValue(), new KF0(c1833Rq, context2, interfaceC6123mk20, i2), c7639sQ, i8);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC6647oh3.g() ? 22 : 12));
        InterfaceC6123mk1 interfaceC6123mk21 = interfaceC6123mk20;
        C2527Yh1 c2527Yh2 = c2527Yh1;
        InterfaceC6123mk1 interfaceC6123mk22 = interfaceC6123mk1;
        AbstractC2904ai3.j(AbstractC6647oh3.g() ? AbstractC5030if3.e() : AbstractC6726p03.u0(), AbstractC5952m63.i(R.string.settings_voice_brain_title, c7639sQ), null, null, 0L, null, false, "voice_engine.brain", ZF2.m(1827226425, c7639sQ, new TM2(z4, cg2, c5412k6, interfaceC6123mk11, interfaceC6123mk2, context2, (C3639dU) wu2, interfaceC6123mk3, interfaceC6123mk6, interfaceC6123mk8, interfaceC6123mk1, c1833Rq, interfaceC6123mk21, interfaceC6123mk1F3, interfaceC6123mk14, interfaceC6123mk12, interfaceC6123mk10, interfaceC6123mk4, interfaceC6123mk19, interfaceC6123mk16, interfaceC6123mk17, interfaceC6123mk13, s72, interfaceC6123mk18, interfaceC6123mk7)), c7639sQ, 113246208, 124);
        if (AbstractC6647oh3.g()) {
            i3 = 22;
            f2 = 22;
            i4 = 12;
        } else {
            i3 = 22;
            i4 = 12;
            f2 = 12;
        }
        G93.a(s72, c5412k6, ((Number) AbstractC6494o8.i(c2527Yh2, f2, c7639sQ, interfaceC6123mk21)).intValue(), new KF0(c1833Rq, context2, interfaceC6123mk21, 2), c7639sQ, i8);
        c7639sQ.b0(1310599246);
        if (G93.c((Context) c7639sQ.l(c7204qm3), c5412k6) == 1) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC6647oh3.g() ? i3 : i4));
            z3 = false;
            Ff3.a(s72, true, c7639sQ, 56, 0);
        } else {
            z3 = false;
        }
        c7639sQ.r(z3);
        List list2 = (List) interfaceC6123mk22.getValue();
        if (list2 != null) {
            c7639sQ.b0(563489999);
            Object objQ6 = c7639sQ.Q();
            C6536oI c6536oI3 = c6536oI;
            if (objQ6 == c6536oI3) {
                c7639sQ2 = c7639sQ;
                objQ6 = new HD1(interfaceC6123mk3, interfaceC6123mk6, interfaceC6123mk8, interfaceC6123mk22, 1);
                c7639sQ2.l0(objQ6);
            } else {
                c7639sQ2 = c7639sQ;
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ6;
            Object objI16 = AbstractC9355yo2.i(563492894, c7639sQ2, z3);
            if (objI16 == c6536oI3) {
                objI16 = new C5372jx2(interfaceC6123mk22, 5);
                c7639sQ2.l0(objI16);
            }
            c7639sQ2.r(z3);
            c(list2, interfaceC0139Bi0, (InterfaceC0035Ai0) objI16, c7639sQ2, 440);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(s72, c5412k6, c1833Rq, i, 28);
        }
    }

    public static final void b(String str, double d2, C7639sQ c7639sQ, int i) {
        int i2;
        double d3;
        int i3;
        c7639sQ.d0(1635936812);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            Object objI = c7639sQ.I();
            if ((objI instanceof Double) && d2 == ((Number) objI).doubleValue()) {
                i3 = 16;
            } else {
                c7639sQ.m0(Double.valueOf(d2));
                i3 = 32;
            }
            i2 |= i3;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            d3 = d2;
        } else {
            C7184qi c7184qiG = AbstractC8255ui.g(8);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ, 6);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(c2527Yh1, 1.0f), 2, 0.0f, 2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            ZA2 za2G = C8289uq0.G(14.0f, C1794Rg0.W, 0.0f);
            long jD = AbstractC8407vH.d();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), jD, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ, i2 & 14, 0, 65528);
            DA2.b(String.format("%.0f%%", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)), null, d2 >= 100.0d ? AbstractC8407vH.b() : AbstractC8407vH.a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(14.0f, C1794Rg0.W, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            d3 = d2;
            ZH.g((float) (d3 / 100.0d), null, c7639sQ, 0, 2);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3079bN2(str, d3, i);
        }
    }

    public static final void c(List list, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(2042987541);
        c7639sQ.b0(-833422435);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (objQ == obj) {
            objQ = T03.h("", H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        Object obj2 = (String) interfaceC6123mk1.getValue();
        c7639sQ.b0(-833420792);
        boolean zG = c7639sQ.g(obj2) | c7639sQ.g(list);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == obj) {
            if (AbstractC8011tn2.o((String) interfaceC6123mk1.getValue())) {
                objQ2 = list;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (AbstractC5868ln2.x((String) obj3, AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString(), true)) {
                        arrayList.add(obj3);
                    }
                }
                objQ2 = arrayList;
            }
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        Q93.a(interfaceC0035Ai0, NP.b, null, ZF2.m(164145675, c7639sQ, new C5933m3(25, interfaceC0035Ai0)), null, NP.d, ZF2.m(-480341784, c7639sQ, new Z6(list, interfaceC6123mk1, (List) objQ2, interfaceC0139Bi0, 18)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 6) & 14) | 1772592, 0, 16276);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(list, interfaceC0139Bi0, interfaceC0035Ai0, i, 29);
        }
    }

    public static final void d(String str, double d2, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        long j2;
        int i3;
        c7639sQ.d0(-1621795858);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            Object objI = c7639sQ.I();
            if ((objI instanceof Double) && d2 == ((Number) objI).doubleValue()) {
                i3 = 16;
            } else {
                c7639sQ.m0(Double.valueOf(d2));
                i3 = 32;
            }
            i2 |= i3;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = d2 >= 100.0d;
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().m;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().k;
            }
            long j3 = j;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j4 = C4506gi.c().p;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            int i5 = i2;
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i2 & 14, 0, 65528);
            String strJ = AbstractC5952m63.j(R.string.settings_voice_plan_used, new Object[]{String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1))}, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            if (z) {
                c4506gi.a();
                j2 = C4506gi.c().m;
            } else {
                c4506gi.a();
                j2 = C4506gi.c().q;
            }
            DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
            c7639sQ.b0(-1618072483);
            boolean z2 = (i5 & 112) == 32;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C3346cN2(d2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC3341cM1.b((InterfaceC0035Ai0) objQ, d.f(d.d(c2527Yh1, 1.0f), 6), j3, C8427vM.b(0.2f, j3), 0, 0.0f, null, c7639sQ, 48, 112);
            if (str2.length() > 0) {
                ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(str2, a.q(c2527Yh1, 0.0f, 2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, ((i5 >> 6) & 14) | 48, 0, 65528);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3614dN2(str, d2, str2, i);
        }
    }

    public static final void e(String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1132848355);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            JN jnM = ZF2.m(-216970412, c7639sQ, new C2237Vn(str, 28));
            float f2 = AbstractC8231ud0.a;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long jB = C8427vM.b(0.18f, C4506gi.c().k);
            c4506gi.a();
            long j = C4506gi.c().p;
            c4506gi.a();
            int i4 = i3 >> 3;
            IH.d(z, interfaceC0035Ai0, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, C4506gi.c().q, jB, j, c7639sQ, 3453), null, null, null, c7639sQ, (i4 & 14) | 384 | (i4 & 112), 0, 3832);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new AR(str, z, interfaceC0035Ai0, i, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0173  */
    /* JADX WARN: Code duplicated, block: B:42:0x019f  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:55:0x021d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0265  */
    /* JADX WARN: Code duplicated, block: B:59:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:65:0x02da  */
    /* JADX WARN: Code duplicated, block: B:67:0x02df  */
    /* JADX WARN: Code duplicated, block: B:70:0x032c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0330  */
    /* JADX WARN: Code duplicated, block: B:74:0x033d  */
    /* JADX WARN: Code duplicated, block: B:75:0x035d  */
    /* JADX WARN: Code duplicated, block: B:78:0x037f  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void f(S72 s72, C7639sQ c7639sQ, int i) {
        EnumC3872eL1 enumC3872eL1;
        MP mp;
        float f2;
        C2527Yh1 c2527Yh1;
        boolean z;
        float f3;
        S72 s73;
        BO1 bo1V;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        String strI;
        C6986pz0 c6986pz0B;
        boolean z2;
        String strI2;
        C6986pz0 c6986pz0C;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-1240268792);
        Context context = (Context) c7639sQ2.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ2.b0(170046176);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(AbstractC8646w93.c(context), h53);
            c7639sQ2.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ2.r(false);
        EnumC3872eL1 enumC3872eL2 = EnumC3872eL1.R;
        boolean zC = AbstractC5813lb3.c(enumC3872eL2, c7639sQ2);
        c7639sQ2.b0(170050281);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ2.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ2;
        c7639sQ2.r(false);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(MayaForegroundService.F7, c7639sQ2);
        boolean z3 = ((C5412k6) interfaceC6123mk1.getValue()).a && zC;
        c7639sQ2.b0(170071129);
        if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            String strI3 = AbstractC5952m63.i(R.string.settings_voice_engine_agentic_title, c7639sQ2);
            GB2 gb2C = CC2.c(enumC3872eL2);
            GB2 gb2G = AbstractC5813lb3.g(c7639sQ);
            c7639sQ2.b0(170078553);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C5372jx2(interfaceC6123mk2, 10);
                c7639sQ2.l0(objQ3);
            }
            c7639sQ2.r(false);
            Ye3.b(strI3, gb2C, gb2G, (InterfaceC0035Ai0) objQ3, c7639sQ, 3072);
        }
        c7639sQ2.r(false);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        FillElement fillElement = d.c;
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        C8427vM c8427vM = new C8427vM(C4506gi.c().f);
        c4506gi.a();
        InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(Dg3.h(androidx.compose.foundation.a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6)), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
        float f4 = 16;
        InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1D, AbstractC6647oh3.g() ? 20 : 18, f4);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
        int i3 = c7639sQ2.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z4 = c7639sQ2.a instanceof InterfaceC5041ii;
        if (!z4) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ2.O) {
            c7639sQ2.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp2 = C4962iQ.f;
        Ve3.g(c7639sQ2, mp2, mmA);
        MP mp3 = C4962iQ.e;
        Ve3.g(c7639sQ2, mp3, ab1N2);
        MP mp4 = C4962iQ.g;
        if (!c7639sQ2.O) {
            enumC3872eL1 = enumC3872eL2;
            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            }
            mp = C4962iQ.d;
            Ve3.g(c7639sQ2, mp, interfaceC3170bi1C2);
            if (AbstractC6647oh3.g()) {
                c7639sQ2.b0(-1540977370);
                InterfaceC3170bi1 interfaceC3170bi1J = Th3.j(d.d(c2527Yh2, 1.0f), "voice_engine.mode", c7639sQ2);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f4), C8289uq0.X, c7639sQ2, 6);
                i2 = c7639sQ2.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1J);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, mp2, c3118bX1B);
                Ve3.g(c7639sQ2, mp3, ab1N);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ2, i2, mp4);
                }
                Ve3.g(c7639sQ2, mp, interfaceC3170bi1C);
                strI = AbstractC5952m63.i(R.string.settings_voice_engine_normal, c7639sQ2);
                c6986pz0B = N73.b();
                z3 = z3;
                z2 = !z3;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                f2 = f4;
                ZH.b(0, c7639sQ, new C5487kN2(z3, context, interfaceC6123mk1, 0), c6986pz0B, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strI, z2);
                strI2 = AbstractC5952m63.i(R.string.settings_voice_engine_agentic, c7639sQ2);
                c6986pz0C = AbstractC3409cc3.c();
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                ZH.b(0, c7639sQ, new C5755lN2(zC, z3, interfaceC6123mk2, context, interfaceC6123mk1, 0), c6986pz0C, Th3.j(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), "voice_engine.agentic", c7639sQ2), strI2, z3);
                c7639sQ2.r(true);
                AbstractC5813lb3.a(enumC3872eL1, AbstractC5952m63.i(R.string.settings_voice_engine_agentic_title, c7639sQ2), null, c7639sQ2, 6);
                if (((Boolean) interfaceC6123mk1F.getValue()).booleanValue()) {
                    String strD = PU1.d(c2527Yh2, 6, c7639sQ2, R.string.settings_voice_common_switching, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                } else {
                    c2527Yh1 = c2527Yh2;
                }
                c7639sQ2 = c7639sQ;
                z = false;
                c7639sQ2.r(false);
            } else {
                f2 = f4;
                c2527Yh1 = c2527Yh2;
                interfaceC6123mk1 = interfaceC6123mk1;
                context = context;
                z = false;
                c7639sQ2.b0(-603863305);
                AbstractC2904ai3.j(Hf3.a(), AbstractC5952m63.i(R.string.settings_voice_engine_title, c7639sQ2), null, null, 0L, null, false, "voice_engine.mode", ZF2.m(1867622945, c7639sQ2, new C6023mN2(z3, context, interfaceC6123mk1, zC, interfaceC6123mk2, interfaceC6123mk1F)), c7639sQ, 113246208, 124);
                c7639sQ2.r(false);
            }
            if (AbstractC6647oh3.g()) {
                f3 = 22;
            } else {
                f3 = f2;
            }
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f3));
            if (z3) {
                c7639sQ2.b0(-1538496099);
                s73 = s72;
                a(s73, (C5412k6) interfaceC6123mk1.getValue(), new C1833Rq(21, interfaceC6123mk1, context), c7639sQ2, 8);
                c7639sQ2.r(z);
            } else {
                s73 = s72;
                c7639sQ2.b0(-1538366643);
                AbstractC8368v73.b(s73, c7639sQ2, 8);
                c7639sQ2.r(z);
            }
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 24));
            c7639sQ2.r(true);
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3796e4(s73, i, 13);
            }
        }
        enumC3872eL1 = enumC3872eL2;
        AbstractC6494o8.n(i3, c7639sQ2, i3, mp4);
        mp = C4962iQ.d;
        Ve3.g(c7639sQ2, mp, interfaceC3170bi1C2);
        if (AbstractC6647oh3.g()) {
            c7639sQ2.b0(-1540977370);
            InterfaceC3170bi1 interfaceC3170bi1J2 = Th3.j(d.d(c2527Yh2, 1.0f), "voice_engine.mode", c7639sQ2);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f4), C8289uq0.X, c7639sQ2, 6);
            i2 = c7639sQ2.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1J2);
            if (z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, mp2, c3118bX1B);
            Ve3.g(c7639sQ2, mp3, ab1N);
            if (c7639sQ2.O) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp4);
            } else {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp4);
            }
            Ve3.g(c7639sQ2, mp, interfaceC3170bi1C);
            strI = AbstractC5952m63.i(R.string.settings_voice_engine_normal, c7639sQ2);
            c6986pz0B = N73.b();
            z3 = z3;
            z2 = !z3;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            f2 = f4;
            ZH.b(0, c7639sQ, new C5487kN2(z3, context, interfaceC6123mk1, 0), c6986pz0B, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strI, z2);
            strI2 = AbstractC5952m63.i(R.string.settings_voice_engine_agentic, c7639sQ2);
            c6986pz0C = AbstractC3409cc3.c();
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            ZH.b(0, c7639sQ, new C5755lN2(zC, z3, interfaceC6123mk2, context, interfaceC6123mk1, 0), c6986pz0C, Th3.j(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), "voice_engine.agentic", c7639sQ2), strI2, z3);
            c7639sQ2.r(true);
            AbstractC5813lb3.a(enumC3872eL1, AbstractC5952m63.i(R.string.settings_voice_engine_agentic_title, c7639sQ2), null, c7639sQ2, 6);
            if (((Boolean) interfaceC6123mk1F.getValue()).booleanValue()) {
                String strD2 = PU1.d(c2527Yh2, 6, c7639sQ2, R.string.settings_voice_common_switching, c7639sQ2);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                c2527Yh1 = c2527Yh2;
                DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            } else {
                c2527Yh1 = c2527Yh2;
            }
            c7639sQ2 = c7639sQ;
            z = false;
            c7639sQ2.r(false);
        } else {
            f2 = f4;
            c2527Yh1 = c2527Yh2;
            interfaceC6123mk1 = interfaceC6123mk1;
            context = context;
            z = false;
            c7639sQ2.b0(-603863305);
            AbstractC2904ai3.j(Hf3.a(), AbstractC5952m63.i(R.string.settings_voice_engine_title, c7639sQ2), null, null, 0L, null, false, "voice_engine.mode", ZF2.m(1867622945, c7639sQ2, new C6023mN2(z3, context, interfaceC6123mk1, zC, interfaceC6123mk2, interfaceC6123mk1F)), c7639sQ, 113246208, 124);
            c7639sQ2.r(false);
        }
        if (AbstractC6647oh3.g()) {
            f3 = 22;
        } else {
            f3 = f2;
        }
        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f3));
        if (z3) {
            c7639sQ2.b0(-1538496099);
            s73 = s72;
            a(s73, (C5412k6) interfaceC6123mk1.getValue(), new C1833Rq(21, interfaceC6123mk1, context), c7639sQ2, 8);
            c7639sQ2.r(z);
        } else {
            s73 = s72;
            c7639sQ2.b0(-1538366643);
            AbstractC8368v73.b(s73, c7639sQ2, 8);
            c7639sQ2.r(z);
        }
        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 24));
        c7639sQ2.r(true);
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s73, i, 13);
        }
    }

    public static final void g(InterfaceC0035Ai0 interfaceC0035Ai0, Context context, InterfaceC6123mk1 interfaceC6123mk1) {
        interfaceC6123mk1.setValue(Integer.valueOf(((Number) interfaceC6123mk1.getValue()).intValue() + 1));
        interfaceC0035Ai0.a();
        GD0 gd0 = MayaForegroundService.T5;
        GD0.e(context);
    }

    public static final void h(boolean z, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C5412k6 c5412k6, Context context, InterfaceC6123mk1 interfaceC6123mk3, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk4, String str) {
        if (AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString(), '/'), "maya-plan://agentic") || z || AbstractC8011tn2.o((String) interfaceC6123mk2.getValue()) || AbstractC8011tn2.o((String) interfaceC6123mk1.getValue())) {
            return;
        }
        AbstractC5030if3.f(c3639dU, null, 0, new XM2(str, AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString(), c5412k6, context, interfaceC6123mk3, (String) interfaceC6123mk1.getValue(), c1833Rq, interfaceC6123mk4, null), 3);
    }

    public static final void i(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, CG2 cg2, S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, boolean z) {
        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            return;
        }
        interfaceC6123mk1.setValue(Boolean.TRUE);
        interfaceC6123mk2.setValue(null);
        AbstractC5030if3.f(c3639dU, null, 0, new ZM2(cg2, s72, context, interfaceC6123mk3, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, z, interfaceC6123mk5, interfaceC6123mk6, null), 3);
    }

    public static final Object j(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        String string = AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString();
        if (string.length() == 0) {
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5885ls(context, 3, null), interfaceC4174fU);
            if (objH == XU.O) {
                return objH;
            }
            string = (String) objH;
        }
        return string;
    }

    public static final void k(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final boolean l(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0107  */
    /* JADX WARN: Code duplicated, block: B:38:0x016a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0195  */
    /* JADX WARN: Code duplicated, block: B:45:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x020a  */
    /* JADX WARN: Code duplicated, block: B:59:0x021b  */
    /* JADX WARN: Code duplicated, block: B:60:0x021e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0231  */
    /* JADX WARN: Code duplicated, block: B:70:0x027a  */
    /* JADX WARN: Code duplicated, block: B:75:0x028c  */
    /* JADX WARN: Code duplicated, block: B:78:0x040c  */
    /* JADX WARN: Code duplicated, block: B:81:0x043f  */
    /* JADX WARN: Code duplicated, block: B:82:0x044a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0454  */
    /* JADX WARN: Code duplicated, block: B:86:0x045e  */
    public static final void m(SE1 se1, C7639sQ c7639sQ, int i) {
        int i2;
        EnumC4567gx enumC4567gx;
        boolean z;
        long j;
        String strJ;
        OE1 oe1;
        boolean z2;
        int i3;
        MP mp;
        MP mp2;
        MP mp3;
        OE1 oe2;
        int i4;
        C3118bX1 c3118bX1B;
        int i5;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        int i6;
        String strI;
        C6986pz0 c6986pz0I0;
        C3639dU c3639dU;
        Bb3 bb3;
        String strI2;
        C6986pz0 c6986pz0B;
        C6986pz0 c6986pz0;
        BO1 bo1V;
        c7639sQ.d0(-1227858020);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(se1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = 1;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
            A03.e(c7639sQ, new C3881eN2(context, null), UG2.a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            c7639sQ.b0(1360808387);
            boolean zG = AbstractC6647oh3.g();
            C1309Mp c1309Mp = C8289uq0.X;
            AE1 ae1 = AE1.c;
            AE1 ae2 = AE1.e;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
            if (zG) {
                InterfaceC3170bi1 interfaceC3170bi1M = a.m(AbstractC6647oh3.f(d.d(c2527Yh1, 1.0f), KH.T, 24), 16);
                MM mmA = KM.a(AbstractC8255ui.g(14), C8289uq0.a0, c7639sQ, 6);
                int i7 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                boolean z3 = interfaceC5041ii instanceof InterfaceC5041ii;
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                MP mp4 = C4962iQ.f;
                Ve3.g(c7639sQ, mp4, mmA);
                MP mp5 = C4962iQ.e;
                Ve3.g(c7639sQ, mp5, ab1N2);
                MP mp6 = C4962iQ.g;
                if (!c7639sQ.O) {
                    mp = mp4;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    }
                    mp2 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                    c7639sQ.b0(-1847076005);
                    if (AbstractC2894ag3.b(se1.a, ae1)) {
                        mp3 = mp5;
                    } else {
                        mp3 = mp5;
                        DA2.b(r(cg2H, se1, jCurrentTimeMillis, zoneIdSystemDefault), a.o(c2527Yh1, 2, 0.0f, 2), AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(14.0f, C1794Rg0.W, 0.0f), c7639sQ, 48, 0, 65528);
                    }
                    c7639sQ.r(false);
                    oe2 = se1.b;
                    i4 = 1;
                    AbstractC6394nl0.a(oe2, true, c7639sQ, 48);
                    c7639sQ.b0(-1847063644);
                    if (oe2 != null) {
                        b(AbstractC5952m63.i(R.string.settings_voice_plan_today, c7639sQ), oe2.b, c7639sQ, 0);
                        b(AbstractC5952m63.i(R.string.settings_voice_plan_week, c7639sQ), oe2.c, c7639sQ, 0);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(12), c1309Mp, c7639sQ, 6);
                    i5 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
                    if (z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    Ve3.g(c7639sQ, mp3, ab1N);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                    }
                    Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                    if (se1.c) {
                        i6 = R.string.settings_voice_common_checking;
                    } else {
                        i6 = R.string.settings_voice_plan_refresh;
                    }
                    strI = AbstractC5952m63.i(i6, c7639sQ);
                    c6986pz0I0 = AbstractC6726p03.i0();
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    c3639dU = (C3639dU) wu;
                    IH.a(strI, new C4828hv0(c3639dU, context, i4), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, c6986pz0I0, false, false, c7639sQ, 0, 104);
                    c7639sQ.b0(-1018279365);
                    bb3 = se1.a;
                    if (AbstractC2894ag3.b(bb3, ae2) || (bb3 instanceof CE1) || AbstractC6394nl0.b(oe2)) {
                        strI2 = AbstractC5952m63.i(R.string.settings_voice_plan_buy, c7639sQ);
                        c6986pz0B = AbstractC7455ri3.b;
                        if (c6986pz0B == null) {
                            C6450nz0 c6450nz0 = new C6450nz0("Rounded.ShoppingCart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i8 = ZJ2.a;
                            C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                            C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(7.0f, 18.0f);
                            c0724Gy1C.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                            c0724Gy1C.j(5.9f, 22.0f, 7.0f, 22.0f);
                            c0724Gy1C.k(2.0f, -0.9f, 2.0f, -2.0f);
                            c0724Gy1C.k(-0.9f, -2.0f, -2.0f, -2.0f);
                            c0724Gy1C.b();
                            c0724Gy1C.i(1.0f, 3.0f);
                            c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            c0724Gy1C.f(1.0f);
                            c0724Gy1C.h(3.6f, 7.59f);
                            c0724Gy1C.h(-1.35f, 2.44f);
                            c0724Gy1C.c(4.52f, 15.37f, 5.48f, 17.0f, 7.0f, 17.0f);
                            c0724Gy1C.f(11.0f);
                            c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                            c0724Gy1C.k(-0.45f, -1.0f, -1.0f, -1.0f);
                            c0724Gy1C.g(7.0f, 15.0f);
                            c0724Gy1C.h(1.1f, -2.0f);
                            c0724Gy1C.f(7.45f);
                            c0724Gy1C.d(0.75f, 0.0f, 1.41f, -0.41f, 1.75f, -1.03f);
                            c0724Gy1C.h(3.58f, -6.49f);
                            c0724Gy1C.d(0.37f, -0.66f, -0.11f, -1.48f, -0.87f, -1.48f);
                            c0724Gy1C.g(5.21f, 4.0f);
                            c0724Gy1C.h(-0.67f, -1.43f);
                            c0724Gy1C.d(-0.16f, -0.35f, -0.52f, -0.57f, -0.9f, -0.57f);
                            c0724Gy1C.g(2.0f, 2.0f);
                            c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                            c0724Gy1C.b();
                            c0724Gy1C.i(17.0f, 18.0f);
                            c0724Gy1C.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                            c0724Gy1C.k(0.89f, 2.0f, 1.99f, 2.0f);
                            c0724Gy1C.k(2.0f, -0.9f, 2.0f, -2.0f);
                            c0724Gy1C.k(-0.9f, -2.0f, -2.0f, -2.0f);
                            c0724Gy1C.b();
                            C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            c6986pz0B = c6450nz0.b();
                            AbstractC7455ri3.b = c6986pz0B;
                        }
                        c6986pz0 = c6986pz0B;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        IH.a(strI2, new C4828hv0(c3639dU, context, 2), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), true, c6986pz0, false, false, c7639sQ, 3072, 96);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C4685hN2(se1, i, 0);
                        return;
                    }
                    return;
                }
                mp = mp4;
                AbstractC6494o8.n(i7, c7639sQ, i7, mp6);
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                c7639sQ.b0(-1847076005);
                if (AbstractC2894ag3.b(se1.a, ae1)) {
                    mp3 = mp5;
                    DA2.b(r(cg2H, se1, jCurrentTimeMillis, zoneIdSystemDefault), a.o(c2527Yh1, 2, 0.0f, 2), AbstractC8407vH.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C8289uq0.G(14.0f, C1794Rg0.W, 0.0f), c7639sQ, 48, 0, 65528);
                } else {
                    mp3 = mp5;
                }
                c7639sQ.r(false);
                oe2 = se1.b;
                i4 = 1;
                AbstractC6394nl0.a(oe2, true, c7639sQ, 48);
                c7639sQ.b0(-1847063644);
                if (oe2 != null) {
                    b(AbstractC5952m63.i(R.string.settings_voice_plan_today, c7639sQ), oe2.b, c7639sQ, 0);
                    b(AbstractC5952m63.i(R.string.settings_voice_plan_week, c7639sQ), oe2.c, c7639sQ, 0);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1Q2 = a.q(d.d(c2527Yh1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(12), c1309Mp, c7639sQ, 6);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q2);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                } else {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                if (se1.c) {
                    i6 = R.string.settings_voice_common_checking;
                } else {
                    i6 = R.string.settings_voice_plan_refresh;
                }
                strI = AbstractC5952m63.i(i6, c7639sQ);
                c6986pz0I0 = AbstractC6726p03.i0();
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                c3639dU = (C3639dU) wu;
                IH.a(strI, new C4828hv0(c3639dU, context, i4), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, c6986pz0I0, false, false, c7639sQ, 0, 104);
                c7639sQ.b0(-1018279365);
                bb3 = se1.a;
                if (AbstractC2894ag3.b(bb3, ae2)) {
                    strI2 = AbstractC5952m63.i(R.string.settings_voice_plan_buy, c7639sQ);
                    c6986pz0B = AbstractC7455ri3.b;
                    if (c6986pz0B == null) {
                        C6450nz0 c6450nz1 = new C6450nz0("Rounded.ShoppingCart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = ZJ2.a;
                        C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1C2 = AbstractC1329Mu.c(7.0f, 18.0f);
                        c0724Gy1C2.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        c0724Gy1C2.j(5.9f, 22.0f, 7.0f, 22.0f);
                        c0724Gy1C2.k(2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C2.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C2.b();
                        c0724Gy1C2.i(1.0f, 3.0f);
                        c0724Gy1C2.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        c0724Gy1C2.f(1.0f);
                        c0724Gy1C2.h(3.6f, 7.59f);
                        c0724Gy1C2.h(-1.35f, 2.44f);
                        c0724Gy1C2.c(4.52f, 15.37f, 5.48f, 17.0f, 7.0f, 17.0f);
                        c0724Gy1C2.f(11.0f);
                        c0724Gy1C2.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c0724Gy1C2.k(-0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1C2.g(7.0f, 15.0f);
                        c0724Gy1C2.h(1.1f, -2.0f);
                        c0724Gy1C2.f(7.45f);
                        c0724Gy1C2.d(0.75f, 0.0f, 1.41f, -0.41f, 1.75f, -1.03f);
                        c0724Gy1C2.h(3.58f, -6.49f);
                        c0724Gy1C2.d(0.37f, -0.66f, -0.11f, -1.48f, -0.87f, -1.48f);
                        c0724Gy1C2.g(5.21f, 4.0f);
                        c0724Gy1C2.h(-0.67f, -1.43f);
                        c0724Gy1C2.d(-0.16f, -0.35f, -0.52f, -0.57f, -0.9f, -0.57f);
                        c0724Gy1C2.g(2.0f, 2.0f);
                        c0724Gy1C2.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c0724Gy1C2.b();
                        c0724Gy1C2.i(17.0f, 18.0f);
                        c0724Gy1C2.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        c0724Gy1C2.k(0.89f, 2.0f, 1.99f, 2.0f);
                        c0724Gy1C2.k(2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C2.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C2.b();
                        C6450nz0.a(c6450nz1, c0724Gy1C2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B = c6450nz1.b();
                        AbstractC7455ri3.b = c6986pz0B;
                    }
                    c6986pz0 = c6986pz0B;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    IH.a(strI2, new C4828hv0(c3639dU, context, 2), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), true, c6986pz0, false, false, c7639sQ, 3072, 96);
                } else {
                    strI2 = AbstractC5952m63.i(R.string.settings_voice_plan_buy, c7639sQ);
                    c6986pz0B = AbstractC7455ri3.b;
                    if (c6986pz0B == null) {
                        C6450nz0 c6450nz2 = new C6450nz0("Rounded.ShoppingCart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = ZJ2.a;
                        C0453Ei2 c0453Ei4 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1C3 = AbstractC1329Mu.c(7.0f, 18.0f);
                        c0724Gy1C3.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        c0724Gy1C3.j(5.9f, 22.0f, 7.0f, 22.0f);
                        c0724Gy1C3.k(2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C3.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C3.b();
                        c0724Gy1C3.i(1.0f, 3.0f);
                        c0724Gy1C3.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        c0724Gy1C3.f(1.0f);
                        c0724Gy1C3.h(3.6f, 7.59f);
                        c0724Gy1C3.h(-1.35f, 2.44f);
                        c0724Gy1C3.c(4.52f, 15.37f, 5.48f, 17.0f, 7.0f, 17.0f);
                        c0724Gy1C3.f(11.0f);
                        c0724Gy1C3.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c0724Gy1C3.k(-0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1C3.g(7.0f, 15.0f);
                        c0724Gy1C3.h(1.1f, -2.0f);
                        c0724Gy1C3.f(7.45f);
                        c0724Gy1C3.d(0.75f, 0.0f, 1.41f, -0.41f, 1.75f, -1.03f);
                        c0724Gy1C3.h(3.58f, -6.49f);
                        c0724Gy1C3.d(0.37f, -0.66f, -0.11f, -1.48f, -0.87f, -1.48f);
                        c0724Gy1C3.g(5.21f, 4.0f);
                        c0724Gy1C3.h(-0.67f, -1.43f);
                        c0724Gy1C3.d(-0.16f, -0.35f, -0.52f, -0.57f, -0.9f, -0.57f);
                        c0724Gy1C3.g(2.0f, 2.0f);
                        c0724Gy1C3.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c0724Gy1C3.b();
                        c0724Gy1C3.i(17.0f, 18.0f);
                        c0724Gy1C3.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        c0724Gy1C3.k(0.89f, 2.0f, 1.99f, 2.0f);
                        c0724Gy1C3.k(2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C3.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C3.b();
                        C6450nz0.a(c6450nz2, c0724Gy1C3.O, "", c0453Ei4, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B = c6450nz2.b();
                        AbstractC7455ri3.b = c6986pz0B;
                    }
                    c6986pz0 = c6986pz0B;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    IH.a(strI2, new C4828hv0(c3639dU, context, 2), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), true, c6986pz0, false, false, c7639sQ, 3072, 96);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                c7639sQ.r(true);
                c7639sQ.r(false);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C4685hN2(se1, i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_voice_plan_title, c7639sQ));
            String strR = r(cg2H, se1, jCurrentTimeMillis, zoneIdSystemDefault);
            Bb3 bb4 = se1.a;
            if (AbstractC2894ag3.b(bb4, ae1) || AbstractC2894ag3.b(bb4, AE1.f)) {
                enumC4567gx = EnumC4567gx.O;
            } else {
                enumC4567gx = bb4 instanceof HE1 ? EnumC4567gx.Q : EnumC4567gx.P;
            }
            AbstractC2904ai3.a(strR, null, enumC4567gx, c7639sQ, 0, 2);
            c7639sQ.b0(1360876368);
            OE1 oe3 = se1.b;
            if (AbstractC6394nl0.b(oe3)) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
                z = false;
                AbstractC6394nl0.a(oe3, false, c7639sQ, 48);
            } else {
                z = false;
            }
            c7639sQ.r(z);
            c7639sQ.b0(1360881444);
            if (oe3 == null) {
                oe1 = oe3;
                z2 = false;
            } else {
                String strD = PU1.d(c2527Yh1, 10, c7639sQ, R.string.settings_voice_plan_today, c7639sQ);
                c7639sQ.b0(1360886006);
                long j2 = oe3.d;
                if (j2 > 0) {
                    j = jCurrentTimeMillis;
                    strJ = AbstractC5952m63.j(R.string.settings_voice_plan_resets, new Object[]{s(cg2H, j2, j, zoneIdSystemDefault)}, c7639sQ);
                } else {
                    j = jCurrentTimeMillis;
                    strJ = "";
                }
                c7639sQ.r(false);
                oe1 = oe3;
                d(strD, oe3.b, strJ, c7639sQ, 0);
                String strD2 = PU1.d(c2527Yh1, 8, c7639sQ, R.string.settings_voice_plan_week, c7639sQ);
                c7639sQ.b0(1360895192);
                long j3 = oe1.e;
                String strJ2 = j3 > 0 ? AbstractC5952m63.j(R.string.settings_voice_plan_resets, new Object[]{s(cg2H, j3, j, zoneIdSystemDefault)}, c7639sQ) : "";
                z2 = false;
                c7639sQ.r(false);
                d(strD2, oe1.c, strJ2, c7639sQ, 0);
            }
            c7639sQ.r(z2);
            float f2 = 10;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(f2), c1309Mp, c7639sQ, 6);
            int i11 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
            MP mp7 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i11))) {
                AbstractC6494o8.n(i11, c7639sQ, i11, mp7);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
            C3639dU c3639dU2 = (C3639dU) wu;
            OE1 oe4 = oe1;
            AbstractC3248c11.c(AbstractC5952m63.i(se1.c ? R.string.settings_voice_common_checking : R.string.settings_voice_plan_refresh, c7639sQ), new C4828hv0(c3639dU2, context, 3), null, null, false, 0L, c7639sQ, 0, 60);
            c7639sQ.b0(-1846983719);
            if (AbstractC2894ag3.b(bb4, ae2) || (bb4 instanceof CE1) || AbstractC6394nl0.b(oe4)) {
                AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_voice_plan_buy, c7639sQ), new C4828hv0(c3639dU2, context, 4), null, null, false, 0L, c7639sQ, 0, 60);
            }
            c7639sQ.r(false);
            i3 = 1;
            c7639sQ.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C4685hN2(se1, i, i3);
        }
    }

    public static final void n(InterfaceC6123mk1 interfaceC6123mk1, Context context, boolean z) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
        editorEdit.putBoolean("enabled", z);
        editorEdit.apply();
        K7.d.a();
        interfaceC6123mk1.setValue(AbstractC8646w93.c(context));
        GD0 gd0 = MayaForegroundService.T5;
        GD0.e(context);
    }

    public static final T7 o(String str, String str2) {
        if (str != null) {
            str2 = NK.g(str2, " ", str);
        }
        return new T7(false, str2);
    }

    public static final String p(CG2 cg2, EnumC4878i6 enumC4878i6, AH2 ah2, Bb3 bb3) {
        int i;
        switch (enumC4878i6.ordinal()) {
            case 0:
                return cg2.a(new Object[0], R.string.settings_voice_why_no_key);
            case 1:
                return cg2.a(new Object[0], R.string.settings_voice_why_no_model);
            case 2:
            case 4:
                return cg2.a(new Object[0], R.string.settings_voice_why_unavailable);
            case 3:
                K7 k7 = K7.d;
                long jC = (AbstractC9316yf3.c(k7.b - System.currentTimeMillis(), 0L) / 60000) + 1;
                J7 j7 = k7.c;
                int i2 = j7 == null ? -1 : AbstractC6291nN2.c[j7.ordinal()];
                if (i2 == -1) {
                    i = R.string.settings_voice_held_fault;
                } else if (i2 == 1) {
                    i = R.string.settings_voice_held_llm_config;
                } else if (i2 == 2) {
                    i = R.string.settings_voice_held_llm_down;
                } else if (i2 == 3) {
                    i = R.string.settings_voice_held_ears;
                } else if (i2 == 4) {
                    i = R.string.settings_voice_held_voice;
                } else {
                    if (i2 != 5) {
                        throw new C6288nN();
                    }
                    i = R.string.settings_voice_held_plan;
                }
                return cg2.a(new Object[]{cg2.a(new Object[0], i), String.valueOf(jC)}, R.string.settings_voice_why_held);
            case 5:
                return cg2.a(new Object[0], R.string.settings_voice_why_no_ears);
            case 6:
                return cg2.a(new Object[0], R.string.settings_voice_why_checking);
            case 7:
                C8946xH2 c8946xH2 = ah2 instanceof C8946xH2 ? (C8946xH2) ah2 : null;
                String str = c8946xH2 != null ? c8946xH2.b : null;
                if (str == null) {
                    str = "";
                }
                if (str.equals("device_cap")) {
                    return cg2.a(new Object[0], R.string.settings_voice_why_licence_cap);
                }
                return str.equals("inactive") ? cg2.a(new Object[0], R.string.settings_voice_why_licence_inactive) : cg2.a(new Object[0], R.string.settings_voice_why_licence_needed);
            case 8:
                return cg2.a(new Object[0], R.string.settings_voice_why_suspended);
            case 9:
                C9482zH2 c9482zH2 = ah2 instanceof C9482zH2 ? (C9482zH2) ah2 : null;
                int i3 = c9482zH2 != null ? c9482zH2.a : 0;
                int i4 = i3 != 0 ? AbstractC6291nN2.b[AbstractC0094Ax.C(i3)] : -1;
                if (i4 != 1) {
                    return i4 != 2 ? cg2.a(new Object[0], R.string.settings_voice_why_unreachable) : cg2.a(new Object[0], R.string.settings_voice_why_server);
                }
                return cg2.a(new Object[0], R.string.settings_voice_why_busy);
            case 10:
                return cg2.a(new Object[0], R.string.settings_voice_why_server_not_ready);
            case 11:
                return cg2.a(new Object[0], R.string.settings_voice_why_clock);
            case 12:
                return cg2.a(new Object[0], R.string.settings_voice_why_rejected);
            case TYPE_UINT32_VALUE:
                return cg2.a(new Object[0], R.string.settings_voice_why_rules_outdated);
            case TYPE_ENUM_VALUE:
                return cg2.a(new Object[0], R.string.settings_voice_why_key_locked);
            case TYPE_SFIXED32_VALUE:
                long jCurrentTimeMillis = System.currentTimeMillis();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                if (bb3 instanceof DE1) {
                    return cg2.a(new Object[]{s(cg2, ((DE1) bb3).b, jCurrentTimeMillis, zoneIdSystemDefault)}, R.string.settings_voice_why_plan_daily);
                }
                return bb3 instanceof EE1 ? cg2.a(new Object[]{s(cg2, ((EE1) bb3).b, jCurrentTimeMillis, zoneIdSystemDefault)}, R.string.settings_voice_why_plan_weekly) : cg2.a(new Object[0], R.string.settings_voice_why_plan_limit);
            case 16:
                return cg2.a(new Object[0], R.string.settings_voice_why_plan_none);
            case TYPE_SINT32_VALUE:
                CE1 ce1 = bb3 instanceof CE1 ? (CE1) bb3 : null;
                if (ce1 != null) {
                    long j = ce1.b;
                    Long lValueOf = j > 0 ? Long.valueOf(j) : null;
                    if (lValueOf != null) {
                        return cg2.a(new Object[]{d.format(Instant.ofEpochMilli(lValueOf.longValue()).atZone(ZoneId.systemDefault()))}, R.string.settings_voice_why_plan_ended_on);
                    }
                }
                return cg2.a(new Object[0], R.string.settings_voice_why_plan_ended);
            case TYPE_SINT64_VALUE:
                return cg2.a(new Object[0], R.string.settings_voice_why_plan_testers);
            default:
                throw new C6288nN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(Context context, InterfaceC4174fU interfaceC4174fU) {
        C6559oN2 c6559oN2;
        Object nu1;
        if (interfaceC4174fU instanceof C6559oN2) {
            c6559oN2 = (C6559oN2) interfaceC4174fU;
            int i = c6559oN2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6559oN2.T = i - Integer.MIN_VALUE;
            } else {
                c6559oN2 = new C6559oN2(interfaceC4174fU);
            }
        } else {
            c6559oN2 = new C6559oN2(interfaceC4174fU);
        }
        Object objJ = c6559oN2.S;
        XU xu = XU.O;
        int i2 = c6559oN2.T;
        try {
            if (i2 == 0) {
                Gg3.i(objJ);
                WM0 wm0V = WM0.w.v(context);
                c6559oN2.R = context;
                c6559oN2.T = 1;
                objJ = wm0V.b.j(c6559oN2);
                if (objJ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = c6559oN2.R;
                Gg3.i(objJ);
            }
            nu1 = (String) objJ;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String string = AbstractC5868ln2.s0((String) nu1).toString();
        if (string.length() > 0) {
            try {
                ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("licence", string));
                Toast.makeText(context, AbstractC8765wc3.h(context, R.string.system_plan_key_copied, new Object[0]), 1).show();
            } catch (Throwable unused) {
            }
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456));
        } catch (Throwable unused2) {
        }
        return UG2.a;
    }

    public static final String r(CG2 cg2, SE1 se1, long j, ZoneId zoneId) {
        String strA;
        OE1 oe1 = se1.b;
        boolean z = oe1 != null && oe1.f;
        DateTimeFormatter dateTimeFormatter = d;
        String strA2 = null;
        if (oe1 != null) {
            long j2 = oe1.a;
            Long lValueOf = Long.valueOf(j2);
            if (j2 <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                strA2 = cg2.a(new Object[]{dateTimeFormatter.format(Instant.ofEpochMilli(lValueOf.longValue()).atZone(zoneId))}, z ? R.string.settings_voice_plan_trial_until : R.string.settings_voice_plan_active_until);
            }
        }
        AE1 ae1 = AE1.f;
        Bb3 bb3 = se1.a;
        if (AbstractC2894ag3.b(bb3, ae1)) {
            return cg2.a(new Object[0], se1.c ? R.string.settings_voice_plan_checking : R.string.settings_voice_plan_not_checked);
        }
        if (AbstractC2894ag3.b(bb3, AE1.c)) {
            if (strA2 == null) {
                return cg2.a(new Object[0], z ? R.string.settings_voice_plan_trial : R.string.settings_voice_plan_active);
            }
            return strA2;
        }
        if (bb3 instanceof DE1) {
            strA = cg2.a(new Object[]{s(cg2, ((DE1) bb3).b, j, zoneId)}, R.string.settings_voice_plan_limit_daily);
            if (strA2 != null) {
                strA = NK.g(strA, " ", strA2);
            }
        } else {
            if (!(bb3 instanceof EE1)) {
                if (AbstractC2894ag3.b(bb3, AE1.e)) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_none);
                }
                if (bb3 instanceof CE1) {
                    long j3 = ((CE1) bb3).b;
                    return NK.g(j3 > 0 ? cg2.a(new Object[]{dateTimeFormatter.format(Instant.ofEpochMilli(j3).atZone(zoneId))}, R.string.settings_voice_plan_ended_on) : cg2.a(new Object[0], R.string.settings_voice_plan_ended), " ", cg2.a(new Object[0], R.string.settings_voice_plan_renew));
                }
                if (AbstractC2894ag3.b(bb3, AE1.h)) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_testers);
                }
                if (bb3 instanceof FE1) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_not_licensed);
                }
                if (bb3 instanceof HE1) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_suspended);
                }
                if (AbstractC2894ag3.b(bb3, AE1.g)) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_not_configured);
                }
                if (bb3 instanceof BE1) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_busy);
                }
                if (bb3 instanceof IE1) {
                    return cg2.a(new Object[0], ((IE1) bb3).b == 1 ? R.string.settings_voice_plan_offline : R.string.settings_voice_plan_server_problem);
                }
                if (AbstractC2894ag3.b(bb3, AE1.d)) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_clock);
                }
                if (bb3 instanceof GE1) {
                    return cg2.a(new Object[0], R.string.settings_voice_plan_rejected);
                }
                throw new C6288nN();
            }
            strA = cg2.a(new Object[]{s(cg2, ((EE1) bb3).b, j, zoneId)}, R.string.settings_voice_plan_limit_weekly);
            if (strA2 != null) {
                strA = NK.g(strA, " ", strA2);
            }
        }
        return strA;
    }

    public static final String s(CG2 cg2, long j, long j2, ZoneId zoneId) {
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(zoneId);
        long j3 = j - j2;
        return (0 > j3 || j3 >= 86400001) ? cg2.a(new Object[]{e.format(zonedDateTimeAtZone)}, R.string.settings_voice_plan_on) : cg2.a(new Object[]{f.format(zonedDateTimeAtZone)}, R.string.settings_voice_plan_at);
    }
}
