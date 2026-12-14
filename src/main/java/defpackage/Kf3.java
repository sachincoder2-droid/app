package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class Kf3 {
    public static final long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final void b(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        float f;
        int i3;
        int i4;
        C7639sQ c7639sQ2;
        C2527Yh1 c2527Yh1;
        int i5;
        InterfaceC6123mk1 interfaceC6123mk3;
        long j;
        C2527Yh1 c2527Yh2;
        C7639sQ c7639sQ3;
        InterfaceC6123mk1 interfaceC6123mk4;
        H53 h53;
        InterfaceC6123mk1 interfaceC6123mk5;
        int i6;
        InterfaceC6123mk1 interfaceC6123mk6;
        InterfaceC6123mk1 interfaceC6123mk7;
        boolean z;
        int i7 = i;
        c7639sQ.d0(-1451404444);
        if ((i7 & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i7;
        } else {
            i2 = i7;
        }
        if ((i7 & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
        }
        int i8 = i2;
        if ((i8 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i7 = i7;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(1288071488);
            Object objQ2 = c7639sQ.Q();
            H53 h54 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(LR2.O, h54);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(1288073213, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h54);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1288074853, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h54);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1288076698, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h("", h54);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1288078333, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Boolean.FALSE, h54);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(1288080029, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(Boolean.FALSE, h54);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(1288081789, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(Boolean.FALSE, h54);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI6;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C3621dP1(null, interfaceC6123mk12, interfaceC6123mk13, interfaceC6123mk14, applicationContext), UG2.a);
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            float f2 = 18;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(AbstractC9058xh3.d(Dg3.n(d.c), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 22, f2);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i9 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            LR2 lr2 = (LR2) interfaceC6123mk8.getValue();
            LR2 lr3 = LR2.S;
            AbstractC3137bb3.b(0, c7639sQ, AbstractC5952m63.i(lr2 == lr3 ? R.string.settings_safety_applock_rec_new_heading : R.string.settings_safety_applock_forgot, c7639sQ));
            float f3 = 14;
            int iOrdinal = ((LR2) AbstractC6494o8.i(c2527Yh3, f3, c7639sQ, interfaceC6123mk8)).ordinal();
            C6536oI c6536oI2 = C6536oI.Z;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    c2527Yh2 = c2527Yh3;
                    c7639sQ3 = c7639sQ;
                    interfaceC6123mk4 = interfaceC6123mk8;
                    interfaceC6123mk1 = interfaceC6123mk10;
                    interfaceC6123mk2 = interfaceC6123mk9;
                    Object objG = AbstractC6494o8.g(-465372699, -430654247, c7639sQ3);
                    if (objG == c6536oI) {
                        objG = T03.h("", h54);
                        c7639sQ3.l0(objG);
                    }
                    InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objG;
                    c7639sQ3.r(false);
                    String strI = AbstractC5952m63.i(R.string.settings_safety_applock_rec_licence_how, c7639sQ3);
                    ZA2 za2J = c6536oI2.J();
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2J, c7639sQ, 0, 0, 65018);
                    float f4 = 12;
                    String str = (String) AbstractC6494o8.i(c2527Yh2, f4, c7639sQ3, interfaceC6123mk15);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 0.9f);
                    c7639sQ3.b0(-430644269);
                    Object objQ3 = c7639sQ.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C6201n3(interfaceC6123mk15, interfaceC6123mk1, 9);
                        c7639sQ3.l0(objQ3);
                    }
                    c7639sQ3.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D, false, false, null, null, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c7639sQ, 432, 12582912, 0, 4063224);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, f4));
                    IH.c(new C3430ch(wu, interfaceC6123mk2, context, applicationContext, interfaceC6123mk15, interfaceC6123mk11, interfaceC6123mk1, interfaceC6123mk4), d.d(c2527Yh2, 0.86f), !c(interfaceC6123mk2) && (AbstractC8011tn2.o((String) interfaceC6123mk15.getValue()) ^ true), null, null, null, null, null, null, AbstractC5224jP.d, c7639sQ, 805306416, 504);
                    c7639sQ3.r(false);
                } else if (iOrdinal == 2) {
                    c2527Yh2 = c2527Yh3;
                    c7639sQ3 = c7639sQ;
                    interfaceC6123mk1 = interfaceC6123mk10;
                    Object objG2 = AbstractC6494o8.g(-464136016, -430615303, c7639sQ3);
                    if (objG2 == c6536oI) {
                        objG2 = T03.h("", h54);
                        c7639sQ3.l0(objG2);
                    }
                    InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objG2;
                    Object objI7 = AbstractC9355yo2.i(-430613255, c7639sQ3, false);
                    if (objI7 == c6536oI) {
                        objI7 = T03.h("", h54);
                        c7639sQ3.l0(objI7);
                    }
                    InterfaceC6123mk1 interfaceC6123mk17 = (InterfaceC6123mk1) objI7;
                    c7639sQ3.r(false);
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_rec_account_how, c7639sQ3);
                    ZA2 za2J2 = c6536oI2.J();
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2J2, c7639sQ, 0, 0, 65018);
                    float f5 = 12;
                    String str2 = (String) AbstractC6494o8.i(c2527Yh2, f5, c7639sQ3, interfaceC6123mk16);
                    C9476zG0 c9476zG0 = new C9476zG0(0, null, 6, 0, 123);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 0.9f);
                    c7639sQ3.b0(-430602539);
                    Object objQ4 = c7639sQ.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new C6201n3(interfaceC6123mk16, interfaceC6123mk1, 10);
                        c7639sQ3.l0(objQ4);
                    }
                    c7639sQ3.r(false);
                    IH.i(str2, (InterfaceC0139Bi0) objQ4, interfaceC3170bi1D2, false, false, null, AbstractC5224jP.e, null, null, null, null, null, null, false, null, c9476zG0, null, true, 0, 0, null, null, c7639sQ, 1573296, 12779520, 0, 4030392);
                    String str3 = (String) AbstractC6494o8.i(c2527Yh2, 8, c7639sQ3, interfaceC6123mk17);
                    C0412Dy1 c0412Dy1 = new C0412Dy1();
                    C9476zG0 c9476zG1 = new C9476zG0(0, null, 7, 0, 123);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh2, 0.9f);
                    c7639sQ3.b0(-430588328);
                    Object objQ5 = c7639sQ.Q();
                    if (objQ5 == c6536oI) {
                        objQ5 = new C6201n3(interfaceC6123mk17, interfaceC6123mk1, 11);
                        c7639sQ3.l0(objQ5);
                    }
                    c7639sQ3.r(false);
                    IH.i(str3, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1D3, false, false, null, AbstractC5224jP.f, null, null, null, null, null, null, false, c0412Dy1, c9476zG1, null, true, 0, 0, null, null, c7639sQ, 1573296, 12779520, 0, 4014008);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, f5));
                    interfaceC6123mk2 = interfaceC6123mk9;
                    IH.c(new C1509On(wu, interfaceC6123mk9, applicationContext, interfaceC6123mk16, interfaceC6123mk17, interfaceC6123mk11, interfaceC6123mk1, interfaceC6123mk8, context), d.d(c2527Yh2, 0.86f), !c(interfaceC6123mk9) && (AbstractC8011tn2.o((String) interfaceC6123mk16.getValue()) ^ true) && ((String) interfaceC6123mk17.getValue()).length() > 0, null, null, null, null, null, null, ZF2.m(1997097542, c7639sQ3, new C3698dh(interfaceC6123mk9, 17)), c7639sQ, 805306416, 504);
                    c7639sQ3.b0(-430552295);
                    Object objQ6 = c7639sQ.Q();
                    if (objQ6 == c6536oI) {
                        interfaceC6123mk4 = interfaceC6123mk8;
                        objQ6 = new C6643oh(interfaceC6123mk1, interfaceC6123mk4, 11);
                        c7639sQ3.l0(objQ6);
                    } else {
                        interfaceC6123mk4 = interfaceC6123mk8;
                    }
                    c7639sQ3.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ6, null, !((Boolean) interfaceC6123mk2.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC5224jP.g, c7639sQ, 805306374, 506);
                    c7639sQ3.r(false);
                } else if (iOrdinal == 3) {
                    lr3 = lr3;
                    i7 = i7;
                    Object objG3 = AbstractC6494o8.g(-461880332, -430544103, c7639sQ);
                    if (objG3 == c6536oI) {
                        h53 = h54;
                        objG3 = T03.h("", h53);
                        c7639sQ.l0(objG3);
                    } else {
                        h53 = h54;
                    }
                    InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) objG3;
                    Object objI8 = AbstractC9355yo2.i(-430542183, c7639sQ, false);
                    if (objI8 == c6536oI) {
                        objI8 = T03.h("", h53);
                        c7639sQ.l0(objI8);
                    }
                    InterfaceC6123mk1 interfaceC6123mk19 = (InterfaceC6123mk1) objI8;
                    Object objI9 = AbstractC9355yo2.i(-430540039, c7639sQ, false);
                    if (objI9 == c6536oI) {
                        objI9 = T03.h("", h53);
                        c7639sQ.l0(objI9);
                    }
                    InterfaceC6123mk1 interfaceC6123mk20 = (InterfaceC6123mk1) objI9;
                    Object objI10 = AbstractC9355yo2.i(-430538116, c7639sQ, false);
                    if (objI10 == c6536oI) {
                        objI10 = T03.h(Boolean.FALSE, h53);
                        c7639sQ.l0(objI10);
                    }
                    InterfaceC6123mk1 interfaceC6123mk21 = (InterfaceC6123mk1) objI10;
                    c7639sQ.r(false);
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_applock_rec_code_how, c7639sQ);
                    ZA2 za2J3 = c6536oI2.J();
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2J3, c7639sQ, 0, 0, 65018);
                    float f6 = 12;
                    String str4 = (String) AbstractC6494o8.i(c2527Yh3, f6, c7639sQ, interfaceC6123mk18);
                    boolean z2 = !((Boolean) interfaceC6123mk21.getValue()).booleanValue();
                    C9476zG0 c9476zG2 = new C9476zG0(0, null, 6, 0, 123);
                    InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh3, 0.9f);
                    c7639sQ.b0(-430527403);
                    Object objQ7 = c7639sQ.Q();
                    if (objQ7 == c6536oI) {
                        interfaceC6123mk5 = interfaceC6123mk10;
                        objQ7 = new C6201n3(interfaceC6123mk18, interfaceC6123mk5, 6);
                        c7639sQ.l0(objQ7);
                    } else {
                        interfaceC6123mk5 = interfaceC6123mk10;
                    }
                    c7639sQ.r(false);
                    InterfaceC6123mk1 interfaceC6123mk22 = interfaceC6123mk5;
                    IH.i(str4, (InterfaceC0139Bi0) objQ7, interfaceC3170bi1D4, z2, false, null, AbstractC5224jP.h, null, null, null, null, null, null, false, null, c9476zG2, null, true, 0, 0, null, null, c7639sQ, 1573296, 12779520, 0, 4030384);
                    if (((Boolean) AbstractC6494o8.i(c2527Yh3, 10, c7639sQ, interfaceC6123mk21)).booleanValue()) {
                        i6 = 10;
                        c7639sQ.b0(-460000089);
                        String str5 = (String) interfaceC6123mk19.getValue();
                        C9476zG0 c9476zG3 = new C9476zG0(0, null, 3, 0, 123);
                        InterfaceC3170bi1 interfaceC3170bi1D5 = d.d(c2527Yh3, 0.9f);
                        c7639sQ.b0(-430479564);
                        Object objQ8 = c7639sQ.Q();
                        if (objQ8 == c6536oI) {
                            interfaceC6123mk6 = interfaceC6123mk22;
                            interfaceC6123mk7 = interfaceC6123mk19;
                            objQ8 = new C6201n3(interfaceC6123mk7, interfaceC6123mk6, 7);
                            c7639sQ.l0(objQ8);
                        } else {
                            interfaceC6123mk6 = interfaceC6123mk22;
                            interfaceC6123mk7 = interfaceC6123mk19;
                        }
                        c7639sQ.r(false);
                        InterfaceC6123mk1 interfaceC6123mk23 = interfaceC6123mk7;
                        interfaceC6123mk1 = interfaceC6123mk6;
                        IH.i(str5, (InterfaceC0139Bi0) objQ8, interfaceC3170bi1D5, false, false, null, AbstractC5224jP.j, null, null, null, null, null, null, false, null, c9476zG3, null, true, 0, 0, null, null, c7639sQ, 1573296, 12779520, 0, 4030392);
                        String str6 = (String) AbstractC6494o8.i(c2527Yh3, 8, c7639sQ, interfaceC6123mk20);
                        C0412Dy1 c0412Dy2 = new C0412Dy1();
                        C9476zG0 c9476zG4 = new C9476zG0(0, null, 7, 0, 123);
                        InterfaceC3170bi1 interfaceC3170bi1D6 = d.d(c2527Yh3, 0.9f);
                        c7639sQ.b0(-430464389);
                        Object objQ9 = c7639sQ.Q();
                        if (objQ9 == c6536oI) {
                            objQ9 = new C6201n3(interfaceC6123mk20, interfaceC6123mk1, 8);
                            c7639sQ.l0(objQ9);
                        }
                        c7639sQ.r(false);
                        IH.i(str6, (InterfaceC0139Bi0) objQ9, interfaceC3170bi1D6, false, false, null, AbstractC5224jP.k, null, null, null, null, null, null, false, c0412Dy2, c9476zG4, null, true, 0, 0, null, null, c7639sQ, 1573296, 12779520, 0, 4014008);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f6));
                        IH.c(new C2133Un(wu, interfaceC6123mk9, applicationContext, interfaceC6123mk18, interfaceC6123mk23, interfaceC6123mk20, interfaceC6123mk11, interfaceC6123mk1, interfaceC6123mk8, context), d.d(c2527Yh3, 0.86f), !c(interfaceC6123mk9) && (AbstractC8011tn2.o((String) interfaceC6123mk23.getValue()) ^ true) && ((String) interfaceC6123mk20.getValue()).length() >= 6, null, null, null, null, null, null, AbstractC5224jP.l, c7639sQ, 805306416, 504);
                        z = false;
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-461016858);
                        IH.c(new FR(wu, interfaceC6123mk9, applicationContext, interfaceC6123mk18, context, interfaceC6123mk21, interfaceC6123mk22), d.d(c2527Yh3, 0.86f), !c(interfaceC6123mk9) && (AbstractC8011tn2.o((String) interfaceC6123mk18.getValue()) ^ true), null, null, null, null, null, null, AbstractC5224jP.i, c7639sQ, 805306416, 504);
                        c7639sQ.r(false);
                        i6 = 10;
                        interfaceC6123mk1 = interfaceC6123mk22;
                        z = false;
                    }
                    c7639sQ.r(z);
                    c7639sQ2 = c7639sQ;
                    c2527Yh1 = c2527Yh3;
                    i5 = i6;
                    interfaceC6123mk2 = interfaceC6123mk9;
                    interfaceC6123mk3 = interfaceC6123mk8;
                } else if (iOrdinal != 4) {
                    c7639sQ.b0(-457371320);
                    c7639sQ.r(false);
                    c2527Yh1 = c2527Yh3;
                    lr3 = lr3;
                    i5 = 10;
                    interfaceC6123mk3 = interfaceC6123mk8;
                    c7639sQ2 = c7639sQ;
                    i7 = i7;
                    interfaceC6123mk1 = interfaceC6123mk10;
                    interfaceC6123mk2 = interfaceC6123mk9;
                } else {
                    c7639sQ.b0(-458208661);
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_applock_rec_new_intro, c7639sQ);
                    ZA2 za2J4 = c6536oI2.J();
                    C4506gi.a.a();
                    lr3 = lr3;
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2J4, c7639sQ, 0, 0, 65018);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f3));
                    MD1.b(c(interfaceC6123mk9), new C7599sG(wu, interfaceC6123mk9, applicationContext, interfaceC0035Ai0, context, interfaceC6123mk11, interfaceC6123mk10), false, c7639sQ, 0);
                    c7639sQ.r(false);
                    i7 = i;
                    interfaceC6123mk3 = interfaceC6123mk8;
                    interfaceC6123mk1 = interfaceC6123mk10;
                    interfaceC6123mk2 = interfaceC6123mk9;
                    i5 = 10;
                    c2527Yh1 = c2527Yh3;
                    c7639sQ2 = c7639sQ;
                }
                c7639sQ2 = c7639sQ3;
                c2527Yh1 = c2527Yh2;
                interfaceC6123mk3 = interfaceC6123mk4;
                i5 = 10;
            } else {
                lr3 = lr3;
                i7 = i7;
                interfaceC6123mk1 = interfaceC6123mk10;
                interfaceC6123mk2 = interfaceC6123mk9;
                c7639sQ.b0(-467485163);
                String strI5 = AbstractC5952m63.i(R.string.settings_safety_applock_rec_intro, c7639sQ);
                ZA2 za2J5 = c6536oI2.J();
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2J5, c7639sQ, 0, 0, 65018);
                String strD = PU1.d(c2527Yh3, 16, c7639sQ, R.string.settings_safety_applock_finger_title, c7639sQ);
                String strI6 = AbstractC5952m63.i(R.string.settings_safety_applock_finger_sub, c7639sQ);
                String strI7 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ);
                c7639sQ.b0(-430707807);
                if (((Boolean) interfaceC6123mk14.getValue()).booleanValue()) {
                    f = 0.86f;
                    IH.c(new C1509On(context, strD, strI6, strI7, wu, interfaceC6123mk11, interfaceC6123mk1, applicationContext, interfaceC6123mk8), d.d(c2527Yh3, 0.86f), false, null, null, null, null, null, null, AbstractC5224jP.a, c7639sQ, 805306416, 508);
                    i3 = 10;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, 10));
                } else {
                    f = 0.86f;
                    i3 = 10;
                }
                c7639sQ.r(false);
                c7639sQ.b0(-430687876);
                if (((Boolean) interfaceC6123mk12.getValue()).booleanValue()) {
                    c7639sQ.b0(-430686180);
                    Object objQ10 = c7639sQ.Q();
                    if (objQ10 == c6536oI) {
                        objQ10 = new C6643oh(interfaceC6123mk1, interfaceC6123mk8, 12);
                        c7639sQ.l0(objQ10);
                    }
                    c7639sQ.r(false);
                    i4 = i3;
                    IH.g((InterfaceC0035Ai0) objQ10, d.d(c2527Yh3, f), false, null, null, null, null, null, null, AbstractC5224jP.b, c7639sQ, 805306422, 508);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, i4));
                } else {
                    i4 = i3;
                }
                Object objI11 = AbstractC9355yo2.i(-430676420, c7639sQ, false);
                if (objI11 == c6536oI) {
                    objI11 = new C6643oh(interfaceC6123mk1, interfaceC6123mk8, 13);
                    c7639sQ.l0(objI11);
                }
                c7639sQ.r(false);
                IH.g((InterfaceC0035Ai0) objI11, d.d(c2527Yh3, 0.86f), false, null, null, null, null, null, null, AbstractC5224jP.c, c7639sQ, 805306422, 508);
                c7639sQ.b0(-430669794);
                if (!((Boolean) interfaceC6123mk13.getValue()).booleanValue()) {
                    String strD2 = PU1.d(c2527Yh3, 4, c7639sQ, R.string.settings_safety_applock_rec_not_linked, c7639sQ);
                    ZA2 za2R = C6536oI.R();
                    c4506gi.a();
                    DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65018);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f2));
                c7639sQ2 = c7639sQ;
                c2527Yh1 = c2527Yh3;
                i5 = i4;
                interfaceC6123mk3 = interfaceC6123mk8;
                AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_applock_rec_last_resort, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
                c7639sQ2.r(false);
            }
            String str7 = (String) interfaceC6123mk1.getValue();
            c7639sQ2.b0(-430395184);
            if (str7 != null) {
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, i5));
                ZA2 za2M = c6536oI2.M();
                if (((LR2) interfaceC6123mk3.getValue()) == LR2.R) {
                    C4506gi.a.a();
                    j = C4506gi.c().q;
                } else {
                    C4506gi.a.a();
                    j = C4506gi.c().o;
                }
                DA2.b(str7, null, j, 0L, null, C1794Rg0.U, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2M, c7639sQ, 196608, 0, 64986);
            }
            if (((LR2) AbstractC6494o8.h(c7639sQ2, false, -430386948, interfaceC6123mk3)) != lr3) {
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 12));
                c7639sQ2.b0(-430383940);
                boolean z3 = (i8 & 112) == 32;
                Object objQ11 = c7639sQ.Q();
                if (z3 || objQ11 == c6536oI) {
                    objQ11 = new C1566Pb0(interfaceC0035Ai1, interfaceC6123mk1, interfaceC6123mk3, 2);
                    c7639sQ2.l0(objQ11);
                }
                c7639sQ2.r(false);
                AbstractC6905pf3.c((InterfaceC0035Ai0) objQ11, null, !c(interfaceC6123mk2), null, null, null, null, null, null, AbstractC5224jP.m, c7639sQ, 805306368, 506);
            }
            c7639sQ2.r(false);
            c7639sQ2.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(interfaceC0035Ai0, interfaceC0035Ai1, i7, 9);
        }
    }

    public static final boolean c(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final void d(EnumC4161fQ2 enumC4161fQ2, C0761Hh2 c0761Hh2, C7038q92 c7038q92, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1372636995);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC4161fQ2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c0761Hh2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c7038q92) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(interfaceC3170bi1, 1.0f);
            float f = AbstractC7156qc1.d;
            float f2 = AbstractC7156qc1.c;
            AbstractC4743hb3.b(interfaceC3170bi1D, null, null, 0L, null, 0.0f, new C2175Ux1(f, f2, f, f2), ZF2.m(-1964274957, c7639sQ, new RT2(enumC4161fQ2, c0761Hh2, c7038q92)), c7639sQ, 14155776, 62);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8(enumC4161fQ2, c0761Hh2, c7038q92, interfaceC3170bi1, i);
        }
    }

    public static final void e(EnumC4161fQ2 enumC4161fQ2, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1987045636);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC4161fQ2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            A03.e(c7639sQ, new C3893eQ2(context, enumC4161fQ2, null), enumC4161fQ2);
            d(enumC4161fQ2, new C0761Hh2(context, enumC4161fQ2, AbstractC7837t83.g(new I2(6), new C2080Tz2(14, context, enumC4161fQ2), c7639sQ, 8), 17), new C7038q92(23, context, enumC4161fQ2), interfaceC3170bi1, c7639sQ, (i3 & 14) | ((i3 << 6) & 7168));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(enumC4161fQ2, interfaceC3170bi1, i, 16);
        }
    }

    public static final void f(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final String g(Context context, EnumC3086bP1 enumC3086bP1) {
        int i;
        switch (enumC3086bP1.ordinal()) {
            case 0:
                i = R.string.settings_safety_applock_rec_ok;
                break;
            case 1:
                i = R.string.settings_safety_applock_rec_other_account;
                break;
            case 2:
                i = R.string.settings_safety_applock_rec_wrong;
                break;
            case 3:
                i = R.string.settings_safety_applock_rec_offline;
                break;
            case 4:
                i = R.string.settings_safety_applock_rec_server;
                break;
            case 5:
                i = R.string.settings_safety_applock_rec_busy;
                break;
            case 6:
                i = R.string.settings_safety_applock_rec_not_linked;
                break;
            default:
                throw new C6288nN();
        }
        return AbstractC8765wc3.h(context, i, new Object[0]);
    }

    public static final void h(WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, String str) {
        interfaceC6123mk1.setValue(str);
        interfaceC6123mk2.setValue(null);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("APPLOCK recovery proved via=".concat(str));
        AbstractC5030if3.f(wu, null, 0, new C5494kP1(context, null), 3);
        interfaceC6123mk3.setValue(LR2.S);
    }

    public static C4031ex i(InterfaceC3496cx interfaceC3496cx) {
        C3229bx c3229bx = new C3229bx();
        c3229bx.c = new C5782lU1();
        C4031ex c4031ex = new C4031ex(c3229bx);
        c3229bx.b = c4031ex;
        c3229bx.a = interfaceC3496cx.getClass();
        try {
            Object objS = interfaceC3496cx.s(c3229bx);
            if (objS != null) {
                c3229bx.a = objS;
            }
        } catch (Exception e) {
            c4031ex.P.j(e);
        }
        return c4031ex;
    }

    public static final long j(long j) {
        int iRound = Math.round(C1935Sp1.e(j));
        return (((long) Math.round(C1935Sp1.f(j))) & 4294967295L) | (((long) iRound) << 32);
    }
}
