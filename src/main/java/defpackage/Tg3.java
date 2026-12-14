package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Tg3 {
    /* JADX WARN: Code duplicated, block: B:101:0x041a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0440  */
    /* JADX WARN: Code duplicated, block: B:107:0x046a  */
    /* JADX WARN: Code duplicated, block: B:108:0x046c  */
    /* JADX WARN: Code duplicated, block: B:111:0x047e  */
    /* JADX WARN: Code duplicated, block: B:114:0x048b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0495  */
    /* JADX WARN: Code duplicated, block: B:118:0x0498  */
    /* JADX WARN: Code duplicated, block: B:121:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:122:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:128:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0163  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:52:0x0188  */
    /* JADX WARN: Code duplicated, block: B:53:0x0194  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0213  */
    /* JADX WARN: Code duplicated, block: B:70:0x0229  */
    /* JADX WARN: Code duplicated, block: B:72:0x0240  */
    /* JADX WARN: Code duplicated, block: B:75:0x026d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0279  */
    /* JADX WARN: Code duplicated, block: B:80:0x02db  */
    /* JADX WARN: Code duplicated, block: B:82:0x0300  */
    /* JADX WARN: Code duplicated, block: B:83:0x030c  */
    /* JADX WARN: Code duplicated, block: B:86:0x033e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0345  */
    /* JADX WARN: Code duplicated, block: B:89:0x0349  */
    /* JADX WARN: Code duplicated, block: B:94:0x0366  */
    /* JADX WARN: Code duplicated, block: B:97:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:99:0x0416  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(long j, C7639sQ c7639sQ, int i) throws Throwable {
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        C5227jP2 c5227jP2;
        C1309Mp c1309Mp;
        GD0 gd0;
        long jB;
        Object objQ;
        C3118bX1 c3118bX1B;
        int i3;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        boolean zBooleanValue;
        String str;
        String str2;
        String strJ;
        long j2;
        GD0 gd1;
        C2527Yh1 c2527Yh1;
        MP mp2;
        Throwable th;
        boolean z;
        InterfaceC6123mk1 interfaceC6123mk2;
        boolean z2;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC6123mk1 interfaceC6123mk4;
        boolean z3;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk5;
        boolean z4;
        C5227jP2 c5227jP3;
        C5227jP2 c5227jP4;
        Object objJ;
        String strI;
        C4506gi c4506gi;
        Object objQ3;
        InterfaceC6123mk1 interfaceC6123mk6;
        float f;
        C3118bX1 c3118bX1B2;
        int i4;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        String strI2;
        c7639sQ.d0(-464841548);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1859924860);
            Object objQ4 = c7639sQ.Q();
            Object obj = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ4 == obj) {
                objQ4 = T03.h("", h53);
                c7639sQ.l0(objQ4);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ4;
            Object objI = AbstractC9355yo2.i(-1859923124, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1859921116, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h("", h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1859919417, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI3;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(MayaForegroundService.y6, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(MayaForegroundService.w6, c7639sQ);
            C5227jP2 c5227jP5 = (C5227jP2) interfaceC6123mk1F.getValue();
            c7639sQ.b0(-1859901971);
            boolean zG = c7639sQ.g(interfaceC6123mk1F);
            Object objQ5 = c7639sQ.Q();
            if (zG || objQ5 == obj) {
                objQ5 = new C3575dE(interfaceC6123mk1F, interfaceC6123mk10, null);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, c5227jP5);
            BU0 bu0G = AbstractC7837t83.g(new I2(1), new C3842eE(context, interfaceC6123mk8, interfaceC6123mk9), c7639sQ, 8);
            C5706lB1 c5706lB1 = (C5706lB1) interfaceC6123mk1F2.getValue();
            c7639sQ.b0(-1859871264);
            if (c5706lB1 != null) {
                c(c5706lB1, j, new C1833Rq(1, interfaceC6123mk10, context), new C1833Rq(2, interfaceC6123mk10, context), c7639sQ, (i2 << 3) & 112);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new WD(j, i, 1);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            boolean z5 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z5) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            MP mp3 = C4962iQ.f;
            Ve3.g(c7639sQ, mp3, mmA);
            MP mp4 = C4962iQ.e;
            Ve3.g(c7639sQ, mp4, ab1N3);
            MP mp5 = C4962iQ.g;
            InterfaceC6123mk1 interfaceC6123mk11 = interfaceC6123mk9;
            if (c7639sQ.O) {
                interfaceC6123mk1 = interfaceC6123mk8;
            } else {
                interfaceC6123mk1 = interfaceC6123mk8;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                c5227jP2 = (C5227jP2) interfaceC6123mk1F.getValue();
                c7639sQ.b0(758349253);
                c1309Mp = C8289uq0.Y;
                gd0 = AbstractC5416k63.a;
                if (c5227jP2 == null) {
                    c2527Yh1 = c2527Yh2;
                    gd1 = gd0;
                    mp2 = mp5;
                    z = true;
                    th = null;
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh2, RW1.a());
                    if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                        jB = C8427vM.b(0.18f, j);
                    } else {
                        C4506gi.a.a();
                        jB = C4506gi.c().i;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, jB, gd0);
                    c7639sQ.b0(-1849195619);
                    objQ = c7639sQ.Q();
                    if (objQ == obj) {
                        objQ = new MB(interfaceC6123mk10, 8);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ, 7), AbstractC7156qc1.c, AbstractC7156qc1.b);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    i3 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    if (z5) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp3, c3118bX1B);
                    Ve3.g(c7639sQ, mp4, ab1N);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp5);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                    zBooleanValue = ((Boolean) interfaceC6123mk10.getValue()).booleanValue();
                    str = c5227jP2.b;
                    str2 = c5227jP2.a;
                    if (zBooleanValue) {
                        c7639sQ.b0(-1923708955);
                        strJ = AbstractC5952m63.j(R.string.shell_chat_replying_to, new Object[]{str2, str}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1923705982);
                        strJ = AbstractC5952m63.j(R.string.shell_chat_reply_to, new Object[]{str2, str}, c7639sQ);
                        c7639sQ.r(false);
                    }
                    String str3 = strJ;
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().p;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().q;
                    }
                    gd1 = gd0;
                    c2527Yh1 = c2527Yh2;
                    mp2 = mp5;
                    th = null;
                    DA2.b(str3, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ, 0, 3072, 57338);
                    z = true;
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                }
                interfaceC6123mk2 = interfaceC6123mk1;
                if (((Uri) AbstractC6494o8.h(c7639sQ, false, 758378399, interfaceC6123mk2)) != null) {
                    InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(c2527Yh1, RW1.a());
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1A2, C4506gi.c().i, gd1);
                    c7639sQ.b0(758383851);
                    objQ3 = c7639sQ.Q();
                    if (objQ3 == obj) {
                        interfaceC6123mk6 = interfaceC6123mk11;
                        objQ3 = new C6643oh(interfaceC6123mk2, interfaceC6123mk6, 5);
                        c7639sQ.l0(objQ3);
                    } else {
                        interfaceC6123mk6 = interfaceC6123mk11;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1B2, false, null, null, (InterfaceC0035Ai0) objQ3, 7);
                    float f2 = AbstractC7156qc1.c;
                    f = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E, f2, f);
                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    i4 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
                    if (z5) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp3, c3118bX1B2);
                    Ve3.g(c7639sQ, mp4, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp2);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                    C2527Yh1 c2527Yh3 = c2527Yh1;
                    interfaceC6123mk11 = interfaceC6123mk6;
                    z3 = false;
                    AbstractC3760dw0.a(AbstractC6726p03.g(), null, d.l(c2527Yh1, 13), j, c7639sQ, ((i2 << 9) & 7168) | 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, f));
                    c7639sQ.b0(-1849148955);
                    strI2 = (String) interfaceC6123mk11.getValue();
                    if (AbstractC8011tn2.o(strI2)) {
                        strI2 = AbstractC5952m63.i(R.string.shell_chat_attachment_default, c7639sQ);
                    }
                    c7639sQ.r(false);
                    String strJ2 = AbstractC5952m63.j(R.string.shell_chat_attachment_remove, new Object[]{strI2}, c7639sQ);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    interfaceC6123mk4 = interfaceC6123mk10;
                    interfaceC6123mk3 = interfaceC6123mk7;
                    DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B1, c7639sQ, 0, 3072, 57338);
                    z2 = true;
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, 6));
                } else {
                    z2 = z;
                    interfaceC6123mk3 = interfaceC6123mk7;
                    interfaceC6123mk4 = interfaceC6123mk10;
                    z3 = false;
                }
                c7639sQ.r(z3);
                String str4 = (String) interfaceC6123mk3.getValue();
                c7639sQ.b0(758413554);
                objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = new C7540s3(interfaceC6123mk3, 17);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ2;
                c7639sQ.r(z3);
                interfaceC6123mk5 = interfaceC6123mk4;
                C2397Xb c2397Xb = new C2397Xb(context, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk11, 2);
                if (((Uri) interfaceC6123mk2.getValue()) != null) {
                    z4 = z2;
                } else {
                    z4 = z3;
                }
                C8518vh c8518vh = new C8518vh(bu0G, 5);
                c5227jP3 = (C5227jP2) interfaceC6123mk1F.getValue();
                if (c5227jP3 != null) {
                    c5227jP4 = c5227jP3;
                    if (!((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                        c5227jP4 = th;
                    }
                } else {
                    c5227jP4 = th;
                }
                c7639sQ.b0(758422055);
                if (c5227jP4 == 0) {
                    objJ = th;
                } else {
                    objJ = AbstractC5952m63.j(R.string.shell_chat_reply_hint, new Object[]{c5227jP4.b}, c7639sQ);
                }
                c7639sQ.r(z3);
                c7639sQ.b0(758420170);
                if (objJ == null) {
                    strI = AbstractC5952m63.i(R.string.shell_chat_ask_anything, c7639sQ);
                } else {
                    strI = objJ;
                }
                c7639sQ.r(z3);
                AbstractC7529s03.c(str4, interfaceC0139Bi0, c2397Xb, j, z4, c8518vh, strI, false, 0, false, 0L, 0L, c7639sQ, ((i2 << 9) & 7168) | 48, 0, 3968);
                c7639sQ.r(true);
            }
            AbstractC6494o8.n(i5, c7639sQ, i5, mp5);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
            c5227jP2 = (C5227jP2) interfaceC6123mk1F.getValue();
            c7639sQ.b0(758349253);
            c1309Mp = C8289uq0.Y;
            gd0 = AbstractC5416k63.a;
            if (c5227jP2 == null) {
                c2527Yh1 = c2527Yh2;
                gd1 = gd0;
                mp2 = mp5;
                z = true;
                th = null;
            } else {
                InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(c2527Yh2, RW1.a());
                if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                    jB = C8427vM.b(0.18f, j);
                } else {
                    C4506gi.a.a();
                    jB = C4506gi.c().i;
                }
                InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(interfaceC3170bi1A3, jB, gd0);
                c7639sQ.b0(-1849195619);
                objQ = c7639sQ.Q();
                if (objQ == obj) {
                    objQ = new MB(interfaceC6123mk10, 8);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1N3 = androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1B3, false, null, null, (InterfaceC0035Ai0) objQ, 7), AbstractC7156qc1.c, AbstractC7156qc1.b);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                i3 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
                if (z5) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                Ve3.g(c7639sQ, mp4, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp5);
                } else {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp5);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                zBooleanValue = ((Boolean) interfaceC6123mk10.getValue()).booleanValue();
                str = c5227jP2.b;
                str2 = c5227jP2.a;
                if (zBooleanValue) {
                    c7639sQ.b0(-1923708955);
                    strJ = AbstractC5952m63.j(R.string.shell_chat_replying_to, new Object[]{str2, str}, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1923705982);
                    strJ = AbstractC5952m63.j(R.string.shell_chat_reply_to, new Object[]{str2, str}, c7639sQ);
                    c7639sQ.r(false);
                }
                String str5 = strJ;
                ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().p;
                } else {
                    C4506gi.a.a();
                    j2 = C4506gi.c().q;
                }
                gd1 = gd0;
                c2527Yh1 = c2527Yh2;
                mp2 = mp5;
                th = null;
                DA2.b(str5, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B2, c7639sQ, 0, 3072, 57338);
                z = true;
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            }
            interfaceC6123mk2 = interfaceC6123mk1;
            if (((Uri) AbstractC6494o8.h(c7639sQ, false, 758378399, interfaceC6123mk2)) != null) {
                InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(c2527Yh1, RW1.a());
                c4506gi = C4506gi.a;
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1B4 = a.b(interfaceC3170bi1A4, C4506gi.c().i, gd1);
                c7639sQ.b0(758383851);
                objQ3 = c7639sQ.Q();
                if (objQ3 == obj) {
                    interfaceC6123mk6 = interfaceC6123mk11;
                    objQ3 = new C6643oh(interfaceC6123mk2, interfaceC6123mk6, 5);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk6 = interfaceC6123mk11;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E2 = a.e(interfaceC3170bi1B4, false, null, null, (InterfaceC0035Ai0) objQ3, 7);
                float f3 = AbstractC7156qc1.c;
                f = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N4 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E2, f3, f);
                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                i4 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N4);
                if (z5) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B2);
                Ve3.g(c7639sQ, mp4, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp2);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp2);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                C2527Yh1 c2527Yh4 = c2527Yh1;
                interfaceC6123mk11 = interfaceC6123mk6;
                z3 = false;
                AbstractC3760dw0.a(AbstractC6726p03.g(), null, d.l(c2527Yh1, 13), j, c7639sQ, ((i2 << 9) & 7168) | 432, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh4, f));
                c7639sQ.b0(-1849148955);
                strI2 = (String) interfaceC6123mk11.getValue();
                if (AbstractC8011tn2.o(strI2)) {
                    strI2 = AbstractC5952m63.i(R.string.shell_chat_attachment_default, c7639sQ);
                }
                c7639sQ.r(false);
                String strJ3 = AbstractC5952m63.j(R.string.shell_chat_attachment_remove, new Object[]{strI2}, c7639sQ);
                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                interfaceC6123mk4 = interfaceC6123mk10;
                interfaceC6123mk3 = interfaceC6123mk7;
                DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B3, c7639sQ, 0, 3072, 57338);
                z2 = true;
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh4, 6));
            } else {
                z2 = z;
                interfaceC6123mk3 = interfaceC6123mk7;
                interfaceC6123mk4 = interfaceC6123mk10;
                z3 = false;
            }
            c7639sQ.r(z3);
            String str6 = (String) interfaceC6123mk3.getValue();
            c7639sQ.b0(758413554);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C7540s3(interfaceC6123mk3, 17);
                c7639sQ.l0(objQ2);
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ2;
            c7639sQ.r(z3);
            interfaceC6123mk5 = interfaceC6123mk4;
            C2397Xb c2397Xb2 = new C2397Xb(context, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk11, 2);
            if (((Uri) interfaceC6123mk2.getValue()) != null) {
                z4 = z2;
            } else {
                z4 = z3;
            }
            C8518vh c8518vh2 = new C8518vh(bu0G, 5);
            c5227jP3 = (C5227jP2) interfaceC6123mk1F.getValue();
            if (c5227jP3 != null) {
                c5227jP4 = c5227jP3;
                if (!((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                    c5227jP4 = th;
                }
            } else {
                c5227jP4 = th;
            }
            c7639sQ.b0(758422055);
            if (c5227jP4 == 0) {
                objJ = th;
            } else {
                objJ = AbstractC5952m63.j(R.string.shell_chat_reply_hint, new Object[]{c5227jP4.b}, c7639sQ);
            }
            c7639sQ.r(z3);
            c7639sQ.b0(758420170);
            if (objJ == null) {
                strI = AbstractC5952m63.i(R.string.shell_chat_ask_anything, c7639sQ);
            } else {
                strI = objJ;
            }
            c7639sQ.r(z3);
            AbstractC7529s03.c(str6, interfaceC0139Bi1, c2397Xb2, j, z4, c8518vh2, strI, false, 0, false, 0L, 0L, c7639sQ, ((i2 << 9) & 7168) | 48, 0, 3968);
            c7639sQ.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new WD(j, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0356  */
    /* JADX WARN: Code duplicated, block: B:102:0x0363  */
    /* JADX WARN: Code duplicated, block: B:105:0x0399  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:108:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:113:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:120:0x046f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0483  */
    /* JADX WARN: Code duplicated, block: B:123:0x0490  */
    /* JADX WARN: Code duplicated, block: B:126:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:128:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:129:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:136:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:138:0x057e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0582  */
    /* JADX WARN: Code duplicated, block: B:142:0x0593  */
    /* JADX WARN: Code duplicated, block: B:144:0x0597  */
    /* JADX WARN: Code duplicated, block: B:146:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:148:0x0630  */
    /* JADX WARN: Code duplicated, block: B:150:0x0654  */
    /* JADX WARN: Code duplicated, block: B:153:0x0690  */
    /* JADX WARN: Code duplicated, block: B:155:0x0697  */
    /* JADX WARN: Code duplicated, block: B:156:0x069b  */
    /* JADX WARN: Code duplicated, block: B:163:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0777  */
    /* JADX WARN: Code duplicated, block: B:169:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:171:0x07df  */
    /* JADX WARN: Code duplicated, block: B:172:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:174:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:176:0x0800  */
    /* JADX WARN: Code duplicated, block: B:177:0x0802  */
    /* JADX WARN: Code duplicated, block: B:181:0x0823  */
    /* JADX WARN: Code duplicated, block: B:183:0x082f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0888  */
    /* JADX WARN: Code duplicated, block: B:189:0x089a  */
    /* JADX WARN: Code duplicated, block: B:191:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:192:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0908  */
    /* JADX WARN: Code duplicated, block: B:200:0x0912  */
    /* JADX WARN: Code duplicated, block: B:202:0x0916  */
    /* JADX WARN: Code duplicated, block: B:204:0x0920  */
    /* JADX WARN: Code duplicated, block: B:66:0x0203  */
    /* JADX WARN: Code duplicated, block: B:68:0x020a  */
    /* JADX WARN: Code duplicated, block: B:69:0x020e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0229  */
    /* JADX WARN: Code duplicated, block: B:77:0x0244  */
    /* JADX WARN: Code duplicated, block: B:79:0x0252  */
    /* JADX WARN: Code duplicated, block: B:80:0x027d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0285  */
    /* JADX WARN: Code duplicated, block: B:84:0x0289  */
    /* JADX WARN: Code duplicated, block: B:87:0x029b  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:92:0x0309  */
    /* JADX WARN: Code duplicated, block: B:99:0x0342  */
    /* JADX WARN: Failed to calculate best type for var: r70v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r70v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r70v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r70v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v32 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v32 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v32 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v32 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v39 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v39 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v39 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v39 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v83 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v83 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v83 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v83 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v84 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v84 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v84 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v84 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r70v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r70v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r70v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r70v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r43v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r70v0, types: [sQ] */
    /* JADX WARN: Type inference failed for: r9v32, types: [sQ] */
    /* JADX WARN: Type inference failed for: r9v33, types: [sQ] */
    /* JADX WARN: Type inference failed for: r9v39, types: [sQ] */
    /* JADX WARN: Type inference failed for: r9v83 */
    /* JADX WARN: Type inference failed for: r9v84 */
    public static final void b(long j, C7639sQ c7639sQ, int i) throws Throwable {
        Context context;
        ?? arrayList;
        Object obj;
        MP mp;
        float f;
        C1309Mp c1309Mp;
        Ki3 ki3;
        InterfaceC6123mk1 interfaceC6123mk1;
        ?? r43;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        Object obj2;
        int i3;
        int i4;
        InterfaceC6123mk1 interfaceC6123mk2;
        C4506gi c4506gi;
        Object objQ;
        float f2;
        C3118bX1 c3118bX1B2;
        int i5;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        Object obj3;
        float f3;
        boolean z;
        C9224yK0 c9224yK0A;
        C5 c5O;
        InterfaceC3170bi1 interfaceC3170bi1D;
        Object obj4;
        int i6;
        Context context2;
        InterfaceC6123mk1 interfaceC6123mk3;
        int i7;
        float f4;
        ?? r9;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk4;
        Object objQ3;
        float f5;
        boolean z2;
        int i8;
        long j2;
        Object obj5;
        Object objQ4;
        InterfaceC6123mk1 interfaceC6123mk5;
        float f6;
        C3118bX1 c3118bX1B3;
        int i9;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        MP mp2;
        C1309Mp c1309Mp2;
        MP mp3;
        Object obj6;
        MP mp4;
        boolean z3;
        InterfaceC6123mk1 interfaceC6123mk6;
        Object objQ5;
        Object obj7;
        InterfaceC6123mk1 interfaceC6123mk7;
        float f7;
        C3118bX1 c3118bX1B4;
        int i10;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        long j3 = j;
        c7639sQ.d0(1997263735);
        int i11 = (i & 14) == 0 ? (c7639sQ.f(j3) ? 4 : 2) | i : i;
        if ((i11 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context3 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1569513235);
            Object objQ6 = c7639sQ.Q();
            Object obj8 = C6300nQ.a;
            if (objQ6 == obj8) {
                objQ6 = C2772aE.k.i(context3);
                c7639sQ.l0(objQ6);
            }
            C2772aE c2772aE = (C2772aE) objQ6;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c2772aE.f, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c2772aE.h, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(MayaForegroundService.s6, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(MayaForegroundService.k6, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F5 = I2.f(MayaForegroundService.u6, c7639sQ);
            boolean z4 = (((EnumC5004ia1) interfaceC6123mk1F4.getValue()) == EnumC5004ia1.O || ((EnumC5004ia1) interfaceC6123mk1F4.getValue()) == EnumC5004ia1.S) ? false : true;
            c7639sQ.b0(1569535928);
            Object objQ7 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ7 == obj8) {
                objQ7 = T03.h(null, h53);
                c7639sQ.l0(objQ7);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objQ7;
            Object objI = AbstractC9355yo2.i(1569538218, c7639sQ, false);
            if (objI == obj8) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1569540106, c7639sQ, false);
            if (objI2 == obj8) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            Object objQ8 = c7639sQ.Q();
            if (objQ8 == obj8) {
                objQ8 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ8).O;
            if (((C5244jU) interfaceC6123mk8.getValue()) != null) {
                List<C3040bE> list = ((C5244jU) interfaceC6123mk8.getValue()).c;
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
                for (C3040bE c3040bE : list) {
                    arrayList2.add(new C3307cE(c3040bE.b, c3040bE.a, false));
                    context3 = context3;
                }
                context = context3;
                arrayList = arrayList2;
            } else {
                context = context3;
                if (z4) {
                    arrayList = (List) interfaceC6123mk1F3.getValue();
                } else {
                    List<C3040bE> list2 = (List) interfaceC6123mk1F.getValue();
                    arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                    for (C3040bE c3040bE2 : list2) {
                        arrayList.add(new C3307cE(c3040bE2.b, c3040bE2.a, false));
                    }
                }
            }
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(Dg3.h(d.c), 14, 0.0f, 2);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i12 = c7639sQ.P;
            AB1 ab1N5 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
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
            MP mp5 = C4962iQ.f;
            Ve3.g(c7639sQ, mp5, mmA);
            MP mp6 = C4962iQ.e;
            Ve3.g(c7639sQ, mp6, ab1N5);
            MP mp7 = C4962iQ.g;
            if (c7639sQ.O) {
                obj = obj8;
            } else {
                obj = obj8;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C5);
                f = 6;
                InterfaceC3170bi1 interfaceC3170bi1O2 = androidx.compose.foundation.layout.a.o(d.d(c2527Yh1, 1.0f), 0.0f, f, 1);
                c1309Mp = C8289uq0.Y;
                ki3 = AbstractC8255ui.a;
                interfaceC6123mk1 = interfaceC6123mk10;
                r43 = arrayList;
                c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                i2 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O2);
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp5, c3118bX1B);
                Ve3.g(c7639sQ, mp6, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp7);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                if (((C5244jU) interfaceC6123mk8.getValue()) == null) {
                    c7639sQ.b0(1622690758);
                    c7639sQ.b0(1022174408);
                    if (z4) {
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, f), RW1.a);
                        C4506gi.a.a();
                        z2 = false;
                        AbstractC1837Rr.a(a.b(interfaceC3170bi1A, C4506gi.c().n, AbstractC5416k63.a), c7639sQ, 0);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.b));
                    } else {
                        z2 = false;
                    }
                    c7639sQ.r(z2);
                    if (z4) {
                        i8 = R.string.shell_chat_live;
                    } else {
                        i8 = R.string.shell_chat_title;
                    }
                    String strI = AbstractC5952m63.i(i8, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    if (z4) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().p;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().q;
                    }
                    i4 = 6;
                    i3 = 14;
                    obj5 = obj;
                    DA2.b(strI, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
                    c7639sQ.b0(1022201031);
                    if (!(!((List) interfaceC6123mk1F2.getValue()).isEmpty()) || (!r43.isEmpty())) {
                        InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                        c7639sQ.b0(1022208957);
                        objQ4 = c7639sQ.Q();
                        if (objQ4 == obj5) {
                            interfaceC6123mk5 = interfaceC6123mk1;
                            objQ4 = new MB(interfaceC6123mk5, 9);
                            c7639sQ.l0(objQ4);
                        } else {
                            interfaceC6123mk5 = interfaceC6123mk1;
                        }
                        c7639sQ.r(false);
                        InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1A2, false, null, null, (InterfaceC0035Ai0) objQ4, 7);
                        float f8 = AbstractC7156qc1.c;
                        f6 = AbstractC7156qc1.b;
                        InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E, f8, f6);
                        c3118bX1B3 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                        i9 = c7639sQ.P;
                        ab1N3 = c7639sQ.n();
                        interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                        Ve3.g(c7639sQ, mp5, c3118bX1B3);
                        Ve3.g(c7639sQ, mp6, ab1N3);
                        if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                            mp2 = mp7;
                        } else {
                            mp2 = mp7;
                            AbstractC6494o8.n(i9, c7639sQ, i9, mp2);
                        }
                        Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                        C6986pz0 c6986pz0B = AbstractC6726p03.B();
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        c1309Mp2 = c1309Mp;
                        interfaceC6123mk1 = interfaceC6123mk5;
                        mp3 = mp;
                        obj6 = obj5;
                        mp4 = mp6;
                        AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f6));
                        String strI2 = AbstractC5952m63.i(R.string.shell_chat_clear, c7639sQ);
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi2.a();
                        DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                        z3 = true;
                        c7639sQ.r(true);
                    } else {
                        z3 = true;
                        mp2 = mp7;
                        obj6 = obj5;
                        mp4 = mp6;
                        mp3 = mp;
                        c1309Mp2 = c1309Mp;
                    }
                    c7639sQ.r(false);
                    if (((List) interfaceC6123mk1F2.getValue()).isEmpty() ^ z3) {
                        InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                        c7639sQ.b0(1022236476);
                        objQ5 = c7639sQ.Q();
                        obj7 = obj6;
                        if (objQ5 == obj7) {
                            interfaceC6123mk7 = interfaceC6123mk9;
                            objQ5 = new MB(interfaceC6123mk7, 10);
                            c7639sQ.l0(objQ5);
                        } else {
                            interfaceC6123mk7 = interfaceC6123mk9;
                        }
                        c7639sQ.r(false);
                        InterfaceC3170bi1 interfaceC3170bi1E2 = a.e(interfaceC3170bi1A3, false, null, null, (InterfaceC0035Ai0) objQ5, 7);
                        float f9 = AbstractC7156qc1.c;
                        f7 = AbstractC7156qc1.b;
                        InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E2, f9, f7);
                        c3118bX1B4 = AbstractC2850aX1.b(ki3, c1309Mp2, c7639sQ, 48);
                        i10 = c7639sQ.P;
                        ab1N4 = c7639sQ.n();
                        interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
                        if (interfaceC5041ii instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp5, c3118bX1B4);
                        Ve3.g(c7639sQ, mp4, ab1N4);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp2);
                        }
                        Ve3.g(c7639sQ, mp3, interfaceC3170bi1C4);
                        C6986pz0 c6986pz0M = AbstractC6726p03.M();
                        C4506gi c4506gi3 = C4506gi.a;
                        c4506gi3.a();
                        interfaceC6123mk6 = interfaceC6123mk7;
                        obj3 = obj7;
                        AbstractC3760dw0.a(c6986pz0M, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f7));
                        String strJ = AbstractC5952m63.j(R.string.shell_chat_history, new Object[]{String.valueOf(((List) interfaceC6123mk1F2.getValue()).size())}, c7639sQ);
                        ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi3.a();
                        DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(true);
                    } else {
                        interfaceC6123mk6 = interfaceC6123mk9;
                        obj3 = obj6;
                    }
                    c7639sQ.r(r15);
                    interfaceC6123mk2 = interfaceC6123mk6;
                    f3 = Float.MAX_VALUE;
                    z = true;
                } else {
                    obj2 = obj;
                    i3 = 14;
                    i4 = 6;
                    c7639sQ.b0(1625301733);
                    String strJ2 = AbstractC5952m63.j(R.string.shell_chat_old_chat, new Object[]{C2772aE.g(((C5244jU) interfaceC6123mk8.getValue()).a)}, c7639sQ);
                    interfaceC6123mk2 = interfaceC6123mk9;
                    ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
                    InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                    c7639sQ.b0(1022274392);
                    objQ = c7639sQ.Q();
                    if (objQ == obj2) {
                        objQ = new MB(interfaceC6123mk8, 11);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1E3 = a.e(interfaceC3170bi1A4, false, null, null, (InterfaceC0035Ai0) objQ, 7);
                    float f10 = AbstractC7156qc1.c;
                    f2 = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N3 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E3, f10, f2);
                    c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                    i5 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
                    if (interfaceC5041ii instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp5, c3118bX1B2);
                    Ve3.g(c7639sQ, mp6, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp7);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                    C6986pz0 c6986pz0V = AbstractC6726p03.v();
                    c4506gi.a();
                    obj3 = obj2;
                    f3 = Float.MAX_VALUE;
                    AbstractC3760dw0.a(c6986pz0V, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
                    String strI3 = AbstractC5952m63.i(R.string.shell_common_close, c7639sQ);
                    ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 0, 0, 65530);
                    z = true;
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                }
                c7639sQ.r(z);
                c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                Integer numValueOf = Integer.valueOf(r43.size());
                C5244jU c5244jU = (C5244jU) interfaceC6123mk8.getValue();
                Boolean bool = (Boolean) interfaceC6123mk1F5.getValue();
                bool.getClass();
                A03.g(numValueOf, c5244jU, bool, new C4110fE(r43, c9224yK0A, interfaceC6123mk1F5, interfaceC6123mk8, null), c7639sQ);
                c5O = W83.o(c7639sQ);
                interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                obj4 = obj3;
                i6 = i3;
                context2 = context;
                interfaceC6123mk3 = interfaceC6123mk1;
                i7 = i4;
                Zg3.a(interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, f3), true)), c9224yK0A, null, false, null, null, null, false, new C4646hE(r43, j, interfaceC6123mk1F5, interfaceC6123mk8, c5O), c7639sQ, 0, 252);
                if (((C5244jU) interfaceC6123mk8.getValue()) == null) {
                    ?? r10 = c7639sQ;
                    r10.b0(-5668211);
                    j3 = j;
                    a(j3, r10, i11 & 14);
                    List list3 = AbstractC2670Zr0.a;
                    if (AbstractC6647oh3.g()) {
                        f5 = 8;
                    } else {
                        f5 = 34;
                    }
                    AbstractC4857i13.a(r10, d.f(c2527Yh1, f5));
                    r10.r(false);
                    r9 = r10;
                } else {
                    j3 = j;
                    ?? r11 = c7639sQ;
                    r11.b0(-5493123);
                    List list4 = AbstractC2670Zr0.a;
                    if (AbstractC6647oh3.g()) {
                        f4 = 8;
                    } else {
                        f4 = 34;
                    }
                    AbstractC4857i13.a(r11, d.f(c2527Yh1, f4));
                    r11.r(false);
                    r9 = r11;
                }
                r9.r(true);
                r9.b0(1569782814);
                if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                    r9.b0(1569784384);
                    objQ3 = c7639sQ.Q();
                    if (objQ3 == obj4) {
                        objQ3 = new MB(interfaceC6123mk3, 12);
                        r9.l0(objQ3);
                    }
                    r9.r(false);
                    Q93.a((InterfaceC0035Ai0) objQ3, ZF2.m(2136124164, r9, new Z6((C3639dU) wu, interfaceC6123mk3, interfaceC6123mk8, context2, 3)), null, ZF2.m(-2040401658, r9, new C7808t3(interfaceC6123mk3, i7)), null, AbstractC4150fO.d, AbstractC4150fO.e, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                }
                r9.r(false);
                if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    r9.b0(1569808959);
                    objQ2 = c7639sQ.Q();
                    if (objQ2 == obj4) {
                        interfaceC6123mk4 = interfaceC6123mk2;
                        objQ2 = new MB(interfaceC6123mk4, i6);
                        r9.l0(objQ2);
                    } else {
                        interfaceC6123mk4 = interfaceC6123mk2;
                    }
                    r9.r(false);
                    C4506gi.a.a();
                    AbstractC1383Nh1.a((InterfaceC0035Ai0) objQ2, null, null, 0.0f, null, C4506gi.c().h, 0L, 0.0f, 0L, null, null, null, ZF2.m(-78450328, r9, new C8880x3(interfaceC6123mk1F2, interfaceC6123mk8, interfaceC6123mk4, c2772aE, 7)), c7639sQ, 6, 384, 4062);
                }
            }
            AbstractC6494o8.n(i12, c7639sQ, i12, mp7);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C5);
            f = 6;
            InterfaceC3170bi1 interfaceC3170bi1O3 = androidx.compose.foundation.layout.a.o(d.d(c2527Yh1, 1.0f), 0.0f, f, 1);
            c1309Mp = C8289uq0.Y;
            ki3 = AbstractC8255ui.a;
            interfaceC6123mk1 = interfaceC6123mk10;
            r43 = arrayList;
            c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            i2 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O3);
            if (interfaceC5041ii instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp5, c3118bX1B);
            Ve3.g(c7639sQ, mp6, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp7);
            } else {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp7);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            if (((C5244jU) interfaceC6123mk8.getValue()) == null) {
                c7639sQ.b0(1622690758);
                c7639sQ.b0(1022174408);
                if (z4) {
                    InterfaceC3170bi1 interfaceC3170bi1A5 = AbstractC7183qh3.a(d.l(c2527Yh1, f), RW1.a);
                    C4506gi.a.a();
                    z2 = false;
                    AbstractC1837Rr.a(a.b(interfaceC3170bi1A5, C4506gi.c().n, AbstractC5416k63.a), c7639sQ, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.b));
                } else {
                    z2 = false;
                }
                c7639sQ.r(z2);
                if (z4) {
                    i8 = R.string.shell_chat_live;
                } else {
                    i8 = R.string.shell_chat_title;
                }
                String strI4 = AbstractC5952m63.i(i8, c7639sQ);
                ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                if (z4) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().p;
                } else {
                    C4506gi.a.a();
                    j2 = C4506gi.c().q;
                }
                i4 = 6;
                i3 = 14;
                obj5 = obj;
                DA2.b(strI4, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, c7639sQ, 0, 0, 65530);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
                c7639sQ.b0(1022201031);
                if (!((List) interfaceC6123mk1F2.getValue()).isEmpty()) {
                    InterfaceC3170bi1 interfaceC3170bi1A6 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                    c7639sQ.b0(1022208957);
                    objQ4 = c7639sQ.Q();
                    if (objQ4 == obj5) {
                        interfaceC6123mk5 = interfaceC6123mk1;
                        objQ4 = new MB(interfaceC6123mk5, 9);
                        c7639sQ.l0(objQ4);
                    } else {
                        interfaceC6123mk5 = interfaceC6123mk1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1E4 = a.e(interfaceC3170bi1A6, false, null, null, (InterfaceC0035Ai0) objQ4, 7);
                    float f11 = AbstractC7156qc1.c;
                    f6 = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N4 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E4, f11, f6);
                    c3118bX1B3 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                    i9 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N4);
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
                    Ve3.g(c7639sQ, mp5, c3118bX1B3);
                    Ve3.g(c7639sQ, mp6, ab1N3);
                    if (c7639sQ.O) {
                        mp2 = mp7;
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp2);
                    } else {
                        mp2 = mp7;
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp2);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                    C6986pz0 c6986pz0B2 = AbstractC6726p03.B();
                    C4506gi c4506gi4 = C4506gi.a;
                    c4506gi4.a();
                    c1309Mp2 = c1309Mp;
                    interfaceC6123mk1 = interfaceC6123mk5;
                    mp3 = mp;
                    obj6 = obj5;
                    mp4 = mp6;
                    AbstractC3760dw0.a(c6986pz0B2, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f6));
                    String strI5 = AbstractC5952m63.i(R.string.shell_chat_clear, c7639sQ);
                    ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi4.a();
                    DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B6, c7639sQ, 0, 0, 65530);
                    z3 = true;
                    c7639sQ.r(true);
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A7 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                    c7639sQ.b0(1022208957);
                    objQ4 = c7639sQ.Q();
                    if (objQ4 == obj5) {
                        interfaceC6123mk5 = interfaceC6123mk1;
                        objQ4 = new MB(interfaceC6123mk5, 9);
                        c7639sQ.l0(objQ4);
                    } else {
                        interfaceC6123mk5 = interfaceC6123mk1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1E5 = a.e(interfaceC3170bi1A7, false, null, null, (InterfaceC0035Ai0) objQ4, 7);
                    float f12 = AbstractC7156qc1.c;
                    f6 = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N5 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E5, f12, f6);
                    c3118bX1B3 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                    i9 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N5);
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
                    Ve3.g(c7639sQ, mp5, c3118bX1B3);
                    Ve3.g(c7639sQ, mp6, ab1N3);
                    if (c7639sQ.O) {
                        mp2 = mp7;
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp2);
                    } else {
                        mp2 = mp7;
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp2);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                    C6986pz0 c6986pz0B3 = AbstractC6726p03.B();
                    C4506gi c4506gi5 = C4506gi.a;
                    c4506gi5.a();
                    c1309Mp2 = c1309Mp;
                    interfaceC6123mk1 = interfaceC6123mk5;
                    mp3 = mp;
                    obj6 = obj5;
                    mp4 = mp6;
                    AbstractC3760dw0.a(c6986pz0B3, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f6));
                    String strI6 = AbstractC5952m63.i(R.string.shell_chat_clear, c7639sQ);
                    ZA2 za2B7 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi5.a();
                    DA2.b(strI6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B7, c7639sQ, 0, 0, 65530);
                    z3 = true;
                    c7639sQ.r(true);
                }
                c7639sQ.r(false);
                if (((List) interfaceC6123mk1F2.getValue()).isEmpty() ^ z3) {
                    InterfaceC3170bi1 interfaceC3170bi1A8 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                    c7639sQ.b0(1022236476);
                    objQ5 = c7639sQ.Q();
                    obj7 = obj6;
                    if (objQ5 == obj7) {
                        interfaceC6123mk7 = interfaceC6123mk9;
                        objQ5 = new MB(interfaceC6123mk7, 10);
                        c7639sQ.l0(objQ5);
                    } else {
                        interfaceC6123mk7 = interfaceC6123mk9;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1E6 = a.e(interfaceC3170bi1A8, false, null, null, (InterfaceC0035Ai0) objQ5, 7);
                    float f13 = AbstractC7156qc1.c;
                    f7 = AbstractC7156qc1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N6 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E6, f13, f7);
                    c3118bX1B4 = AbstractC2850aX1.b(ki3, c1309Mp2, c7639sQ, 48);
                    i10 = c7639sQ.P;
                    ab1N4 = c7639sQ.n();
                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N6);
                    if (interfaceC5041ii instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp5, c3118bX1B4);
                    Ve3.g(c7639sQ, mp4, ab1N4);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp2);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp2);
                    }
                    Ve3.g(c7639sQ, mp3, interfaceC3170bi1C4);
                    C6986pz0 c6986pz0M2 = AbstractC6726p03.M();
                    C4506gi c4506gi6 = C4506gi.a;
                    c4506gi6.a();
                    interfaceC6123mk6 = interfaceC6123mk7;
                    obj3 = obj7;
                    AbstractC3760dw0.a(c6986pz0M2, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f7));
                    String strJ3 = AbstractC5952m63.j(R.string.shell_chat_history, new Object[]{String.valueOf(((List) interfaceC6123mk1F2.getValue()).size())}, c7639sQ);
                    ZA2 za2B8 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi6.a();
                    DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B8, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                } else {
                    interfaceC6123mk6 = interfaceC6123mk9;
                    obj3 = obj6;
                }
                c7639sQ.r(r15);
                interfaceC6123mk2 = interfaceC6123mk6;
                f3 = Float.MAX_VALUE;
                z = true;
            } else {
                obj2 = obj;
                i3 = 14;
                i4 = 6;
                c7639sQ.b0(1625301733);
                String strJ4 = AbstractC5952m63.j(R.string.shell_chat_old_chat, new Object[]{C2772aE.g(((C5244jU) interfaceC6123mk8.getValue()).a)}, c7639sQ);
                interfaceC6123mk2 = interfaceC6123mk9;
                ZA2 za2B9 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(strJ4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B9, c7639sQ, 0, 0, 65530);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
                InterfaceC3170bi1 interfaceC3170bi1A9 = AbstractC7183qh3.a(c2527Yh1, RW1.a);
                c7639sQ.b0(1022274392);
                objQ = c7639sQ.Q();
                if (objQ == obj2) {
                    objQ = new MB(interfaceC6123mk8, 11);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E7 = a.e(interfaceC3170bi1A9, false, null, null, (InterfaceC0035Ai0) objQ, 7);
                float f14 = AbstractC7156qc1.c;
                f2 = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N7 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E7, f14, f2);
                c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                i5 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N7);
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp5, c3118bX1B2);
                Ve3.g(c7639sQ, mp6, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp7);
                } else {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp7);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                C6986pz0 c6986pz0V2 = AbstractC6726p03.v();
                c4506gi.a();
                obj3 = obj2;
                f3 = Float.MAX_VALUE;
                AbstractC3760dw0.a(c6986pz0V2, null, d.l(c2527Yh1, 15), C4506gi.c().q, c7639sQ, 432, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
                String strI7 = AbstractC5952m63.i(R.string.shell_common_close, c7639sQ);
                ZA2 za2B10 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strI7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B10, c7639sQ, 0, 0, 65530);
                z = true;
                c7639sQ.r(true);
                c7639sQ.r(false);
            }
            c7639sQ.r(z);
            c9224yK0A = AbstractC9492zK0.a(c7639sQ);
            Integer numValueOf2 = Integer.valueOf(r43.size());
            C5244jU c5244jU2 = (C5244jU) interfaceC6123mk8.getValue();
            Boolean bool2 = (Boolean) interfaceC6123mk1F5.getValue();
            bool2.getClass();
            A03.g(numValueOf2, c5244jU2, bool2, new C4110fE(r43, c9224yK0A, interfaceC6123mk1F5, interfaceC6123mk8, null), c7639sQ);
            c5O = W83.o(c7639sQ);
            interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            obj4 = obj3;
            i6 = i3;
            context2 = context;
            interfaceC6123mk3 = interfaceC6123mk1;
            i7 = i4;
            Zg3.a(interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, f3), true)), c9224yK0A, null, false, null, null, null, false, new C4646hE(r43, j, interfaceC6123mk1F5, interfaceC6123mk8, c5O), c7639sQ, 0, 252);
            if (((C5244jU) interfaceC6123mk8.getValue()) == null) {
                ?? r12 = c7639sQ;
                r12.b0(-5668211);
                j3 = j;
                a(j3, r12, i11 & 14);
                List list5 = AbstractC2670Zr0.a;
                if (AbstractC6647oh3.g()) {
                    f5 = 8;
                } else {
                    f5 = 34;
                }
                AbstractC4857i13.a(r12, d.f(c2527Yh1, f5));
                r12.r(false);
                r9 = r12;
            } else {
                j3 = j;
                ?? r13 = c7639sQ;
                r13.b0(-5493123);
                List list6 = AbstractC2670Zr0.a;
                if (AbstractC6647oh3.g()) {
                    f4 = 8;
                } else {
                    f4 = 34;
                }
                AbstractC4857i13.a(r13, d.f(c2527Yh1, f4));
                r13.r(false);
                r9 = r13;
            }
            r9.r(true);
            r9.b0(1569782814);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                r9.b0(1569784384);
                objQ3 = c7639sQ.Q();
                if (objQ3 == obj4) {
                    objQ3 = new MB(interfaceC6123mk3, 12);
                    r9.l0(objQ3);
                }
                r9.r(false);
                Q93.a((InterfaceC0035Ai0) objQ3, ZF2.m(2136124164, r9, new Z6((C3639dU) wu, interfaceC6123mk3, interfaceC6123mk8, context2, 3)), null, ZF2.m(-2040401658, r9, new C7808t3(interfaceC6123mk3, i7)), null, AbstractC4150fO.d, AbstractC4150fO.e, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
            r9.r(false);
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                r9.b0(1569808959);
                objQ2 = c7639sQ.Q();
                if (objQ2 == obj4) {
                    interfaceC6123mk4 = interfaceC6123mk2;
                    objQ2 = new MB(interfaceC6123mk4, i6);
                    r9.l0(objQ2);
                } else {
                    interfaceC6123mk4 = interfaceC6123mk2;
                }
                r9.r(false);
                C4506gi.a.a();
                AbstractC1383Nh1.a((InterfaceC0035Ai0) objQ2, null, null, 0.0f, null, C4506gi.c().h, 0L, 0.0f, 0L, null, null, null, ZF2.m(-78450328, r9, new C8880x3(interfaceC6123mk1F2, interfaceC6123mk8, interfaceC6123mk4, c2772aE, 7)), c7639sQ, 6, 384, 4062);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WD(j3, i, 3);
        }
    }

    public static final void c(C5706lB1 c5706lB1, long j, C1833Rq c1833Rq, C1833Rq c1833Rq2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(472895769);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5706lB1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c1833Rq) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c1833Rq2) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), RW1.b(18));
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j2 = C4506gi.c().i;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, j2, gd0);
            float f = AbstractC7156qc1.c;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(interfaceC3170bi1B, f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            int i4 = i2;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            String strJ = AbstractC5952m63.j(R.string.shell_chat_reply_target, new Object[]{c5706lB1.a, c5706lB1.b}, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ, 0, 3072, 57338);
            float f2 = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            String strJ2 = AbstractC5952m63.j(R.string.shell_chat_meaning, new Object[]{c5706lB1.e}, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(strJ2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(c5706lB1.d, null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 4, 0, null, za2B2, c7639sQ, 0, 3072, 57338);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            String strI = AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ);
            ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            long j3 = C4506gi.c().q;
            InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(c2527Yh1, RW1.a());
            c7639sQ.b0(-213604709);
            boolean z2 = (i4 & 7168) == 2048;
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (z2 || objQ == c6536oI) {
                objQ = new K4(2, c1833Rq2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            DA2.b(strI, androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1A2, false, null, null, (InterfaceC0035Ai0) objQ, 7), AbstractC7156qc1.d, f2), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65528);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
            String strI2 = AbstractC5952m63.i(R.string.shell_common_send, c7639sQ);
            ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            long j4 = C4506gi.c().f;
            C1794Rg0 c1794Rg0 = C1794Rg0.U;
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a()), j, gd0);
            c7639sQ.b0(-213587943);
            boolean z3 = (i4 & 896) == 256;
            Object objQ2 = c7639sQ.Q();
            if (z3 || objQ2 == c6536oI) {
                objQ2 = new K4(3, c1833Rq);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            DA2.b(strI2, androidx.compose.foundation.layout.a.n(a.e(interfaceC3170bi1B2, false, null, null, (InterfaceC0035Ai0) objQ2, 7), AbstractC7156qc1.e, f2), j4, 0L, null, c1794Rg0, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 196608, 0, 65496);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5448kE(c5706lB1, j, c1833Rq, c1833Rq2, i, 0);
        }
    }

    public static final int d(FR0 fr0, C4012es0 c4012es0) {
        FR0 fr0E0 = fr0.E0();
        if (fr0E0 == null) {
            Cf3.d("Child of " + fr0 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (fr0.I0().c().containsKey(c4012es0)) {
            Integer num = (Integer) fr0.I0().c().get(c4012es0);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iC0 = fr0E0.c0(c4012es0);
        if (iC0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        fr0E0.U = true;
        fr0.V = true;
        fr0.M0();
        fr0E0.U = false;
        fr0.V = false;
        return iC0 + ((int) (c4012es0 instanceof C4012es0 ? fr0E0.K0() & 4294967295L : fr0E0.K0() >> 32));
    }

    public static final InterfaceC3170bi1 e(InterfaceC3170bi1 interfaceC3170bi1, float f) {
        return f == 0.0f ? interfaceC3170bi1 : androidx.compose.ui.graphics.a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, f, null, false, 130815);
    }

    public static final JSONObject f(String str, MX2 mx2) throws JSONException {
        String strE;
        String strA = mx2.a();
        if (strA == null || (strE = AbstractC6079mb1.e("\"", strA, "\"")) == null) {
            strE = AbstractC6079mb1.e("'", str, "'");
        }
        if (mx2 instanceof LX2) {
            int i = YX2.a[0];
            if (i != 1) {
                return i != 2 ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe ", strE, " chala diya — chal raha hai."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe ", strE, " laga diya, par pehle ek ad chal raha hai jo skip nahi hota — khatam hote hi shuru ho jayega."), true);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ad skip karke YouTube pe ", strE, " chala diya — chal raha hai."), true);
        }
        if (mx2 instanceof JX2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe ", strE, " khol diya — pehle ek ad chal raha hai. Skip ka button aate hi main khud skip kar dungi, phir video chalega. 'Chal raha hai' abhi mat bolna."), true);
        }
        if (!(mx2 instanceof KX2)) {
            throw new C6288nN();
        }
        KX2 kx2 = (KX2) mx2;
        if (!AbstractC2894ag3.b(kx2.b, Boolean.FALSE)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe ", strE, " khol diya, par awaaz shuru hoti confirm NAHI hui — chala hua mat bolna. User se kaho screen dekh le, ya play dabaa de."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "error");
            return jSONObjectR;
        }
        List list = AbstractC8280uo.a;
        String strA2 = AbstractC8280uo.a(kx2.c);
        String strJ = AbstractC1258Mc0.j("YouTube pe ", strE, " kholne ko bola, par YouTube screen pe aaya hi nahi (Android ne background se kholne nahi diya, ya phone lock hai) — gaana chala NAHI, 'chal raha hai' mat bolna. ", strA2.length() == 0 ? "User se kaho phone unlock karke dobara bolein." : AbstractC5868ln2.s0(strA2).toString());
        String str2 = strA2.length() == 0 ? "blocked_by_os" : "needs_permission";
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", strJ, false);
        if (!AbstractC8011tn2.o(str2)) {
            jSONObjectR2.put("_reason", str2);
        }
        return jSONObjectR2;
    }
}
