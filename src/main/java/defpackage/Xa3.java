package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Xa3 implements C22 {
    /* JADX WARN: Code duplicated, block: B:30:0x0173  */
    /* JADX WARN: Code duplicated, block: B:32:0x017f  */
    /* JADX WARN: Code duplicated, block: B:35:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:37:0x01de  */
    /* JADX WARN: Code duplicated, block: B:39:0x0247  */
    /* JADX WARN: Code duplicated, block: B:42:0x0253  */
    /* JADX WARN: Code duplicated, block: B:45:0x025f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0269  */
    /* JADX WARN: Code duplicated, block: B:51:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x0324  */
    /* JADX WARN: Code duplicated, block: B:55:0x0350  */
    /* JADX WARN: Code duplicated, block: B:57:0x0357  */
    /* JADX WARN: Code duplicated, block: B:59:0x035f  */
    /* JADX WARN: Code duplicated, block: B:62:0x036f  */
    /* JADX WARN: Code duplicated, block: B:64:0x037d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0396  */
    /* JADX WARN: Code duplicated, block: B:72:0x03c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x0403  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void a(C9185yA1 c9185yA1, long j, C2397Xb c2397Xb, TW0 tw0, C7639sQ c7639sQ, int i) {
        String strJ;
        boolean z;
        int i2;
        int i3;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        boolean z4;
        String str;
        C2527Yh1 c2527Yh1;
        boolean z5;
        C3118bX1 c3118bX1B;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        BO1 bo1V;
        List list;
        c7639sQ.d0(-2051710041);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        float f = 12;
        InterfaceC3170bi1 interfaceC3170bi1M = a.m(C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1D, RW1.b(f)), f);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i5 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, mmA);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N2);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        c7639sQ.b0(-868048091);
        String strI = c9185yA1.b;
        if (AbstractC8011tn2.o(strI)) {
            strI = AbstractC5952m63.i(R.string.toolsui_pcwork_job_untitled, c7639sQ);
        }
        c7639sQ.r(false);
        c4506gi.a();
        DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 3, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 3072, 57338);
        float f2 = 4;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
        String strValueOf = String.valueOf(AbstractC9316yf3.c((j - c9185yA1.f) / 60000, 0L));
        IA1 ia1 = c9185yA1.c;
        switch (ia1) {
            case Q:
                c7639sQ.b0(-868037036);
                strJ = AbstractC5952m63.j(R.string.toolsui_pcwork_job_running, new Object[]{String.valueOf(c9185yA1.d), strValueOf}, c7639sQ);
                c7639sQ.r(false);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ2 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0 || j - j3 <= 300000) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ3 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP0 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP0, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh3 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R0 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI2, c2397Xb, null, c6986pz0R0, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2 || z4) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            case R:
                z = false;
                i2 = -868033383;
                i3 = R.string.toolsui_pcwork_job_stopping;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ4 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ5 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP1 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP1, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh4 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh4, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh4);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R1 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI3, c2397Xb, null, c6986pz0R1, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                } else {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            case S:
                z = false;
                i2 = -868030699;
                i3 = R.string.toolsui_pcwork_job_done;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ6 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ7 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP2 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh5 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh5, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh5);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R2 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI4, c2397Xb, null, c6986pz0R2, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                } else {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            case T:
                z = false;
                i2 = -868028073;
                i3 = R.string.toolsui_pcwork_job_failed;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ8 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ9 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP3 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh6 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh6, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh6);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R3 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI5, c2397Xb, null, c6986pz0R3, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                } else {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            case U:
                z = false;
                i2 = -868025352;
                i3 = R.string.toolsui_pcwork_job_stopped;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ10 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ10, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ11 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ11, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP4 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh7 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh7, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh7);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI6 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R4 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI6, c2397Xb, null, c6986pz0R4, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                } else {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            case V:
                z = false;
                i2 = -868022699;
                i3 = R.string.toolsui_pcwork_job_gone;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ12 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ12, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ13 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ13, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP5 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh8 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh8, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh8);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI7 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R5 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI7, c2397Xb, null, c6986pz0R5, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                } else {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            case W:
                z = false;
                i2 = -868019974;
                i3 = R.string.toolsui_pcwork_job_dismissed;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (ia1 == IA1.T) {
                    c4506gi.a();
                    j2 = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j2 = C4506gi.c().q;
                }
                DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-868012678);
                z2 = ia1.P;
                if (z2) {
                    list = c9185yA1.e;
                    if (!list.isEmpty()) {
                        String strJ14 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_last, new Object[]{AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(list)), ", ", null, null, null, 62)}, c7639sQ);
                        c4506gi.a();
                        DA2.b(strJ14, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                }
                z3 = false;
                c7639sQ.r(false);
                j3 = c9185yA1.g;
                if (z2 != 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(-868002346);
                if (z4) {
                    String strJ15 = AbstractC5952m63.j(R.string.toolsui_pcwork_job_quiet, new Object[]{String.valueOf((j - j3) / 60000)}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ15, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    z3 = false;
                }
                c7639sQ.r(z3);
                c7639sQ.b0(-867995388);
                str = c9185yA1.i;
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    String strP6 = AbstractC5868ln2.p0(400, str);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh2;
                    DA2.b(strP6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 6, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3072, 57338);
                    z5 = false;
                } else {
                    c2527Yh1 = c2527Yh2;
                    z5 = z3;
                }
                c7639sQ.r(z5);
                C2527Yh1 c2527Yh9 = c2527Yh1;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh9, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh9);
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
                Ve3.g(c7639sQ, mp, c3118bX1B);
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1940673966);
                if (ia1 == IA1.Q) {
                    String strI8 = AbstractC5952m63.i(R.string.toolsui_pcwork_job_stop, c7639sQ);
                    C6986pz0 c6986pz0R6 = AbstractC6726p03.r0();
                    c4506gi.a();
                    AbstractC3248c11.c(strI8, c2397Xb, null, c6986pz0R6, false, C4506gi.c().o, c7639sQ, (i >> 3) & 112, 20);
                }
                c7639sQ.r(z5);
                c7639sQ.b0(-1940660167);
                if (z2) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                } else {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), tw0, null, null, false, 0L, c7639sQ, (i >> 6) & 112, 60);
                }
                c7639sQ.r(z5);
                c7639sQ.r(true);
                c7639sQ.r(true);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5448kE(c9185yA1, j, c2397Xb, tw0, i, 4);
                    return;
                }
                return;
            default:
                throw AbstractC3708dj.f(-868191035, c7639sQ, false);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-770095679);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1870379280);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C5434kA1.s.x(context);
                c7639sQ.l0(objQ);
            }
            C5434kA1 c5434kA1 = (C5434kA1) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(c5434kA1.j, c7639sQ);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ2).O;
            A03.e(c7639sQ, new MA1(c5434kA1, null), UG2.a);
            C3639dU c3639dU = (C3639dU) wu;
            BU0 bu0G = AbstractC7837t83.g(new I2(2), new C7081qK0(c3639dU, context, c5434kA1, 21), c7639sQ, 8);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            String strD = PU1.d(c2527Yh1, 24, c7639sQ, R.string.toolsui_pcwork_files_title, c7639sQ);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strD, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            String strI = AbstractC5952m63.i(R.string.toolsui_pcwork_files_hint, c7639sQ);
            c4506gi.a();
            DA2.b(strI, a.q(c2527Yh1, 0.0f, 4, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 48, 0, 65016);
            AbstractC3248c11.c(PU1.d(c2527Yh1, 10, c7639sQ, R.string.toolsui_pcwork_send_file, c7639sQ), new C8518vh(bu0G, 14), d.d(c2527Yh1, 1.0f), AbstractC6726p03.m0(), false, 0L, c7639sQ, 384, 48);
            for (KA1 ka1 : AbstractC6552oM.l0((List) interfaceC6123mk1B.getValue(), 10)) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                e(ka1, c5434kA1, new OA1(c3639dU, c5434kA1, ka1, 0), new OA1(c3639dU, c5434kA1, ka1, 1), new OA1(c3639dU, c5434kA1, ka1, 2), new OA1(c3639dU, c5434kA1, ka1, 3), c7639sQ, 64);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 8);
        }
    }

    public static final void c(NR1 nr1, C7639sQ c7639sQ, int i) {
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(1612001912);
        Context context = (Context) c7639sQ2.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ2.b0(403971928);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = HA1.i.j(context);
            c7639sQ2.l0(objQ);
        }
        HA1 ha1 = (HA1) objQ;
        boolean z = false;
        c7639sQ2.r(false);
        InterfaceC6123mk1 interfaceC6123mk1B = T03.b(ha1.g, c7639sQ2);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ2);
        }
        WU wu = ((DQ) objQ2).O;
        c7639sQ2.b0(403976466);
        Object objQ3 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ3 == c6536oI) {
            objQ3 = T03.h("", h53);
            c7639sQ2.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
        Object objI = AbstractC9355yo2.i(403980242, c7639sQ2, false);
        if (objI == c6536oI) {
            objI = T03.h(0L, h53);
            c7639sQ2.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        c7639sQ2.r(false);
        A03.e(c7639sQ2, new UA1(ha1, interfaceC6123mk2, null), UG2.a);
        if (((List) interfaceC6123mk1B.getValue()).isEmpty()) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new VA1(nr1, i, 0);
                return;
            }
            return;
        }
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        String strD = PU1.d(c2527Yh1, 24, c7639sQ2, R.string.toolsui_pcwork_jobs_title, c7639sQ2);
        C4506gi.a.a();
        DA2.b(strD, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
        float f = 8;
        long jMax = Math.max(((Number) AbstractC6494o8.i(c2527Yh1, f, c7639sQ2, interfaceC6123mk2)).longValue(), System.currentTimeMillis());
        c7639sQ2.b0(403995020);
        for (C9185yA1 c9185yA1 : AbstractC6552oM.l0((List) interfaceC6123mk1B.getValue(), 8)) {
            C3639dU c3639dU = (C3639dU) wu;
            HA1 ha2 = ha1;
            C7639sQ c7639sQ3 = c7639sQ2;
            a(c9185yA1, jMax, new C2397Xb(c3639dU, nr1, c9185yA1, context, interfaceC6123mk1, 17), new TW0(c3639dU, ha2, c9185yA1, 14), c7639sQ, 8);
            AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
            c7639sQ2 = c7639sQ3;
            ha1 = ha2;
            context = context;
            z = false;
        }
        c7639sQ2.r(z);
        if (!AbstractC8011tn2.o((String) interfaceC6123mk1.getValue())) {
            String str = (String) interfaceC6123mk1.getValue();
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new VA1(nr1, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0449  */
    /* JADX WARN: Code duplicated, block: B:104:0x0455  */
    /* JADX WARN: Code duplicated, block: B:109:0x048a  */
    /* JADX WARN: Code duplicated, block: B:112:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:114:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x024d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0259  */
    /* JADX WARN: Code duplicated, block: B:53:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x030a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0311  */
    /* JADX WARN: Code duplicated, block: B:62:0x0327  */
    /* JADX WARN: Code duplicated, block: B:64:0x032d  */
    /* JADX WARN: Code duplicated, block: B:70:0x033a  */
    /* JADX WARN: Code duplicated, block: B:72:0x033e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0393  */
    /* JADX WARN: Code duplicated, block: B:78:0x039a  */
    /* JADX WARN: Code duplicated, block: B:80:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:85:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:90:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:93:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0423  */
    public static final void e(KA1 ka1, C5434kA1 c5434kA1, OA1 oa1, OA1 oa2, OA1 oa3, OA1 oa4, C7639sQ c7639sQ, int i) {
        boolean z;
        int i2;
        int i3;
        String strJ;
        long j;
        String str;
        C2527Yh1 c2527Yh1;
        boolean z2;
        Object objQ;
        C3118bX1 c3118bX1B;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        boolean z3;
        BO1 bo1V;
        c7639sQ.d0(-1107268833);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        float f = 12;
        InterfaceC3170bi1 interfaceC3170bi1M = a.m(C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1D, RW1.b(f)), f);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i5 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z4) {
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
        Ve3.g(c7639sQ, mp2, ab1N2);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        String str2 = ka1.l;
        if (AbstractC8011tn2.o(str2)) {
            str2 = ka1.c;
        }
        long j2 = ka1.d;
        String strJ2 = AbstractC5952m63.j(ka1.b == 1 ? R.string.toolsui_pcwork_to_pc : R.string.toolsui_pcwork_from_pc, new Object[]{((Object) str2) + " (" + (j2 >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j2 / 1048576.0d)}, 1)) : AbstractC1329Mu.f(Math.max(1L, j2 / ((long) 1024)), " KB")) + ")"}, c7639sQ);
        c4506gi.a();
        DA2.b(strJ2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 3072, 57338);
        String strE = AbstractC0094Ax.e(ka1.b(), "%");
        int i6 = ka1.h;
        int iC = AbstractC0094Ax.C(i6);
        String str3 = ka1.m;
        EnumC0323Dc0 enumC0323Dc0 = ka1.j;
        switch (iC) {
            case 0:
                z = false;
                i2 = -1433280196;
                i3 = R.string.toolsui_pcwork_stage_preparing;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ3 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2 || i6 == 7) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    z2 = (((i & 14) ^ 6) <= 4 && c7639sQ.g(ka1)) || (i & 6) == 4;
                    objQ = c7639sQ.Q();
                    if (z2 || objQ == C6300nQ.a) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j3 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D2, j3, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9 || enumC0323Dc0 == null) {
                    z3 = true;
                } else {
                    z3 = true;
                    if (enumC0323Dc0.P) {
                        AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_retry, c7639sQ), oa2, null, AbstractC6726p03.i0(), false, 0L, c7639sQ, (i >> 6) & 112, 52);
                    }
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8 && (AbstractC8011tn2.o(ka1.n) ^ z3)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 1:
                c7639sQ.b0(-1433277151);
                strJ = AbstractC5952m63.j(R.string.toolsui_pcwork_stage_uploading, new Object[]{strE}, c7639sQ);
                c7639sQ.r(false);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ4 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j4 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D3, j4, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j5 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D4, j5, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 2:
                z = false;
                i2 = -1433273989;
                i3 = R.string.toolsui_pcwork_stage_offering;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ5 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D5 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j6 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D5, j6, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D6 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j7 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D6, j7, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 3:
                z = false;
                i2 = -1433271046;
                i3 = R.string.toolsui_pcwork_stage_offered;
                strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ6 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D7 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j8 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D7, j8, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D8 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j9 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D8, j9, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 4:
                c7639sQ.b0(-1481602829);
                if (AbstractC8011tn2.o(str3)) {
                    str3 = ka1.l;
                }
                if (!AbstractC8011tn2.o(str3)) {
                    c7639sQ.b0(-1996440318);
                    strJ = AbstractC5952m63.j(R.string.toolsui_pcwork_stage_delivered_as, new Object[]{str3}, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    strJ = PU1.c(c7639sQ, -1996437637, R.string.toolsui_pcwork_stage_delivered, c7639sQ, false);
                }
                c7639sQ.r(false);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ7 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D9 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j10 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D9, j10, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D10 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j11 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D10, j11, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 5:
                strJ = PU1.c(c7639sQ, -1433259078, R.string.toolsui_pcwork_stage_waiting, c7639sQ, false);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ8 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D11 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j12 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D11, j12, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D12 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j13 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D12, j13, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 6:
                c7639sQ.b0(-1433256029);
                strJ = AbstractC5952m63.j(R.string.toolsui_pcwork_stage_downloading, new Object[]{strE}, c7639sQ);
                c7639sQ.r(false);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ9 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D13 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j14 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D13, j14, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D14 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j15 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D14, j15, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 7:
                c7639sQ.b0(-1433252895);
                strJ = AbstractC5952m63.j(R.string.toolsui_pcwork_stage_saved, new Object[]{str3}, c7639sQ);
                c7639sQ.r(false);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ10 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ10, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D15 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j16 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D15, j16, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D16 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j17 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D16, j17, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            case 8:
                c7639sQ.b0(-1433249768);
                strJ = AbstractC5952m63.j(R.string.toolsui_pcwork_stage_failed, new Object[]{c5434kA1.n(enumC0323Dc0)}, c7639sQ);
                c7639sQ.r(false);
                if (i6 == 9) {
                    c4506gi.a();
                    j = C4506gi.c().o;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().q;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.b0(-1433241588);
                str = ka1.o;
                if (!AbstractC8011tn2.o(str)) {
                    String strJ11 = AbstractC5952m63.j(R.string.toolsui_pcwork_note, new Object[]{str}, c7639sQ);
                    c4506gi.a();
                    DA2.b(strJ11, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1433235780);
                if (i6 != 2) {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D17 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j18 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D17, j18, C4506gi.c().j, c7639sQ, 48, 0);
                } else {
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                    c7639sQ.b0(-1433229703);
                    if (((i & 14) ^ 6) <= 4) {
                    }
                    objQ = c7639sQ.Q();
                    if (z2) {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new QA0(ka1, 23);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D18 = d.d(c2527Yh1, 1.0f);
                    c4506gi.a();
                    long j19 = C4506gi.c().k;
                    c4506gi.a();
                    IH.e((InterfaceC0035Ai0) objQ, interfaceC3170bi1D18, j19, C4506gi.c().j, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z4) {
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
                Ve3.g(c7639sQ, mp2, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c7639sQ.b0(-1996396011);
                if (AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ), oa1, null, null, false, 0L, c7639sQ, (i >> 3) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996390923);
                if (i6 == 6) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_download_now, c7639sQ), oa3, null, null, false, 0L, c7639sQ, (i >> 9) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996384806);
                if (i6 == 9) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996377076);
                if (i6 == 8) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_open, c7639sQ), new C5806la1(18, context, ka1), null, null, false, 0L, c7639sQ, 0, 60);
                }
                c7639sQ.r(false);
                c7639sQ.b0(-1996355434);
                if (!AbstractC7055qD2.b(i6)) {
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_pcwork_job_hide, c7639sQ), oa4, null, null, false, 0L, c7639sQ, (i >> 12) & 112, 60);
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.r(z3);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(ka1, c5434kA1, oa1, oa2, oa3, oa4, i, 8);
                    return;
                }
                return;
            default:
                throw AbstractC3708dj.f(-1433600411, c7639sQ, false);
        }
    }

    public static final JSONObject g(AbstractC9049xg abstractC9049xg, String str) throws JSONException {
        if (abstractC9049xg instanceof C7977tg) {
            return AbstractC0094Ax.r("success", "message", str.concat(" khul gaya — screen pe hai."), true);
        }
        if (abstractC9049xg instanceof C8781wg) {
            C8781wg c8781wg = (C8781wg) abstractC9049xg;
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", r(str, c8781wg.b, c8781wg.c), true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unverified");
            return jSONObjectR;
        }
        if (abstractC9049xg instanceof C8513vg) {
            List list = AbstractC8280uo.a;
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.g(str, " khul NAHI paya — do baar koshish ki, screen pe nahi aaya. User ko sach batao; 'khol diya' mat bolna. Phone lock ho to unlock karne ko kaho.", AbstractC8280uo.a(((C8513vg) abstractC9049xg).a)), false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "blocked_by_os");
            return jSONObjectR2;
        }
        if (!abstractC9049xg.equals(C8245ug.a)) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
        if (AbstractC8011tn2.o("blocked_by_os")) {
            return jSONObjectR3;
        }
        jSONObjectR3.put("_reason", "blocked_by_os");
        return jSONObjectR3;
    }

    public static final void j(long j) {
        if (!(!n(j))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
    }

    public static final long k(double d) {
        return p((float) d, 8589934592L);
    }

    public static final long l(double d) {
        return p((float) d, 4294967296L);
    }

    public static final long m(int i) {
        return p(i, 4294967296L);
    }

    public static final boolean n(long j) {
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        return (j & 1095216660480L) == 0;
    }

    public static final long p(float f, long j) {
        long jFloatToIntBits = j | (((long) Float.floatToIntBits(f)) & 4294967295L);
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        return jFloatToIntBits;
    }

    public static final String r(String str, Boolean bool, EnumC8012to enumC8012to) {
        String str2 = "";
        String str3 = AbstractC2894ag3.b(bool, Boolean.FALSE) ? " Is phone pe Maya ki 'Display over other apps' permission bhi band hai, isliye ho sakta hai phone ne background se app aane hi na diya ho." : "";
        int iOrdinal = enumC8012to.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2 && iOrdinal != 3) {
                throw new C6288nN();
            }
            str2 = " Ye Xiaomi/Redmi/POCO phone hai: wahan Maya ke liye 'Display pop-up windows while running in the background' bhi Allow honi chahiye (Settings > Apps > Manage apps > Maya > Other permissions).";
        }
        StringBuilder sbC = AbstractC2868ab2.c(str, " ko kholne ka command bhej diya, par screen dekh nahi sakti (Maya ki Accessibility band hai), isliye PATA NAHI ki ", str, " screen pe aaya ya nahi.", str3);
        AbstractC0707Gu0.p(sbC, " User ko 'khul gaya' ya 'khol diya' MAT bolo. Ek chhoti line me sach bolo - '", str, " kholne bheja hai, screen pe aaya kya?' - aur jawab suno. ", str);
        return NK.h(sbC, " dobara mat kholo jab tak user na bole ki nahi aaya. Agar nahi aaya to ek hi ilaaj batao: phone ki Settings > Accessibility me Maya ko on kar do, phir app seedha khulega aur Maya dekh bhi payegi.", str2);
    }

    @Override // defpackage.C22
    public int d(int i) {
        return q(i);
    }

    @Override // defpackage.C22
    public int f(int i) {
        return o(i);
    }

    @Override // defpackage.C22
    public int h(int i) {
        int iO = o(i);
        if (iO == -1 || o(iO) == -1) {
            return -1;
        }
        return iO;
    }

    @Override // defpackage.C22
    public int i(int i) {
        int iQ = q(i);
        if (iQ == -1 || q(iQ) == -1) {
            return -1;
        }
        return iQ;
    }

    public abstract int o(int i);

    public abstract int q(int i);
}
