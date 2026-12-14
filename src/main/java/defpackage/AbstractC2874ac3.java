package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: ac3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2874ac3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    public static final void a(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        String str2;
        Object next;
        EnumC8689wK1 enumC8689wK1;
        InterfaceC6123mk1 interfaceC6123mk1;
        boolean z;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        Object next2;
        int i3;
        boolean z2;
        boolean z3;
        int iB;
        boolean z4;
        boolean z5;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        String strC;
        boolean z6;
        JN jnM;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC6123mk1 interfaceC6123mk3;
        int i4 = 5;
        c7639sQ.d0(-1495799616);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i2;
        if ((i5 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5730lH1 c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            H53.S.a(6, c7639sQ);
            AbstractC6622oc3.b(c5730lH1O, c7639sQ, 8);
            int i6 = i5 & 14;
            A03.a(str, new C5891lt1(i4, c5730lH1O, str), c7639sQ);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1O.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1O.e, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c5730lH1O.g, c7639sQ);
            F00 f00 = (F00) ((C5998mH1) interfaceC6123mk1F2.getValue()).e.get(str);
            C3971ei0 c3971ei0B = ((C5998mH1) interfaceC6123mk1F2.getValue()).b(str);
            if (c3971ei0B == null || (str2 = c3971ei0B.b) == null) {
                str2 = str;
            } else {
                if (AbstractC8011tn2.o(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = str;
                }
            }
            List list = f00 != null ? f00.b : null;
            if (list == null) {
                list = Q50.O;
            }
            c7639sQ.b0(-1735763146);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h("", h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-1735761511, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1735759829, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1735757451, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-1735754293, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(null, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-1735752007, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(-1735750247, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI6;
            c7639sQ.r(false);
            C9224yK0 c9224yK0A = AbstractC9492zK0.a(c7639sQ);
            c7639sQ.b0(-1735744097);
            boolean z7 = i6 == 4;
            Object objQ3 = c7639sQ.Q();
            if (z7 || objQ3 == c6536oI) {
                objQ3 = R03.d(-1);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            List list2 = list;
            A03.e(c7639sQ, new BF1(list, f00, c5730lH1O, str, c9224yK0A, (C8322uy1) objQ3, null), Integer.valueOf(list.size()));
            FillElement fillElement = d.c;
            List list3 = C0247Cj0.H;
            InterfaceC3170bi1 interfaceC3170bi1I = Dg3.i(Dg3.h(a.b(fillElement, C0247Cj0.a, AbstractC5416k63.a)));
            C6536oI c6536oI2 = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c6536oI2, c1206Lp, c7639sQ, 0);
            int i7 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1I);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            Iterator it = ((List) interfaceC6123mk1F3.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ED0 ed0 = (ED0) next;
                if (ed0.c && AbstractC2894ag3.b(ed0.d.a, str) && !ed0.f.P) {
                    break;
                }
            }
            ED0 ed1 = (ED0) next;
            if (c3971ei0B == null || (enumC8689wK1 = c3971ei0B.c) == null) {
                enumC8689wK1 = EnumC8689wK1.UNKNOWN;
            }
            EnumC8689wK1 enumC8689wK2 = enumC8689wK1;
            c7639sQ.b0(1752933742);
            String strN = c3971ei0B == null ? null : AbstractC6622oc3.n(c3971ei0B, c7639sQ);
            c7639sQ.r(false);
            c7639sQ.b0(1752933551);
            if (strN == null) {
                strN = AbstractC5952m63.i(R.string.toolsui_play_chat_not_friend, c7639sQ);
            }
            String str3 = strN;
            Object objI7 = AbstractC9355yo2.i(1752937992, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = new O91(interfaceC6123mk7, 13);
                c7639sQ.l0(objI7);
            }
            InterfaceC0035Ai0 interfaceC0035Ai4 = (InterfaceC0035Ai0) objI7;
            c7639sQ.r(false);
            c7639sQ.b0(1752939447);
            if (c3971ei0B == null || ed1 != null || ((C5998mH1) interfaceC6123mk1F2.getValue()).c(str)) {
                interfaceC6123mk1 = interfaceC6123mk9;
                z = false;
                interfaceC0035Ai2 = null;
            } else {
                c7639sQ.b0(1752941544);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk9;
                    objQ4 = new O91(interfaceC6123mk1, 14);
                    c7639sQ.l0(objQ4);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk9;
                }
                z = false;
                c7639sQ.r(false);
                interfaceC0035Ai2 = (InterfaceC0035Ai0) objQ4;
            }
            c7639sQ.r(z);
            InterfaceC6123mk1 interfaceC6123mk11 = interfaceC6123mk1;
            String str4 = str2;
            AbstractC7420rb3.b(str2, str, enumC8689wK2, str3, interfaceC0035Ai0, interfaceC0035Ai4, null, interfaceC0035Ai2, 0L, c7639sQ, ((i5 << 3) & 112) | 196608 | ((i5 << 9) & 57344));
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 12;
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(c2527Yh1, f, 0.0f, 2);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i8 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp2);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
            AbstractC6622oc3.a((HF1) interfaceC6123mk1F.getValue(), new C7185qi0(c5730lH1O, 4), null, c7639sQ, 0);
            c7639sQ.r(true);
            Iterator it2 = ((List) interfaceC6123mk1F3.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                ED0 ed2 = (ED0) next2;
                if (ed2.c && AbstractC2894ag3.b(ed2.d.a, str)) {
                    break;
                }
            }
            ED0 ed3 = (ED0) next2;
            c7639sQ.b0(1752953309);
            if (ed3 == null) {
                c2527Yh1 = c2527Yh1;
                z3 = false;
                i3 = 6;
                z2 = true;
            } else {
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(d.d(c2527Yh1, 1.0f), f, 6);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                int i9 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                MP mp3 = C4962iQ.f;
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                MP mp4 = C4962iQ.e;
                Ve3.g(c7639sQ, mp4, ab1N3);
                MP mp5 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp5);
                }
                MP mp6 = C4962iQ.d;
                Ve3.g(c7639sQ, mp6, interfaceC3170bi1C3);
                String strJ = AbstractC5952m63.j(R.string.toolsui_play_inv_to, new Object[]{str4, AbstractC6622oc3.h(ed3.e, c7639sQ)}, c7639sQ);
                HD0 hd0 = ed3.f;
                String strG = NK.g(strJ, " · ", AbstractC6622oc3.k(hd0, true, ed3.j, c7639sQ));
                str4 = str4;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC7420rb3.g(0, 0, c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), strG);
                c7639sQ.r(true);
                c7639sQ.b0(1752966939);
                if (hd0 == HD0.U) {
                    InterfaceC3170bi1 interfaceC3170bi1O2 = androidx.compose.foundation.layout.a.o(d.d(c2527Yh1, 1.0f), f, 0.0f, 2);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i10 = c7639sQ.P;
                    AB1 ab1N4 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O2);
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp3, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ, mp4, ab1N4);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp5);
                    }
                    Ve3.g(c7639sQ, mp6, interfaceC3170bi1C4);
                    float f2 = 16;
                    float f3 = 10;
                    i3 = 6;
                    z2 = true;
                    Bb3.f(AbstractC5952m63.i(R.string.toolsui_play_open_room, c7639sQ), interfaceC0035Ai1, AbstractC4532go0.l, null, false, false, new C2175Ux1(f2, f3, f2, f3), c7639sQ, ((i5 >> 3) & 112) | 1573248, 56);
                    c7639sQ.r(true);
                } else {
                    i3 = 6;
                    z2 = true;
                }
                z3 = false;
                c7639sQ.r(false);
            }
            c7639sQ.r(z3);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z2), 1.0f);
            float f4 = 8;
            C2175Ux1 c2175Ux1 = new C2175Ux1(f, f, f, f4);
            Ki3 ki3 = AbstractC8255ui.a;
            Zg3.a(interfaceC3170bi1D, c9224yK0A, c2175Ux1, false, new C7184qi(f4, false, new C7987ti(C8289uq0.Z, 0)), null, null, false, new ZW0(20, list2), c7639sQ, 24576, 232);
            InterfaceC3170bi1 interfaceC3170bi1O3 = androidx.compose.foundation.layout.a.o(c2527Yh1, f, 0.0f, 2);
            MM mmA2 = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
            int i11 = c7639sQ.P;
            AB1 ab1N5 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O3);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD3 = C4962iQ.b;
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD3);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA2);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N5);
            MP mp7 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i11))) {
                AbstractC6494o8.n(i11, c7639sQ, i11, mp7);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C5);
            SF1 sf1 = (SF1) interfaceC6123mk6.getValue();
            c7639sQ.b0(-385712384);
            if (sf1 != null) {
                AbstractC9564zb3.d(AbstractC6622oc3.p(sf1, c7639sQ), null, true, c7639sQ, 384, 2);
            }
            c7639sQ.r(false);
            List list4 = XD.a;
            String str5 = (String) interfaceC6123mk4.getValue();
            if (AbstractC8011tn2.o(str5)) {
                str5 = "x";
            }
            boolean z8 = c3971ei0B != null;
            if (((C5998mH1) interfaceC6123mk1F2.getValue()).c(str)) {
                iB = i3;
            } else {
                iB = !z8 ? 5 : XD.b(str5);
            }
            c7639sQ.b0(-385707460);
            if (iB == 5) {
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_err_not_friends, c7639sQ), null, false, c7639sQ, 0, 6);
            }
            if (((String) AbstractC6494o8.h(c7639sQ, false, -385703745, interfaceC6123mk4)).length() > 500) {
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_chat_too_long, c7639sQ), null, true, c7639sQ, 384, 2);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            boolean z9 = (c3971ei0B == null || ((Boolean) interfaceC6123mk5.getValue()).booleanValue()) ? false : true;
            c7639sQ.b0(1753015699);
            if (((Boolean) interfaceC6123mk10.getValue()).booleanValue() && z9) {
                UX0 ux0 = new UX0(interfaceC6123mk10, wu, interfaceC6123mk5, c5730lH1O, str, interfaceC6123mk4, interfaceC6123mk6);
                z4 = false;
                b(ux0, false, c7639sQ, 0, 2);
            } else {
                z4 = false;
            }
            c7639sQ.r(z4);
            c7639sQ.b0(1753019946);
            if (z9) {
                c7639sQ.b0(67149597);
                List listI = AbstractC6820pM.i(AbstractC5952m63.i(R.string.toolsui_gz_quick_gg, c7639sQ), AbstractC5952m63.i(R.string.toolsui_gz_quick_wp, c7639sQ), AbstractC5952m63.i(R.string.toolsui_gz_quick_hurry, c7639sQ), AbstractC5952m63.i(R.string.toolsui_gz_quick_rematch, c7639sQ), AbstractC5952m63.i(R.string.toolsui_gz_quick_oops, c7639sQ));
                c7639sQ.r(false);
                AbstractC7420rb3.f(listI, new C2045Tr(wu, interfaceC6123mk5, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x06f2: INVOKE 
                      (r8v21 'listI' java.util.List)
                      (wrap Tr:0x06ec: CONSTRUCTOR 
                      (r0v13 'wu' WU)
                      (r32v1 'interfaceC6123mk5' mk1)
                      (r7v8 ?? I:java.lang.Object)
                      (r47v0 'str' java.lang.String)
                      (r9v3 'interfaceC6123mk4' mk1)
                      (r33v1 'interfaceC6123mk6' mk1)
                      (6 int)
                     A[MD:(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, int):void (m), WRAPPED] call: Tr.<init>(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, int):void type: CONSTRUCTOR)
                      (null bi1)
                      (r50v0 'c7639sQ' sQ)
                      (8 int)
                     STATIC call: rb3.f(java.util.List, Bi0, bi1, sQ, int):void A[MD:(java.util.List, Bi0, bi1, sQ, int):void (m)] in method: ac3.a(java.lang.String, Ai0, Ai0, sQ, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v8 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2485
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC2874ac3.a(java.lang.String, Ai0, Ai0, sQ, int):void");
            }

            /* JADX WARN: Code duplicated, block: B:27:0x004d  */
            /* JADX WARN: Code duplicated, block: B:29:0x0050  */
            /* JADX WARN: Code duplicated, block: B:30:0x0052  */
            /* JADX WARN: Code duplicated, block: B:33:0x0089  */
            /* JADX WARN: Code duplicated, block: B:34:0x008b  */
            /* JADX WARN: Code duplicated, block: B:38:0x0096  */
            /* JADX WARN: Code duplicated, block: B:41:0x009f  */
            /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
            /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
            /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Instruction removed from duplicated block: B:27:0x004d, please report this as an issue */
            public static final void b(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, C7639sQ c7639sQ, int i, int i2) {
                int i3;
                boolean z2;
                boolean z3;
                String strI;
                boolean z4;
                boolean zG;
                Object objQ;
                boolean z5;
                BO1 bo1V;
                c7639sQ.d0(-2046194565);
                if ((i & 14) == 0) {
                    i3 = i | (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2);
                } else {
                    i3 = i;
                }
                int i4 = i2 & 2;
                if (i4 == 0) {
                    if ((i & 112) == 0) {
                        z2 = z;
                        i3 |= c7639sQ.h(z2) ? 32 : 16;
                    }
                    if ((i3 & 91) == 18 || !c7639sQ.F()) {
                        if (i4 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        strI = AbstractC5952m63.i(R.string.toolsui_gz_reaction, c7639sQ);
                        float f = 6;
                        InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, f, 7);
                        C2175Ux1 c2175Ux1B = androidx.compose.foundation.layout.a.b(12, 0.0f, 2);
                        C7184qi c7184qiG = AbstractC8255ui.g(f);
                        c7639sQ.b0(1726180788);
                        if ((i3 & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zG = z4 | c7639sQ.g(strI) | ((i3 & 14) == 4);
                        objQ = c7639sQ.Q();
                        if (zG || objQ == C6300nQ.a) {
                            objQ = new C1585Pg(z3, strI, interfaceC0139Bi0, 3);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        Zg3.b(interfaceC3170bi1Q, null, c2175Ux1B, false, c7184qiG, null, null, false, (InterfaceC0139Bi0) objQ, c7639sQ, 24966, 234);
                        z5 = z3;
                    } else {
                        c7639sQ.V();
                        z5 = z2;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C5333jo(interfaceC0139Bi0, z5, i, i2, 1);
                    }
                }
                i3 |= 48;
                z2 = z;
                if ((i3 & 91) == 18) {
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    strI = AbstractC5952m63.i(R.string.toolsui_gz_reaction, c7639sQ);
                    float f2 = 6;
                    InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, f2, 7);
                    C2175Ux1 c2175Ux1B2 = androidx.compose.foundation.layout.a.b(12, 0.0f, 2);
                    C7184qi c7184qiG2 = AbstractC8255ui.g(f2);
                    c7639sQ.b0(1726180788);
                    if ((i3 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zG = z4 | c7639sQ.g(strI) | ((i3 & 14) == 4);
                    objQ = c7639sQ.Q();
                    if (zG) {
                        objQ = new C1585Pg(z3, strI, interfaceC0139Bi0, 3);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new C1585Pg(z3, strI, interfaceC0139Bi0, 3);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    Zg3.b(interfaceC3170bi1Q2, null, c2175Ux1B2, false, c7184qiG2, null, null, false, (InterfaceC0139Bi0) objQ, c7639sQ, 24966, 234);
                    z5 = z3;
                } else {
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    strI = AbstractC5952m63.i(R.string.toolsui_gz_reaction, c7639sQ);
                    float f3 = 6;
                    InterfaceC3170bi1 interfaceC3170bi1Q3 = androidx.compose.foundation.layout.a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, f3, 7);
                    C2175Ux1 c2175Ux1B3 = androidx.compose.foundation.layout.a.b(12, 0.0f, 2);
                    C7184qi c7184qiG3 = AbstractC8255ui.g(f3);
                    c7639sQ.b0(1726180788);
                    if ((i3 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zG = z4 | c7639sQ.g(strI) | ((i3 & 14) == 4);
                    objQ = c7639sQ.Q();
                    if (zG) {
                        objQ = new C1585Pg(z3, strI, interfaceC0139Bi0, 3);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new C1585Pg(z3, strI, interfaceC0139Bi0, 3);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    Zg3.b(interfaceC3170bi1Q3, null, c2175Ux1B3, false, c7184qiG3, null, null, false, (InterfaceC0139Bi0) objQ, c7639sQ, 24966, 234);
                    z5 = z3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5333jo(interfaceC0139Bi0, z5, i, i2, 1);
                }
            }

            public static final void c(WU wu, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, String str, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, String str2, boolean z) {
                if (AbstractC8011tn2.o(str2)) {
                    return;
                }
                interfaceC6123mk1.setValue(Boolean.TRUE);
                AbstractC5030if3.f(wu, null, 0, new EF1(c5730lH1, str, str2, z, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, null), 3);
            }

            public static long d(int i, long j) {
                long j2 = i;
                Re3.b("sampleRate must be greater than 0.", j2 > 0);
                return (TimeUnit.SECONDS.toNanos(1L) * j) / j2;
            }

            public static C1622Pp0 e(SSLSession sSLSession) throws IOException {
                List listL;
                List listL2 = Q50.O;
                String cipherSuite = sSLSession.getCipherSuite();
                if (cipherSuite == null) {
                    throw new IllegalStateException("cipherSuite == null".toString());
                }
                if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                    throw new IOException("cipherSuite == ".concat(cipherSuite));
                }
                C4926iH c4926iHU = C4926iH.b.u(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol == null) {
                    throw new IllegalStateException("tlsVersion == null".toString());
                }
                if ("NONE".equals(protocol)) {
                    throw new IOException("tlsVersion == NONE");
                }
                VB2 vb2H = AbstractC7420rb3.h(protocol);
                try {
                    Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                    listL = peerCertificates != null ? AbstractC5471kJ2.l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listL2;
                } catch (SSLPeerUnverifiedException unused) {
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    listL2 = AbstractC5471kJ2.l(Arrays.copyOf(localCertificates, localCertificates.length));
                }
                return new C1622Pp0(vb2H, c4926iHU, listL2, new C1518Op0(0, listL));
            }

            public static long f(int i, long j) {
                long j2 = i;
                Re3.b("bytesPerFrame must be greater than 0.", j2 > 0);
                return j / j2;
            }
        }
