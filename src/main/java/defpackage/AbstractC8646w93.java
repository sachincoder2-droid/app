package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.Base64;
import android.util.Xml;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: w93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8646w93 {
    public static volatile boolean a = true;

    /* JADX WARN: Code duplicated, block: B:101:0x0304  */
    /* JADX WARN: Code duplicated, block: B:103:0x0329  */
    /* JADX WARN: Code duplicated, block: B:105:0x0330  */
    /* JADX WARN: Code duplicated, block: B:106:0x0334  */
    /* JADX WARN: Code duplicated, block: B:111:0x0355  */
    /* JADX WARN: Code duplicated, block: B:115:0x036d  */
    /* JADX WARN: Code duplicated, block: B:126:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:129:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:131:0x0427  */
    /* JADX WARN: Code duplicated, block: B:133:0x042e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0432  */
    /* JADX WARN: Code duplicated, block: B:139:0x0453  */
    /* JADX WARN: Code duplicated, block: B:141:0x047c  */
    /* JADX WARN: Code duplicated, block: B:148:0x049d  */
    /* JADX WARN: Code duplicated, block: B:150:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:152:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:154:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:156:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:0: B:93:0x02dd->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:74:0x020a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0211  */
    /* JADX WARN: Code duplicated, block: B:77:0x0215  */
    /* JADX WARN: Code duplicated, block: B:82:0x0230  */
    /* JADX WARN: Code duplicated, block: B:85:0x0262  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f5 A[EDGE_INSN: B:98:0x02f5->B:99:0x02f7 BREAK  A[LOOP:0: B:93:0x02dd->B:162:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    public static final void a(long j, int i, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        b bVar;
        float f;
        MM mmA;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C3118bX1 c3118bX1B;
        int i5;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        ZA2 za2B;
        boolean z;
        ?? r13;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i6;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        C4643hD0 c4643hD0;
        MP mp2;
        Iterator it;
        Object next;
        C3118bX1 c3118bX1B2;
        int i7;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        C4643hD0 c4643hD1;
        MP mp3;
        Iterable iterable;
        Iterator it2;
        c7639sQ.d0(-377623068);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.f(j) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i3;
        if ((i8 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-2095330744);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-2095329145, c7639sQ, false);
            if (objI == obj) {
                objI = R03.d(0);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            c7639sQ.r(false);
            Integer numValueOf = Integer.valueOf(c8322uy1.h());
            c7639sQ.b0(-2095327198);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C2484Xw2(null, interfaceC6123mk2, c8322uy1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, numValueOf);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C0509Ew2.d, c7639sQ);
            A03.e(c7639sQ, new C2588Yw2(context, null), UG2.a);
            c7639sQ.b0(-2095317985);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                objQ3 = R03.d(AbstractC9316yf3.i(i, 1, 4));
                c7639sQ.l0(objQ3);
            }
            C8322uy1 c8322uy2 = (C8322uy1) objQ3;
            c7639sQ.r(false);
            C5911ly1 c5911ly1Q = AbstractC8051tx2.q(c7639sQ);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(fillElement, AbstractC8587vx2.a, AbstractC5416k63.a);
            c7639sQ.b0(-2095310483);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                objQ4 = AbstractC1329Mu.a(c7639sQ);
            }
            C1703Qj1 c1703Qj1 = (C1703Qj1) objQ4;
            Object objI2 = AbstractC9355yo2.i(-2095308593, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = new C1360Nb2(4, c8322uy1);
                c7639sQ.l0(objI2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = a.d(interfaceC3170bi1B, c1703Qj1, null, false, null, null, (InterfaceC0035Ai0) objI2, 28);
            C1413Np c1413Np = C8289uq0.O;
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            int i9 = c7639sQ.P;
            AB1 ab1N5 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD2 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            MP mp4 = C4962iQ.f;
            Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E2);
            MP mp5 = C4962iQ.e;
            Ve3.g(c7639sQ, mp5, ab1N5);
            MP mp6 = C4962iQ.g;
            if (c7639sQ.O) {
                interfaceC6123mk1 = interfaceC6123mk2;
            } else {
                interfaceC6123mk1 = interfaceC6123mk2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C5);
                bVar = b.a;
                f = 18;
                InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(fillElement, 0.0f, f, 0.0f, 0.0f, 13);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, mmA);
                Ve3.g(c7639sQ, mp5, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp6);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(d.d(c2527Yh1, 1.0f), 16, 8);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i5 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, c3118bX1B);
                Ve3.g(c7639sQ, mp5, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                za2B = ZA2.b(AbstractC8587vx2.A, AbstractC8587vx2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b("maya@termux", new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 6, 0, 65532);
                c7639sQ.b0(653866720);
                if (j == 0) {
                    z = true;
                    r13 = 0;
                    break;
                }
                iterable = (Iterable) c5911ly1Q.O;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z = true;
                    r13 = 0;
                    break;
                }
                it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        r13 = 0;
                        break;
                    } else {
                        z = true;
                        if (((C1029Jw2) it2.next()).d == 1) {
                            r13 = 0;
                            AbstractC8051tx2.e(AbstractC8587vx2.A, c7639sQ, 0, 0);
                            break;
                        }
                    }
                }
                c7639sQ.r(r13);
                c7639sQ.r(z);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z);
                interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, r13);
                i6 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                mp2 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                it = ((List) interfaceC6123mk1F.getValue()).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((QO0) next).a != j);
                QO0 qo0 = (QO0) next;
                if (j != 0 || qo0 == null) {
                    c7639sQ.b0(-1204511931);
                    AbstractC8051tx2.m((List) c5911ly1Q.O, (List) c5911ly1Q.P, true, null, c7639sQ, 456);
                    c7639sQ.r(r13);
                } else {
                    c7639sQ.b0(-1204635993);
                    int iH = c8322uy2.h();
                    c7639sQ.b0(653879601);
                    Object objQ5 = c7639sQ.Q();
                    if (objQ5 == obj) {
                        objQ5 = new C0030Ah(9, c8322uy2);
                        c7639sQ.l0(objQ5);
                    }
                    c7639sQ.r(r13);
                    Y83.e(qo0, iH, true, (InterfaceC0139Bi0) objQ5, null, c7639sQ, 28040);
                    c7639sQ.r(r13);
                }
                c7639sQ.r(z);
                c7639sQ.r(z);
                c7639sQ.b0(435651064);
                if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(bVar.b(c2527Yh1, C8289uq0.Q), 0.0f, f, 12, 0.0f, 9);
                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, r13);
                    i7 = c7639sQ.P;
                    ab1N4 = c7639sQ.n();
                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q2);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD1 = C4962iQ.b;
                    if (z2) {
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
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                    mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                    AbstractC8051tx2.j(AbstractC5952m63.i(R.string.toolsui_term_reel_exit, c7639sQ), AbstractC8587vx2.d, interfaceC0035Ai0, c7639sQ, i8 & 896);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 4));
                    c7639sQ.r(z);
                }
                c7639sQ.r(r13);
                c7639sQ.r(z);
            }
            AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C5);
            bVar = b.a;
            f = 18;
            InterfaceC3170bi1 interfaceC3170bi1Q3 = androidx.compose.foundation.layout.a.q(fillElement, 0.0f, f, 0.0f, 0.0f, 13);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q3);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp4, mmA);
            Ve3.g(c7639sQ, mp5, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp6);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp6);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(d.d(c2527Yh1, 1.0f), 16, 8);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i5 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp4, c3118bX1B);
            Ve3.g(c7639sQ, mp5, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            za2B = ZA2.b(AbstractC8587vx2.A, AbstractC8587vx2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b("maya@termux", new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 6, 0, 65532);
            c7639sQ.b0(653866720);
            if (j == 0) {
                z = true;
                r13 = 0;
                break;
            }
            iterable = (Iterable) c5911ly1Q.O;
            if (iterable instanceof Collection) {
                it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        r13 = 0;
                        break;
                    } else {
                        z = true;
                        if (((C1029Jw2) it2.next()).d == 1) {
                            r13 = 0;
                            AbstractC8051tx2.e(AbstractC8587vx2.A, c7639sQ, 0, 0);
                            break;
                        }
                    }
                }
            } else {
                it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        r13 = 0;
                        break;
                    } else {
                        z = true;
                        if (((C1029Jw2) it2.next()).d == 1) {
                            r13 = 0;
                            AbstractC8051tx2.e(AbstractC8587vx2.A, c7639sQ, 0, 0);
                            break;
                        }
                    }
                }
            }
            c7639sQ.r(r13);
            c7639sQ.r(z);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z);
            interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, r13);
            i6 = c7639sQ.P;
            ab1N3 = c7639sQ.n();
            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
            mp2 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
            } else {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp2);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
            it = ((List) interfaceC6123mk1F.getValue()).iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((QO0) next).a != j);
            QO0 qo1 = (QO0) next;
            if (j != 0) {
                c7639sQ.b0(-1204511931);
                AbstractC8051tx2.m((List) c5911ly1Q.O, (List) c5911ly1Q.P, true, null, c7639sQ, 456);
                c7639sQ.r(r13);
            } else {
                c7639sQ.b0(-1204511931);
                AbstractC8051tx2.m((List) c5911ly1Q.O, (List) c5911ly1Q.P, true, null, c7639sQ, 456);
                c7639sQ.r(r13);
            }
            c7639sQ.r(z);
            c7639sQ.r(z);
            c7639sQ.b0(435651064);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                InterfaceC3170bi1 interfaceC3170bi1Q4 = androidx.compose.foundation.layout.a.q(bVar.b(c2527Yh1, C8289uq0.Q), 0.0f, f, 12, 0.0f, 9);
                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, r13);
                i7 = c7639sQ.P;
                ab1N4 = c7639sQ.n();
                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q4);
                InterfaceC5228jQ.g.getClass();
                c4643hD1 = C4962iQ.b;
                if (z2) {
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
                Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                AbstractC8051tx2.j(AbstractC5952m63.i(R.string.toolsui_term_reel_exit, c7639sQ), AbstractC8587vx2.d, interfaceC0035Ai0, c7639sQ, i8 & 896);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 4));
                c7639sQ.r(z);
            }
            c7639sQ.r(r13);
            c7639sQ.r(z);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0122Be(i, i2, j, interfaceC0035Ai0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    public static C2221Vj b(Context context) {
        C2117Uj c2117Uj;
        String str = null;
        String strF = AbstractC0094Ax.f(context, "maya_agentic", 0, "auto_free_pick", null);
        if (strF == null) {
            strF = "";
        }
        if (AbstractC8011tn2.o(strF)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strF);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("failed");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("model");
            long jOptLong = jSONObject.optLong("proved", 0L);
            boolean zOptBoolean = jSONObject.optBoolean("vision", false);
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(it.a());
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString2 = jSONObjectOptJSONObject2.optString("id");
                    if (strOptString2.length() <= 0) {
                        strOptString2 = str;
                    }
                    if (strOptString2 != null) {
                        c2117Uj = new C2117Uj(strOptString2, jSONObjectOptJSONObject2.optBoolean("v", false));
                    } else {
                        c2117Uj = null;
                    }
                } else {
                    c2117Uj = null;
                }
                if (c2117Uj != null) {
                    arrayList.add(c2117Uj);
                }
                str = null;
            }
            X42 x42D = Z42.d(jSONObjectOptJSONObject.keys());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : (C2828aS) x42D) {
                linkedHashMap.put(obj, Long.valueOf(jSONObjectOptJSONObject.optLong((String) obj, 0L)));
            }
            return new C2221Vj(strOptString, jOptLong, zOptBoolean, arrayList, linkedHashMap, jSONObject.optLong("checked", 0L));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    public static C5412k6 c(Context context) {
        String string;
        int i;
        EnumC9337yk0 enumC9337yk0;
        int i2;
        FG2 fg2;
        String str;
        int i3;
        int i4;
        String string2;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_agentic", 0);
        C5412k6 c5412k6 = new C5412k6();
        EnumC2427Xi1 enumC2427Xi1 = AbstractC2531Yi1.a;
        C7324rE0 c7324rE0 = EnumC2427Xi1.R;
        String string3 = sharedPreferences.getString("live_voice_model", null);
        c7324rE0.getClass();
        AbstractC2531Yi1.a = C7324rE0.F(string3);
        a = true;
        boolean z = sharedPreferences.getBoolean("enabled", false);
        String string4 = sharedPreferences.getString("llm_base_url", null);
        if (string4 == null) {
            string4 = "maya-plan://agentic";
        } else {
            if (!(!AbstractC8011tn2.o(string4))) {
                string4 = null;
            }
            if (string4 == null) {
                string4 = "maya-plan://agentic";
            }
        }
        String str2 = string4;
        if (sharedPreferences.contains("llm_model")) {
            String string5 = sharedPreferences.getString("llm_model", null);
            if (string5 == null) {
                string5 = "";
            }
            string = AbstractC5868ln2.s0(string5).toString();
        } else {
            string = "deepseek-flash";
        }
        String str3 = string;
        String string6 = sharedPreferences.getString("stt", null);
        if (string6 == null) {
            string6 = "auto";
        } else {
            if (!C5412k6.o.contains(string6)) {
                string6 = null;
            }
            if (string6 == null) {
                string6 = "auto";
            }
        }
        String str4 = string6;
        boolean z2 = sharedPreferences.getBoolean("llm_think", false);
        boolean z3 = sharedPreferences.getBoolean("llm_vision", false);
        String string7 = sharedPreferences.getString("voice", null);
        int[] iArrD = AbstractC0094Ax.D(6);
        int length = iArrD.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i = 0;
                break;
            }
            i = iArrD[i5];
            if (AbstractC6494o8.a(i).equals(string7)) {
                break;
            }
            i5++;
        }
        if (i == 0) {
            i = 1;
        }
        String strA = AbstractC6494o8.a(i);
        EnumC9337yk0 enumC9337yk1 = EnumC9337yk0.R;
        String string8 = sharedPreferences.getString("gemini_tts_model", null);
        EnumC9337yk0[] enumC9337yk0ArrValues = EnumC9337yk0.values();
        int length2 = enumC9337yk0ArrValues.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length2) {
                enumC9337yk0 = null;
                break;
            }
            enumC9337yk0 = enumC9337yk0ArrValues[i6];
            if (AbstractC2894ag3.b(enumC9337yk0.O, string8) && enumC9337yk0.P) {
                break;
            }
            i6++;
        }
        if (enumC9337yk0 == null) {
            enumC9337yk0 = EnumC9337yk0.R;
        }
        String str5 = enumC9337yk0.O;
        String string9 = sharedPreferences.getString("openrouter_tts_model", null);
        int[] iArrD2 = AbstractC0094Ax.D(2);
        int length3 = iArrD2.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length3) {
                i2 = 0;
                break;
            }
            i2 = iArrD2[i7];
            if (AbstractC2951au1.a(i2).equals(string9)) {
                break;
            }
            i7++;
        }
        if (i2 == 0) {
            i2 = AbstractC2951au1.a;
        }
        String strA2 = AbstractC2951au1.a(i2);
        String string10 = sharedPreferences.getString("ultra_voice", null);
        FG2[] fg2ArrValues = FG2.values();
        int length4 = fg2ArrValues.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length4) {
                fg2 = null;
                break;
            }
            fg2 = fg2ArrValues[i8];
            if (AbstractC2894ag3.b(fg2.O, string10)) {
                break;
            }
            i8++;
        }
        if (fg2 == null) {
            fg2 = FG2.CUTE;
        }
        String str6 = fg2.O;
        String string11 = sharedPreferences.getString("openrouter_stt_model", null);
        if (string11 == null || (string2 = AbstractC5868ln2.s0(string11).toString()) == null) {
            str = c5412k6.l;
        } else {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 == null) {
                str = c5412k6.l;
            } else {
                str = string2;
            }
        }
        String string12 = sharedPreferences.getString("llm_routing", null);
        int[] iArrD3 = AbstractC0094Ax.D(2);
        int length5 = iArrD3.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length5) {
                i3 = 1;
                i4 = 0;
                break;
            }
            int i10 = iArrD3[i9];
            if (PU1.a(i10).equals(string12)) {
                i4 = i10;
                i3 = 1;
                break;
            }
            i9++;
        }
        if (i4 == 0) {
            i4 = i3;
        }
        return new C5412k6(z, str2, str3, str4, z2, z3, "", strA, str5, strA2, str6, str, PU1.a(i4), true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static boolean d(Context context) {
        String str;
        String strF = AbstractC0094Ax.f(context, "maya_agentic", 0, "llm_base_url", null);
        if (strF == null) {
            new C5412k6();
            str = "maya-plan://agentic";
        } else {
            str = AbstractC8011tn2.o(strF) ^ true ? strF : null;
            if (str == null) {
                new C5412k6();
                str = "maya-plan://agentic";
            }
        }
        return AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/'), "maya-plan://agentic");
    }

    public static InterfaceC0651Gg0 e(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), IN1.b);
            String string = typedArrayObtainAttributes.getString(0);
            String string2 = typedArrayObtainAttributes.getString(4);
            String string3 = typedArrayObtainAttributes.getString(5);
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            int integer = typedArrayObtainAttributes.getInteger(2, 1);
            int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
            String string4 = typedArrayObtainAttributes.getString(6);
            typedArrayObtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    j(xmlResourceParser);
                }
                return new C0963Jg0(new C8890x5(string, string2, string3, g(resources, resourceId)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), IN1.c);
                        int i = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i2 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i3 = typedArrayObtainAttributes2.getInt(i2, 0);
                        int i4 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i4, 0);
                        String string6 = typedArrayObtainAttributes2.getString(i4);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            j(xmlResourceParser);
                        }
                        arrayList.add(new C0859Ig0(i, i3, resourceId2, string6, string5, z));
                    } else {
                        j(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new C0755Hg0((C0859Ig0[]) arrayList.toArray(new C0859Ig0[0]));
            }
        } else {
            j(xmlResourceParser);
        }
        return null;
    }

    public static LE1 f(Context context) {
        int i;
        Long lK;
        boolean z = false;
        String strF = AbstractC0094Ax.f(context, "maya_agentic", 0, "plan_seen", null);
        if (strF == null) {
            strF = "";
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strF).toString(), new char[]{':'}, 0, 6);
        if (listD0.size() != 3) {
            return null;
        }
        int[] iArrD = AbstractC0094Ax.D(3);
        int length = iArrD.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = iArrD[i2];
            if (AbstractC2951au1.d(i).equals(listD0.get(0))) {
                break;
            }
            i2++;
        }
        if (i == 0 || (lK = AbstractC7743sn2.k((String) listD0.get(1))) == null) {
            return null;
        }
        if (lK.longValue() < 0) {
            lK = null;
        }
        if (lK == null) {
            return null;
        }
        long jLongValue = lK.longValue();
        String str = (String) listD0.get(2);
        if (AbstractC2894ag3.b(str, "1")) {
            z = true;
        } else if (!AbstractC2894ag3.b(str, "0")) {
            return null;
        }
        return new LE1(i, jLongValue, z);
    }

    public static List g(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (AbstractC0547Fg0.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static String h() {
        String lowerCase = Build.MANUFACTURER.toLowerCase(Locale.ROOT);
        if (AbstractC5868ln2.x(lowerCase, "realme", false) || AbstractC5868ln2.x(lowerCase, "oppo", false)) {
            return "coloros";
        }
        if (AbstractC5868ln2.x(lowerCase, "xiaomi", false) || AbstractC5868ln2.x(lowerCase, "redmi", false) || AbstractC5868ln2.x(lowerCase, "poco", false)) {
            return "miui";
        }
        if (AbstractC5868ln2.x(lowerCase, "vivo", false) || AbstractC5868ln2.x(lowerCase, "iqoo", false)) {
            return "funtouch";
        }
        if (AbstractC5868ln2.x(lowerCase, "huawei", false) || AbstractC5868ln2.x(lowerCase, "honor", false)) {
            return "emui";
        }
        if (AbstractC5868ln2.x(lowerCase, "asus", false)) {
            return "zenui";
        }
        return AbstractC5868ln2.x(lowerCase, "samsung", false) ? "oneui" : AbstractC5868ln2.p0(16, lowerCase);
    }

    public static void i(Context context, LE1 le1) {
        String string;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_agentic", 0);
        if (le1 != null) {
            StringBuilder sbI = AbstractC6079mb1.i(AbstractC2951au1.d(le1.a), ":");
            sbI.append(le1.b);
            sbI.append(":");
            sbI.append(le1.c ? 1 : 0);
            string = sbI.toString();
        } else {
            string = null;
        }
        if (AbstractC2894ag3.b(sharedPreferences.getString("plan_seen", null), string)) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (string == null) {
            editorEdit.remove("plan_seen");
        } else {
            editorEdit.putString("plan_seen", string);
        }
        editorEdit.apply();
    }

    public static void j(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }
}
