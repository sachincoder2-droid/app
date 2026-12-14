package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.c;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class U7 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U7(C4084f8 c4084f8, C5412k6 c5412k6) {
        super(2);
        this.P = 1;
        C6724p01 c6724p01 = C6724p01.p0;
        this.Q = c4084f8;
        this.R = c5412k6;
        this.S = c6724p01;
    }

    public static final void c(WU wu, C5398k30 c5398k30, C3454cm1 c3454cm1, String str) {
        C2544Yl2 c2544Yl2 = MayaForegroundService.e7;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        m(wu, c5398k30, c3454cm1, str);
    }

    public static final void e(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, String str2) {
        AbstractC5030if3.f(wu, null, 0, new C6992q01(c5398k30, null), 3);
        if (AbstractC2894ag3.b(str, str2)) {
            return;
        }
        c3454cm1.i(C6724p01.R, str2);
    }

    /* JADX WARN: Code duplicated, block: B:201:0x08af  */
    /* JADX WARN: Code duplicated, block: B:203:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:204:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:206:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:207:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:211:0x0914  */
    /* JADX WARN: Code duplicated, block: B:213:0x091a  */
    /* JADX WARN: Code duplicated, block: B:214:0x091d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0920  */
    /* JADX WARN: Code duplicated, block: B:218:0x0932  */
    /* JADX WARN: Code duplicated, block: B:219:0x0937  */
    /* JADX WARN: Code duplicated, block: B:222:0x0942  */
    /* JADX WARN: Code duplicated, block: B:223:0x0945  */
    /* JADX WARN: Code duplicated, block: B:225:0x0948  */
    /* JADX WARN: Code duplicated, block: B:226:0x094f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0953  */
    /* JADX WARN: Code duplicated, block: B:229:0x0958  */
    /* JADX WARN: Code duplicated, block: B:231:0x095c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0961  */
    /* JADX WARN: Code duplicated, block: B:234:0x0964  */
    /* JADX WARN: Code duplicated, block: B:237:0x096a  */
    /* JADX WARN: Code duplicated, block: B:238:0x096f  */
    /* JADX WARN: Code duplicated, block: B:240:0x098c  */
    /* JADX WARN: Code duplicated, block: B:246:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:249:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:255:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:261:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:263:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:269:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:272:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:275:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:278:0x0b39 A[LOOP:1: B:273:0x0b2e->B:278:0x0b39, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x0b6a  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b8e  */
    /* JADX WARN: Code duplicated, block: B:289:0x0ba6  */
    /* JADX WARN: Code duplicated, block: B:300:0x0bfb  */
    /* JADX WARN: Code duplicated, block: B:314:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:317:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:320:0x0b40 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x0b36 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0326  */
    private final Object f(Object obj, Object obj2) {
        boolean z;
        String str;
        Object obj3;
        EnumC4104fC1 enumC4104fC1E;
        Context context;
        int i;
        boolean z2;
        boolean z3;
        Context context2;
        InterfaceC4174fU interfaceC4174fU;
        C2544Yl2 c2544Yl2;
        InterfaceC6123mk1 interfaceC6123mk1F;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk1;
        boolean zG;
        Object objQ2;
        InterfaceC4174fU interfaceC4174fU2;
        Object objQ3;
        C2527Yh1 c2527Yh1;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int iL;
        AB1 ab1B;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0A;
        MP mpB;
        InterfaceC6123mk1 interfaceC6123mk1F2;
        Object objQ4;
        C8322uy1 c8322uy1;
        C4665hI2 c4665hI2;
        InterfaceC6123mk1 interfaceC6123mk1F3;
        boolean zG2;
        Object objQ5;
        Context baseContext;
        Activity activity;
        List listB;
        EnumC1798Rh0 enumC1798Rh0A;
        int iH;
        B0 b0;
        String string;
        C5920m01 c5920m01;
        C5920m01 c5920m02;
        String str2;
        C5920m01 c5920m03;
        C5920m01 c5920m04;
        String strB;
        String str3;
        List listA;
        String str4;
        AbstractC2439Xl1 abstractC2439Xl1;
        String str5;
        int i2 = 12;
        int i3 = 10;
        int i4 = 11;
        int i5 = 1;
        int i6 = 0;
        C7639sQ c7639sQ = (C7639sQ) obj;
        int iIntValue = ((Number) obj2).intValue() & 11;
        UG2 ug2 = UG2.a;
        if (iIntValue == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            WM0 wm0 = (WM0) this.Q;
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(wm0.g, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F5 = I2.f(wm0.s, c7639sQ);
            c7639sQ.b0(18094415);
            Object objQ6 = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            Object obj4 = objQ6;
            if (objQ6 == c6536oI) {
                W82 w82 = new W82();
                w82.a = null;
                c7639sQ.l0(w82);
                obj4 = w82;
            }
            W82 w83 = (W82) obj4;
            c7639sQ.r(false);
            XM0 xm0 = w83.a;
            XM0 xm1 = (XM0) interfaceC6123mk1F4.getValue();
            if (xm1 != XM0.O) {
                xm0 = xm1;
            }
            w83.a = xm0;
            boolean z4 = xm0 == XM0.Q;
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == c6536oI) {
                objQ7 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ7).O;
            c7639sQ.b0(18111951);
            if (xm0 == null) {
                A03.e(c7639sQ, new YY0(wm0, null), ug2);
                AbstractC8331v01.h(null, c7639sQ, 0, 1);
                c7639sQ.r(false);
            } else {
                c7639sQ.r(false);
                c7639sQ.b0(18141163);
                if (xm0 == XM0.T) {
                    AbstractC8331v01.i((String) interfaceC6123mk1F5.getValue(), new C5801lZ0(wu, wm0, i6), c7639sQ, 0);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.r(false);
                    c7639sQ.b0(18151576);
                    if (xm0 != XM0.S) {
                        c7639sQ.r(false);
                        C7204qm2 c7204qm2 = AndroidCompositionLocals_androidKt.b;
                        Context context3 = (Context) c7639sQ.l(c7204qm2);
                        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, new DV0(context3, i3), c7639sQ, 8, 6);
                        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, new C1833Rq(i2, interfaceC6123mk2, context3), c7639sQ, 8, 6);
                        c7639sQ.b0(18300176);
                        Object objQ8 = c7639sQ.Q();
                        if (objQ8 == c6536oI) {
                            objQ8 = new C1396Nk2();
                            c7639sQ.l0(objQ8);
                        }
                        C1396Nk2 c1396Nk2 = (C1396Nk2) objQ8;
                        c7639sQ.r(false);
                        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, EZ0.T, c7639sQ, 3080, 6);
                        c7639sQ.b0(18307797);
                        if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                            Object[] objArr = new Object[0];
                            c7639sQ.b0(18313374);
                            boolean zG3 = c7639sQ.g(interfaceC6123mk3);
                            Object objQ9 = c7639sQ.Q();
                            if (zG3 || objQ9 == c6536oI) {
                                objQ9 = new YS0(interfaceC6123mk3, 15);
                                c7639sQ.l0(objQ9);
                            }
                            c7639sQ.r(false);
                            boolean zBooleanValue = ((Boolean) AbstractC6374ng3.d(objArr, null, (InterfaceC0035Ai0) objQ9, c7639sQ, 8, 6)).booleanValue();
                            C1833Rq c1833Rq = new C1833Rq(i4, interfaceC6123mk3, context3);
                            c7639sQ.b0(18325042);
                            boolean zG4 = c7639sQ.g(interfaceC6123mk2) | c7639sQ.g(interfaceC6123mk4);
                            Object objQ10 = c7639sQ.Q();
                            if (zG4 || objQ10 == c6536oI) {
                                objQ10 = new C6643oh(interfaceC6123mk2, interfaceC6123mk4, 8);
                                c7639sQ.l0(objQ10);
                            }
                            c7639sQ.r(false);
                            AbstractC6230n83.b(c1396Nk2, (S72) this.R, zBooleanValue, c1833Rq, (InterfaceC0035Ai0) objQ10, c7639sQ, 70);
                            c7639sQ.r(false);
                            return ug2;
                        }
                        c7639sQ.r(false);
                        Context context4 = (Context) c7639sQ.l(c7204qm2);
                        c7639sQ.b0(18360331);
                        Object objQ11 = c7639sQ.Q();
                        C0715Gw0 c0715Gw0 = C8682wI2.m;
                        if (objQ11 == c6536oI) {
                            objQ11 = c0715Gw0.k(context4);
                            c7639sQ.l0(objQ11);
                        }
                        C8682wI2 c8682wI2 = (C8682wI2) objQ11;
                        c7639sQ.r(false);
                        InterfaceC6123mk1 interfaceC6123mk1F6 = I2.f(c8682wI2.d, c7639sQ);
                        C4665hI2 c4665hI3 = (C4665hI2) interfaceC6123mk1F6.getValue();
                        boolean z5 = (c4665hI3 != null && c4665hI3.f) || xm0 == XM0.U;
                        A03.e(c7639sQ, new C5652l01(xm0, c8682wI2, null), xm0);
                        AbstractC8274um1[] abstractC8274um1Arr = new AbstractC8274um1[0];
                        c7639sQ.c0(-312215566);
                        Context context5 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                        Object[] objArrCopyOf = Arrays.copyOf(abstractC8274um1Arr, abstractC8274um1Arr.length);
                        C7884tK0 c7884tK0 = C7884tK0.T;
                        C6742p4 c6742p4 = new C6742p4(context5, 12);
                        YJ1 yj1 = AbstractC3389cY1.a;
                        C3454cm1 c3454cm1 = (C3454cm1) AbstractC6374ng3.d(objArrCopyOf, new YJ1(16, c7884tK0, c6742p4), new DV0(context5, 20), c7639sQ, 72, 4);
                        for (AbstractC8274um1 abstractC8274um1 : abstractC8274um1Arr) {
                            c3454cm1.v.a(abstractC8274um1);
                        }
                        c7639sQ.r(false);
                        C5398k30 c5398k30F = AbstractC7203qm1.f(c7639sQ);
                        Object objQ12 = c7639sQ.Q();
                        if (objQ12 == c6536oI) {
                            objQ12 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                        }
                        WU wu2 = ((DQ) objQ12).O;
                        c7639sQ.c0(-120375203);
                        InterfaceC6123mk1 interfaceC6123mk1A = T03.a(c3454cm1.D, null, null, c7639sQ, 56, 2);
                        c7639sQ.r(false);
                        C1192Ll1 c1192Ll1 = (C1192Ll1) interfaceC6123mk1A.getValue();
                        String str6 = (c1192Ll1 == null || (abstractC2439Xl1 = c1192Ll1.P) == null || (str5 = abstractC2439Xl1.V) == null) ? "home" : str5;
                        C1381Nh c1381Nh = C1381Nh.O;
                        InterfaceC6123mk1 interfaceC6123mk1F7 = I2.f(C1381Nh.U, c7639sQ);
                        if (((Number) interfaceC6123mk1F7.getValue()).intValue() < 0 || !c1381Nh.j()) {
                            z = false;
                        } else {
                            C5571kh c5571kh = (C5571kh) AbstractC5839lh.a.get(str6);
                            if ((c5571kh != null ? c5571kh.a : 0) != 3) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        boolean z6 = ((Number) interfaceC6123mk1F7.getValue()).intValue() >= 0 && c1381Nh.d();
                        GD0 gd0 = MayaForegroundService.T5;
                        InterfaceC6123mk1 interfaceC6123mk1F8 = I2.f(MayaForegroundService.n7, c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F9 = I2.f(MayaForegroundService.k6, c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F10 = I2.f(MayaForegroundService.C7, c7639sQ);
                        c7639sQ.b0(18428013);
                        if (!((List) interfaceC6123mk1F10.getValue()).isEmpty()) {
                            int i7 = 3;
                            str = str6;
                            obj3 = "home";
                            Q93.a(EZ0.S, ZF2.m(1113161479, c7639sQ, new C6762p8((Context) c7639sQ.l(c7204qm2), i7)), null, PO.c, null, PO.d, ZF2.m(-2000956702, c7639sQ, new C2289Wa(interfaceC6123mk1F10, i7)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                        } else {
                            str = str6;
                            obj3 = "home";
                        }
                        c7639sQ.r(false);
                        S72 s72 = (S72) this.R;
                        InterfaceC6123mk1 interfaceC6123mk1D = I2.d(new C7555s6(s72.f, 7), "maya", c7639sQ, 56);
                        boolean z7 = (((EnumC5004ia1) interfaceC6123mk1F9.getValue()) == EnumC5004ia1.O || ((EnumC5004ia1) interfaceC6123mk1F9.getValue()) == EnumC5004ia1.S) ? false : true;
                        if (z7) {
                            enumC4104fC1E = (EnumC4104fC1) interfaceC6123mk1F8.getValue();
                        } else {
                            C8128uE0 c8128uE0 = EnumC4104fC1.P;
                            String str7 = (String) interfaceC6123mk1D.getValue();
                            c8128uE0.getClass();
                            enumC4104fC1E = C8128uE0.e(str7);
                        }
                        EnumC4104fC1 enumC4104fC1 = enumC4104fC1E;
                        long j = AbstractC4743hb3.d(enumC4104fC1).a;
                        Context context6 = (Context) c7639sQ.l(c7204qm2);
                        c7639sQ.b0(18496490);
                        Object objQ13 = c7639sQ.Q();
                        if (objQ13 == c6536oI) {
                            objQ13 = c0715Gw0.k(context6);
                            c7639sQ.l0(objQ13);
                        }
                        C8682wI2 c8682wI3 = (C8682wI2) objQ13;
                        c7639sQ.r(false);
                        InterfaceC6123mk1 interfaceC6123mk1F11 = I2.f(c8682wI3.d, c7639sQ);
                        c7639sQ.b0(18505802);
                        Object objQ14 = c7639sQ.Q();
                        if (objQ14 == c6536oI) {
                            objQ14 = C9354yo1.k.i(context6);
                            c7639sQ.l0(objQ14);
                        }
                        C9354yo1 c9354yo1 = (C9354yo1) objQ14;
                        c7639sQ.r(false);
                        InterfaceC6123mk1 interfaceC6123mk1F12 = I2.f(c9354yo1.h, c7639sQ);
                        c7639sQ.b0(18521549);
                        Object objQ15 = c7639sQ.Q();
                        H53 h53 = H53.Y;
                        if (objQ15 == c6536oI) {
                            objQ15 = T03.h(Boolean.FALSE, h53);
                            c7639sQ.l0(objQ15);
                        }
                        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ15;
                        c7639sQ.r(false);
                        GM1 gm1 = AbstractC8176uQ0.a;
                        A03.e(c7639sQ, new OY0((InterfaceC6289nN0) c7639sQ.l(gm1), context6, interfaceC6123mk5, null), ug2);
                        boolean z8 = str.equals(obj3) || str.equals("scanner") || str.equals("yaadein") || str.equals("chat");
                        J52 j52 = J52.a;
                        InterfaceC6123mk1 interfaceC6123mk1F13 = I2.f(J52.c, c7639sQ);
                        I52 i52 = (I52) interfaceC6123mk1F13.getValue();
                        Long lValueOf = i52 != null ? Long.valueOf(i52.c) : null;
                        c7639sQ.b0(18568551);
                        boolean zG5 = c7639sQ.g(interfaceC6123mk1F13);
                        boolean z9 = z4;
                        Object objQ16 = c7639sQ.Q();
                        if (zG5 || objQ16 == c6536oI) {
                            objQ16 = new PY0(interfaceC6123mk1F13, null);
                            c7639sQ.l0(objQ16);
                        }
                        c7639sQ.r(false);
                        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ16, lValueOf);
                        A03.f(Boolean.valueOf(c5398k30F.c()), Boolean.valueOf(str.equals("settings")), new RY0(c5398k30F, str, wu2, context6, null), c7639sQ);
                        c7639sQ.b0(18596970);
                        Object objQ17 = c7639sQ.Q();
                        if (objQ17 == c6536oI) {
                            objQ17 = T03.h("", h53);
                            c7639sQ.l0(objQ17);
                        }
                        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objQ17;
                        Object objI = AbstractC9355yo2.i(18600522, c7639sQ, false);
                        if (objI == c6536oI) {
                            objI = T03.h("", h53);
                            c7639sQ.l0(objI);
                        }
                        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI;
                        Object objI2 = AbstractC9355yo2.i(18603849, c7639sQ, false);
                        if (objI2 == c6536oI) {
                            objI2 = AbstractC7896tN0.f(0, h53, c7639sQ);
                        }
                        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI2;
                        c7639sQ.r(false);
                        A03.e(c7639sQ, new SY0((S72) this.R, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk8, null), ug2);
                        A03.e(c7639sQ, new TY0(context6, null), ug2);
                        A03.e(c7639sQ, new UY0(c8682wI3, context6, null), ug2);
                        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(gm1);
                        A03.a(interfaceC6289nN0, new C7081qK0(interfaceC6289nN0, wu2, c9354yo1, 6), c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F14 = I2.f(MayaForegroundService.f7, c7639sQ);
                        Boolean bool = (Boolean) interfaceC6123mk1F14.getValue();
                        bool.getClass();
                        A03.f(bool, Boolean.valueOf(((C1192Ll1) interfaceC6123mk1A.getValue()) != null), new WY0(null, wu2, c5398k30F, interfaceC6123mk1F14, c3454cm1, str), c7639sQ);
                        Boolean bool2 = (Boolean) interfaceC6123mk1F14.getValue();
                        bool2.getClass();
                        A03.f(bool2, str, new XY0(null, wu2, c5398k30F, interfaceC6123mk1F14, c3454cm1, str), c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F15 = I2.f(MayaForegroundService.C6, c7639sQ);
                        Boolean bool3 = (Boolean) interfaceC6123mk1F15.getValue();
                        bool3.getClass();
                        A03.f(bool3, Boolean.valueOf(((C1192Ll1) interfaceC6123mk1A.getValue()) != null), new C2857aZ0(null, wu2, c5398k30F, interfaceC6123mk1F15, c3454cm1, str), c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F16 = I2.f(MayaForegroundService.F6, c7639sQ);
                        A03.e(c7639sQ, new C3125bZ0(str, interfaceC6123mk1F16, (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, EZ0.U, c7639sQ, 3080, 6), wu2, c3454cm1, c5398k30F, null), Integer.valueOf(((Number) interfaceC6123mk1F16.getValue()).intValue()));
                        c7639sQ.b0(18881806);
                        Object objQ18 = c7639sQ.Q();
                        if (objQ18 == c6536oI) {
                            context = context6;
                            objQ18 = C5730lH1.Y.k(context);
                            c7639sQ.l0(objQ18);
                        } else {
                            context = context6;
                        }
                        C5730lH1 c5730lH1 = (C5730lH1) objQ18;
                        c7639sQ.r(false);
                        A03.e(c7639sQ, new C3392cZ0(c5730lH1, c3454cm1, null), c5730lH1);
                        c7639sQ.b0(18904377);
                        boolean zG6 = c7639sQ.g(c3454cm1);
                        Object objQ19 = c7639sQ.Q();
                        if (zG6 || objQ19 == c6536oI) {
                            objQ19 = new VZ0(c3454cm1, 1);
                            c7639sQ.l0(objQ19);
                        }
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ19;
                        c7639sQ.r(false);
                        Boolean boolValueOf = Boolean.valueOf(z);
                        c7639sQ.b0(18921121);
                        boolean z10 = z;
                        boolean zH = c7639sQ.h(z10) | c7639sQ.g(str);
                        Object objQ20 = c7639sQ.Q();
                        if (zH || objQ20 == c6536oI) {
                            objQ20 = new C3660dZ0(null, str, z10);
                            c7639sQ.l0(objQ20);
                        }
                        c7639sQ.r(false);
                        A03.f(str, boolValueOf, (InterfaceC0555Fi0) objQ20, c7639sQ);
                        A03.f(str, Integer.valueOf(((Number) interfaceC6123mk1F7.getValue()).intValue()), new C3927eZ0(null, (Context) c7639sQ.l(c7204qm2), str), c7639sQ);
                        C7324rE0 c7324rE0 = MainActivity.n0;
                        InterfaceC6123mk1 interfaceC6123mk1F17 = I2.f(MainActivity.q0, c7639sQ);
                        A03.g((String) interfaceC6123mk1F17.getValue(), Boolean.valueOf(((C1192Ll1) interfaceC6123mk1A.getValue()) != null), Integer.valueOf(((Number) interfaceC6123mk1F7.getValue()).intValue()), new C4195fZ0(null, wu2, c5398k30F, interfaceC6123mk1F17, c3454cm1, str), c7639sQ);
                        A03.e(c7639sQ, new C4463gZ0(c3454cm1, wu2, str, c5398k30F, null), ug2);
                        InterfaceC6123mk1 interfaceC6123mk1F18 = I2.f(MayaForegroundService.u7, c7639sQ);
                        Boolean bool4 = (Boolean) interfaceC6123mk1F18.getValue();
                        bool4.getClass();
                        A03.f(bool4, Boolean.valueOf(((C1192Ll1) interfaceC6123mk1A.getValue()) != null), new C4731hZ0(null, wu2, c5398k30F, interfaceC6123mk1F18, c3454cm1, str), c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F19 = I2.f(AbstractC7065qG0.c, c7639sQ);
                        A03.f((String) interfaceC6123mk1F19.getValue(), Boolean.valueOf(((C1192Ll1) interfaceC6123mk1A.getValue()) != null), new C5265jZ0(c3454cm1, interfaceC6123mk1F19, context, wu2, str, c5398k30F, null), c7639sQ);
                        InterfaceC6123mk1 interfaceC6123mk1F20 = I2.f(MayaForegroundService.y7, c7639sQ);
                        c7639sQ.b0(19124237);
                        if (((EnumC0226Ce) interfaceC6123mk1F20.getValue()) != EnumC0226Ce.O) {
                            i = 384;
                            Pa3.a((EnumC0226Ce) interfaceC6123mk1F20.getValue(), new C5533kZ0(wu2, str, c3454cm1, c5398k30F, 0), c7639sQ, 384);
                        } else {
                            i = 384;
                        }
                        c7639sQ.u();
                        InterfaceC6123mk1 interfaceC6123mk1F21 = I2.f(MayaForegroundService.A7, c7639sQ);
                        c7639sQ.b0(19148712);
                        if (((EnumC8815wn2) interfaceC6123mk1F21.getValue()) != EnumC8815wn2.O) {
                            G03.a((EnumC8815wn2) interfaceC6123mk1F21.getValue(), new C5533kZ0(wu2, str, c3454cm1, c5398k30F, 1), c7639sQ, i);
                        }
                        c7639sQ.u();
                        InterfaceC6123mk1 interfaceC6123mk1F22 = I2.f(MayaForegroundService.H7, c7639sQ);
                        c7639sQ.b0(19170231);
                        if (((Boolean) interfaceC6123mk1F22.getValue()).booleanValue()) {
                            C4423gP0 c4423gP0 = AbstractC4691hP0.a;
                            I63.a(AbstractC4691hP0.a.c / 60000, new DV0(context, 4), c7639sQ, i);
                        }
                        c7639sQ.u();
                        InterfaceC6123mk1 interfaceC6123mk1F23 = I2.f(MayaForegroundService.r7, c7639sQ);
                        c7639sQ.b0(19229248);
                        Object objQ21 = c7639sQ.Q();
                        if (objQ21 == c6536oI) {
                            objQ21 = R03.d(0);
                            c7639sQ.l0(objQ21);
                        }
                        C8322uy1 c8322uy2 = (C8322uy1) objQ21;
                        c7639sQ.u();
                        A03.e(c7639sQ, new C6069mZ0(interfaceC6123mk1F23, s72, c8322uy2, null), h(interfaceC6123mk1F23).a());
                        char c = C0.a;
                        C9401z0 c9401z0H = h(interfaceC6123mk1F23);
                        if (c9401z0H.a != EnumC1798Rh0.O && (!AbstractC8011tn2.o(c9401z0H.b))) {
                            z2 = z9;
                            z3 = C0.a(c9401z0H, z2) ? false : true;
                            A03.f(h(interfaceC6123mk1F23), Boolean.valueOf(z3), new C6337nZ0(z3, context, interfaceC6123mk1F23, c8322uy2, null), c7639sQ);
                            c7639sQ.b0(19272349);
                            if (z3) {
                                listB = C0.b(h(interfaceC6123mk1F23).a(), z2);
                                enumC1798Rh0A = h(interfaceC6123mk1F23).a();
                                iH = c8322uy2.h();
                                if (C0.b(enumC1798Rh0A, z2).contains(A0.P)) {
                                    if (iH > 0) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(C0.a);
                                        sb.append(iH);
                                        string = sb.toString();
                                    } else {
                                        string = null;
                                    }
                                    b0 = new B0(string, C0.b);
                                } else {
                                    b0 = null;
                                }
                                EnumC1798Rh0 enumC1798Rh0A2 = h(interfaceC6123mk1F23).a();
                                c5920m01 = new C5920m01(context, enumC1798Rh0A2, 1);
                                c5920m02 = new C5920m01(context, enumC1798Rh0A2, 0);
                                switch (h(interfaceC6123mk1F23).a().ordinal()) {
                                    case 0:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                        str2 = "Maya cannot start right now";
                                        break;
                                    case 1:
                                        str2 = "Today's free minutes are used up";
                                        break;
                                    case 2:
                                        str2 = "Free mode is switched off";
                                        break;
                                    default:
                                        throw new C6288nN();
                                }
                                String str8 = h(interfaceC6123mk1F23).b;
                                if (listB.contains(A0.O)) {
                                    c5920m03 = c5920m01;
                                } else {
                                    c5920m03 = null;
                                }
                                if (listB.contains(A0.P)) {
                                    c5920m04 = c5920m02;
                                } else {
                                    c5920m04 = null;
                                }
                                if (b0 != null) {
                                    strB = b0.b();
                                } else {
                                    strB = null;
                                }
                                if (b0 != null) {
                                    str3 = "One-time payment. Yours for life.";
                                } else {
                                    str3 = null;
                                }
                                if (b0 != null) {
                                    listA = b0.a();
                                } else {
                                    listA = null;
                                }
                                if (listA == null) {
                                    listA = Q50.O;
                                }
                                List list = listA;
                                if (b0 != null) {
                                    str4 = "You can pay from any phone or computer. You get a license key. Type it here.";
                                } else {
                                    str4 = null;
                                }
                                String str9 = str2;
                                context2 = context;
                                Y73.a(str8, new DV0(context, 5), str9, c5920m03, c5920m04, strB, str3, list, str4, c7639sQ, 16777216);
                            } else {
                                context2 = context;
                            }
                            c7639sQ.u();
                            c7639sQ.b0(19366768);
                            if (z3 || h(interfaceC6123mk1F23).a() != EnumC1798Rh0.V) {
                                interfaceC4174fU = null;
                            } else {
                                interfaceC4174fU = null;
                                A03.e(c7639sQ, new C7141qZ0(context2, (InterfaceC6289nN0) c7639sQ.l(gm1), null), ug2);
                            }
                            c7639sQ.u();
                            A03.f(h(interfaceC6123mk1F23), Boolean.valueOf(z2), new C7408rZ0(z2, context2, interfaceC6123mk1F23, interfaceC4174fU), c7639sQ);
                            c2544Yl2 = AbstractC7472rn.b;
                            interfaceC6123mk1F = I2.f(c2544Yl2, c7639sQ);
                            c7639sQ.b0(19441879);
                            objQ = c7639sQ.Q();
                            if (objQ == c6536oI) {
                                objQ = T03.h(c2544Yl2.getValue(), H53.Y);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                            c7639sQ.u();
                            Boolean bool5 = (Boolean) interfaceC6123mk1F.getValue();
                            bool5.getClass();
                            c7639sQ.b0(19447171);
                            zG = c7639sQ.g(interfaceC6123mk1F);
                            objQ2 = c7639sQ.Q();
                            if (!zG || objQ2 == c6536oI) {
                                interfaceC4174fU2 = null;
                                objQ2 = new C7676sZ0(interfaceC6123mk1F, interfaceC6123mk1, null);
                                c7639sQ.l0(objQ2);
                            } else {
                                interfaceC4174fU2 = null;
                            }
                            c7639sQ.u();
                            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, bool5);
                            c7639sQ.b0(19454515);
                            objQ3 = c7639sQ.Q();
                            if (objQ3 == c6536oI) {
                                objQ3 = new C7944tZ0(interfaceC6123mk1, interfaceC4174fU2);
                                c7639sQ.l0(objQ3);
                            }
                            c7639sQ.u();
                            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, ug2);
                            A03.e(c7639sQ, new C8212uZ0(interfaceC4174fU2, interfaceC6123mk1, interfaceC6123mk4, context2), Boolean.valueOf(l(interfaceC6123mk1)));
                            c2527Yh1 = C2527Yh1.b;
                            InterfaceC3170bi1 interfaceC3170bi1C2 = d.c(c2527Yh1);
                            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                            iL = AbstractC2904ai3.l(c7639sQ);
                            ab1B = c7639sQ.B();
                            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C2);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0A = C4962iQ.a();
                            if (c7639sQ.A() instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.E()) {
                                c7639sQ.m(c4643hD0A);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, C4962iQ.c(), interfaceC2611Zc1E);
                            Ve3.g(c7639sQ, C4962iQ.e(), ab1B);
                            mpB = C4962iQ.b();
                            if (c7639sQ.E() || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(iL))) {
                                AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C);
                            AbstractC7203qm1.c(ZF2.m(988381191, c7639sQ, new C9284yZ0(wu2, str, c3454cm1, c5398k30F, z6, interfaceC6123mk5, interfaceC6123mk1F11, interfaceC6123mk1F12)), null, c5398k30F, c5398k30F.c(), 0L, ZF2.m(1558296418, c7639sQ, new C4582h01(z2, str, enumC4104fC1, z8, c5398k30F, wu2, c3454cm1, interfaceC6123mk1F12, j, z10, interfaceC0139Bi0, (S72) this.R, (C7121qU0) ((InterfaceC0035Ai0) this.S), interfaceC6123mk6, interfaceC6123mk8, interfaceC6123mk5, context2, interfaceC6123mk7, (WM0) this.Q, z7)), c7639sQ, 196614);
                            c7639sQ.b0(1198308778);
                            if (z10) {
                                baseContext = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.c());
                                while (true) {
                                    if (baseContext instanceof ContextWrapper) {
                                        activity = null;
                                    } else if (baseContext instanceof Activity) {
                                        activity = (Activity) baseContext;
                                    } else {
                                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                                    }
                                }
                                AbstractC7693sc3.a(false, new QA0(activity, 10), c7639sQ, 0, 1);
                                AbstractC3137bb3.a(C3640dU0.t0, null, null, null, false, c7639sQ, 6, 30);
                            }
                            c7639sQ.u();
                            c7639sQ.b0(1198321283);
                            if (!l(interfaceC6123mk1)) {
                                AbstractC8331v01.h(AbstractC2456Xp2.a(c2527Yh1, ug2, new C5116j01(2, null)), c7639sQ, 0, 0);
                            }
                            c7639sQ.u();
                            c7639sQ.b0(1198343526);
                            if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                                boolean zL = l(interfaceC6123mk1);
                                c7639sQ.b0(1198348678);
                                zG2 = c7639sQ.g(interfaceC6123mk4);
                                objQ5 = c7639sQ.Q();
                                if (zG2 || objQ5 == c6536oI) {
                                    objQ5 = new YS0(interfaceC6123mk4, 14);
                                    c7639sQ.l0(objQ5);
                                }
                                c7639sQ.u();
                                AbstractC6230n83.a(c1396Nk2, zL, (InterfaceC0035Ai0) objQ5, c7639sQ, 6);
                            }
                            c7639sQ.u();
                            c7639sQ.b0(1198358351);
                            if (z5 && !AbstractC2894ag3.b(str, "license") && l(interfaceC6123mk1)) {
                                AbstractC8331v01.k((C4665hI2) interfaceC6123mk1F6.getValue(), (String) interfaceC6123mk1F5.getValue(), c7639sQ, 0);
                            }
                            c7639sQ.u();
                            interfaceC6123mk1F2 = I2.f(c8682wI2.f, c7639sQ);
                            c7639sQ.b0(1198381803);
                            objQ4 = c7639sQ.Q();
                            if (objQ4 == c6536oI) {
                                objQ4 = R03.d(0);
                                c7639sQ.l0(objQ4);
                            }
                            c8322uy1 = (C8322uy1) objQ4;
                            c7639sQ.u();
                            c4665hI2 = (C4665hI2) interfaceC6123mk1F6.getValue();
                            c7639sQ.b0(1198386267);
                            if ((((I10) interfaceC6123mk1F2.getValue()) instanceof G10) && c4665hI2 != null && !z5 && l(interfaceC6123mk1) && !AbstractC2894ag3.b(str, "license") && c8322uy1.h() != c4665hI2.a) {
                                C1591Ph1 c1591Ph1F = Ue3.f("dialog", c7639sQ);
                                A03.e(c7639sQ, new C5384k01(c8682wI2, null), Integer.valueOf(c4665hI2.a));
                                AbstractC8331v01.j(c4665hI2, c1591Ph1F, new TW0(c8682wI2, c8322uy1, c4665hI2, 3), c7639sQ, 0);
                            }
                            c7639sQ.u();
                            interfaceC6123mk1F3 = I2.f(TC0.a(), c7639sQ);
                            c7639sQ.b0(1198432806);
                            if (((Boolean) interfaceC6123mk1F3.getValue()).booleanValue()) {
                                AbstractC4911iD0.d(54, c7639sQ);
                            }
                            c7639sQ.u();
                            c7639sQ.t();
                            return ug2;
                        }
                        z2 = z9;
                        A03.f(h(interfaceC6123mk1F23), Boolean.valueOf(z3), new C6337nZ0(z3, context, interfaceC6123mk1F23, c8322uy2, null), c7639sQ);
                        c7639sQ.b0(19272349);
                        if (z3) {
                            listB = C0.b(h(interfaceC6123mk1F23).a(), z2);
                            enumC1798Rh0A = h(interfaceC6123mk1F23).a();
                            iH = c8322uy2.h();
                            if (C0.b(enumC1798Rh0A, z2).contains(A0.P)) {
                                b0 = null;
                            } else {
                                if (iH > 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(C0.a);
                                    sb2.append(iH);
                                    string = sb2.toString();
                                } else {
                                    string = null;
                                }
                                b0 = new B0(string, C0.b);
                            }
                            EnumC1798Rh0 enumC1798Rh0A3 = h(interfaceC6123mk1F23).a();
                            c5920m01 = new C5920m01(context, enumC1798Rh0A3, 1);
                            c5920m02 = new C5920m01(context, enumC1798Rh0A3, 0);
                            switch (h(interfaceC6123mk1F23).a().ordinal()) {
                                case 0:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                    str2 = "Maya cannot start right now";
                                    break;
                                case 1:
                                    str2 = "Today's free minutes are used up";
                                    break;
                                case 2:
                                    str2 = "Free mode is switched off";
                                    break;
                                default:
                                    throw new C6288nN();
                            }
                            String str10 = h(interfaceC6123mk1F23).b;
                            if (listB.contains(A0.O)) {
                                c5920m03 = c5920m01;
                            } else {
                                c5920m03 = null;
                            }
                            if (listB.contains(A0.P)) {
                                c5920m04 = c5920m02;
                            } else {
                                c5920m04 = null;
                            }
                            if (b0 != null) {
                                strB = b0.b();
                            } else {
                                strB = null;
                            }
                            if (b0 != null) {
                                str3 = "One-time payment. Yours for life.";
                            } else {
                                str3 = null;
                            }
                            if (b0 != null) {
                                listA = b0.a();
                            } else {
                                listA = null;
                            }
                            if (listA == null) {
                                listA = Q50.O;
                            }
                            List list2 = listA;
                            if (b0 != null) {
                                str4 = "You can pay from any phone or computer. You get a license key. Type it here.";
                            } else {
                                str4 = null;
                            }
                            String str11 = str2;
                            context2 = context;
                            Y73.a(str10, new DV0(context, 5), str11, c5920m03, c5920m04, strB, str3, list2, str4, c7639sQ, 16777216);
                        } else {
                            context2 = context;
                        }
                        c7639sQ.u();
                        c7639sQ.b0(19366768);
                        if (z3) {
                            interfaceC4174fU = null;
                        } else {
                            interfaceC4174fU = null;
                        }
                        c7639sQ.u();
                        A03.f(h(interfaceC6123mk1F23), Boolean.valueOf(z2), new C7408rZ0(z2, context2, interfaceC6123mk1F23, interfaceC4174fU), c7639sQ);
                        c2544Yl2 = AbstractC7472rn.b;
                        interfaceC6123mk1F = I2.f(c2544Yl2, c7639sQ);
                        c7639sQ.b0(19441879);
                        objQ = c7639sQ.Q();
                        if (objQ == c6536oI) {
                            objQ = T03.h(c2544Yl2.getValue(), H53.Y);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                        c7639sQ.u();
                        Boolean bool6 = (Boolean) interfaceC6123mk1F.getValue();
                        bool6.getClass();
                        c7639sQ.b0(19447171);
                        zG = c7639sQ.g(interfaceC6123mk1F);
                        objQ2 = c7639sQ.Q();
                        if (zG) {
                            interfaceC4174fU2 = null;
                            objQ2 = new C7676sZ0(interfaceC6123mk1F, interfaceC6123mk1, null);
                            c7639sQ.l0(objQ2);
                        } else {
                            interfaceC4174fU2 = null;
                            objQ2 = new C7676sZ0(interfaceC6123mk1F, interfaceC6123mk1, null);
                            c7639sQ.l0(objQ2);
                        }
                        c7639sQ.u();
                        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, bool6);
                        c7639sQ.b0(19454515);
                        objQ3 = c7639sQ.Q();
                        if (objQ3 == c6536oI) {
                            objQ3 = new C7944tZ0(interfaceC6123mk1, interfaceC4174fU2);
                            c7639sQ.l0(objQ3);
                        }
                        c7639sQ.u();
                        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, ug2);
                        A03.e(c7639sQ, new C8212uZ0(interfaceC4174fU2, interfaceC6123mk1, interfaceC6123mk4, context2), Boolean.valueOf(l(interfaceC6123mk1)));
                        c2527Yh1 = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1C3 = d.c(c2527Yh1);
                        interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                        iL = AbstractC2904ai3.l(c7639sQ);
                        ab1B = c7639sQ.B();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C3);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0A = C4962iQ.a();
                        if (c7639sQ.A() instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.E()) {
                            c7639sQ.m(c4643hD0A);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.c(), interfaceC2611Zc1E);
                        Ve3.g(c7639sQ, C4962iQ.e(), ab1B);
                        mpB = C4962iQ.b();
                        if (c7639sQ.E()) {
                            AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                        } else {
                            AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C);
                        AbstractC7203qm1.c(ZF2.m(988381191, c7639sQ, new C9284yZ0(wu2, str, c3454cm1, c5398k30F, z6, interfaceC6123mk5, interfaceC6123mk1F11, interfaceC6123mk1F12)), null, c5398k30F, c5398k30F.c(), 0L, ZF2.m(1558296418, c7639sQ, new C4582h01(z2, str, enumC4104fC1, z8, c5398k30F, wu2, c3454cm1, interfaceC6123mk1F12, j, z10, interfaceC0139Bi0, (S72) this.R, (C7121qU0) ((InterfaceC0035Ai0) this.S), interfaceC6123mk6, interfaceC6123mk8, interfaceC6123mk5, context2, interfaceC6123mk7, (WM0) this.Q, z7)), c7639sQ, 196614);
                        c7639sQ.b0(1198308778);
                        if (z10) {
                            baseContext = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.c());
                            while (true) {
                                if (baseContext instanceof ContextWrapper) {
                                    activity = null;
                                } else if (baseContext instanceof Activity) {
                                    activity = (Activity) baseContext;
                                } else {
                                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                                }
                            }
                            AbstractC7693sc3.a(false, new QA0(activity, 10), c7639sQ, 0, 1);
                            AbstractC3137bb3.a(C3640dU0.t0, null, null, null, false, c7639sQ, 6, 30);
                        }
                        c7639sQ.u();
                        c7639sQ.b0(1198321283);
                        if (!l(interfaceC6123mk1)) {
                            AbstractC8331v01.h(AbstractC2456Xp2.a(c2527Yh1, ug2, new C5116j01(2, null)), c7639sQ, 0, 0);
                        }
                        c7639sQ.u();
                        c7639sQ.b0(1198343526);
                        if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                            boolean zL2 = l(interfaceC6123mk1);
                            c7639sQ.b0(1198348678);
                            zG2 = c7639sQ.g(interfaceC6123mk4);
                            objQ5 = c7639sQ.Q();
                            if (zG2) {
                                objQ5 = new YS0(interfaceC6123mk4, 14);
                                c7639sQ.l0(objQ5);
                            } else {
                                objQ5 = new YS0(interfaceC6123mk4, 14);
                                c7639sQ.l0(objQ5);
                            }
                            c7639sQ.u();
                            AbstractC6230n83.a(c1396Nk2, zL2, (InterfaceC0035Ai0) objQ5, c7639sQ, 6);
                        }
                        c7639sQ.u();
                        c7639sQ.b0(1198358351);
                        if (z5) {
                            AbstractC8331v01.k((C4665hI2) interfaceC6123mk1F6.getValue(), (String) interfaceC6123mk1F5.getValue(), c7639sQ, 0);
                        }
                        c7639sQ.u();
                        interfaceC6123mk1F2 = I2.f(c8682wI2.f, c7639sQ);
                        c7639sQ.b0(1198381803);
                        objQ4 = c7639sQ.Q();
                        if (objQ4 == c6536oI) {
                            objQ4 = R03.d(0);
                            c7639sQ.l0(objQ4);
                        }
                        c8322uy1 = (C8322uy1) objQ4;
                        c7639sQ.u();
                        c4665hI2 = (C4665hI2) interfaceC6123mk1F6.getValue();
                        c7639sQ.b0(1198386267);
                        if (((I10) interfaceC6123mk1F2.getValue()) instanceof G10) {
                            C1591Ph1 c1591Ph1F2 = Ue3.f("dialog", c7639sQ);
                            A03.e(c7639sQ, new C5384k01(c8682wI2, null), Integer.valueOf(c4665hI2.a));
                            AbstractC8331v01.j(c4665hI2, c1591Ph1F2, new TW0(c8682wI2, c8322uy1, c4665hI2, 3), c7639sQ, 0);
                        }
                        c7639sQ.u();
                        interfaceC6123mk1F3 = I2.f(TC0.a(), c7639sQ);
                        c7639sQ.b0(1198432806);
                        if (((Boolean) interfaceC6123mk1F3.getValue()).booleanValue()) {
                            AbstractC4911iD0.d(54, c7639sQ);
                        }
                        c7639sQ.u();
                        c7639sQ.t();
                        return ug2;
                    }
                    InterfaceC6123mk1 interfaceC6123mk1F24 = I2.f(wm0.i, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1F25 = I2.f(wm0.k, c7639sQ);
                    A03.e(c7639sQ, new C6605oZ0(((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext(), (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a), wm0, null), ug2);
                    AbstractC8331v01.g((String) interfaceC6123mk1F24.getValue(), ((Boolean) interfaceC6123mk1F25.getValue()).booleanValue(), new C5801lZ0(wu, wm0, i5), c7639sQ, 0);
                    c7639sQ.r(false);
                }
            }
        }
        return ug2;
    }

    public static final C9401z0 h(InterfaceC6123mk1 interfaceC6123mk1) {
        return (C9401z0) interfaceC6123mk1.getValue();
    }

    public static final boolean l(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final void m(WU wu, C5398k30 c5398k30, C3454cm1 c3454cm1, String str) {
        Object nu1;
        AbstractC2439Xl1 abstractC2439Xl1F = c3454cm1.f();
        if (AbstractC2894ag3.b(abstractC2439Xl1F != null ? abstractC2439Xl1F.V : null, "whiteboard")) {
            boolean z = false;
            try {
                if (c3454cm1.m("home", false, false) && c3454cm1.b()) {
                    z = true;
                }
                nu1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                return;
            }
            try {
                n(wu, str, c3454cm1, c5398k30, "home");
            } catch (Throwable unused) {
            }
        }
    }

    public static final void n(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, String str2) {
        AbstractC5030if3.f(wu, null, 0, new C6456o01(c5398k30, null), 3);
        if (AbstractC2894ag3.b(str, str2)) {
            return;
        }
        c3454cm1.i(new BY0(str2, 1), str2);
    }

    /* JADX WARN: Code duplicated, block: B:307:0x0a8c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v26 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        int iOptInt;
        String string;
        int i2;
        Object c0896Ip1;
        int i3 = 48;
        int i4 = 7;
        int i5 = 8;
        int i6 = 4;
        int i7 = 6;
        int i8 = 5;
        boolean z = 0;
        int i9 = 2;
        switch (this.P) {
            case 0:
                String str = (String) obj2;
                ScheduledFuture scheduledFuture = (ScheduledFuture) this.Q;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (!((C4696hQ1) this.R).O) {
                    C6252nE c6252nE = (C6252nE) this.S;
                    c6252nE.getClass();
                    String string2 = AbstractC5868ln2.s0(str).toString();
                    if (string2.length() != 0) {
                        if (string2.equals("[DONE]")) {
                            c6252nE.f = true;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(string2);
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                                if (jSONObjectOptJSONObject != null) {
                                    Integer numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("code", 0));
                                    if (jSONObjectOptJSONObject.has("metadata")) {
                                        string = jSONObjectOptJSONObject.toString();
                                    } else {
                                        String strOptString = jSONObjectOptJSONObject.optString("message");
                                        if (strOptString.length() == 0) {
                                            string = jSONObjectOptJSONObject.toString();
                                        } else {
                                            string = strOptString;
                                        }
                                    }
                                    c6252nE.g = new C5911ly1(numValueOf, string);
                                } else {
                                    String strA = C6252nE.a("provider", jSONObject);
                                    if (strA.length() <= 0) {
                                        strA = null;
                                    }
                                    if (strA != null) {
                                        c6252nE.h = strA;
                                    }
                                    String strA2 = C6252nE.a("model", jSONObject);
                                    if (strA2.length() <= 0) {
                                        strA2 = null;
                                    }
                                    if (strA2 != null) {
                                        c6252nE.i = strA2;
                                    }
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("usage");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        if (jSONObjectOptJSONObject2.has("prompt_tokens")) {
                                            c6252nE.j = jSONObjectOptJSONObject2.optInt("prompt_tokens", -1);
                                        }
                                        if (jSONObjectOptJSONObject2.has("completion_tokens")) {
                                            c6252nE.l = jSONObjectOptJSONObject2.optInt("completion_tokens", -1);
                                        }
                                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("prompt_tokens_details");
                                        if (jSONObjectOptJSONObject3 == null || !jSONObjectOptJSONObject3.has("cached_tokens")) {
                                            i = 0;
                                            iOptInt = jSONObjectOptJSONObject2.has("prompt_cache_hit_tokens") ? jSONObjectOptJSONObject2.optInt("prompt_cache_hit_tokens", 0) : c6252nE.k;
                                        } else {
                                            i = 0;
                                            iOptInt = jSONObjectOptJSONObject3.optInt("cached_tokens", 0);
                                        }
                                        c6252nE.k = iOptInt;
                                    } else {
                                        i = 0;
                                    }
                                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("choices");
                                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(i) : null;
                                    if (jSONObjectOptJSONObject4 != null) {
                                        String strA3 = C6252nE.a("finish_reason", jSONObjectOptJSONObject4);
                                        if (strA3.length() <= 0) {
                                            strA3 = null;
                                        }
                                        if (strA3 != null) {
                                            c6252nE.e = strA3;
                                        }
                                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("delta");
                                        if (jSONObjectOptJSONObject5 == null) {
                                            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("message");
                                        }
                                        if (jSONObjectOptJSONObject5 != null) {
                                            c6252nE.m = C6252nE.a("reasoning", jSONObjectOptJSONObject5).length() + C6252nE.a("reasoning_content", jSONObjectOptJSONObject5).length() + c6252nE.m;
                                            String strA4 = C6252nE.a("content", jSONObjectOptJSONObject5);
                                            if (strA4.length() > 0) {
                                                c6252nE.d.append(strA4);
                                                c6252nE.b.k(strA4);
                                            }
                                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray("tool_calls");
                                            if (jSONArrayOptJSONArray2 != null) {
                                                int length = jSONArrayOptJSONArray2.length();
                                                for (int i10 = i; i10 < length; i10++) {
                                                    JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray2.optJSONObject(i10);
                                                    if (jSONObjectOptJSONObject6 != null) {
                                                        TreeMap treeMap = c6252nE.c;
                                                        Integer numValueOf2 = Integer.valueOf(jSONObjectOptJSONObject6.optInt("index", i10));
                                                        Object obj3 = treeMap.get(numValueOf2);
                                                        Object obj4 = obj3;
                                                        if (obj3 == null) {
                                                            C5716lE c5716lE = new C5716lE();
                                                            treeMap.put(numValueOf2, c5716lE);
                                                            obj4 = c5716lE;
                                                        }
                                                        C5716lE c5716lE2 = (C5716lE) obj4;
                                                        String strA5 = C6252nE.a("id", jSONObjectOptJSONObject6);
                                                        if (strA5.length() <= 0) {
                                                            strA5 = null;
                                                        }
                                                        if (strA5 != null) {
                                                            c5716lE2.a = strA5;
                                                        }
                                                        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("extra_content");
                                                        if (jSONObjectOptJSONObject7 != null) {
                                                            c5716lE2.b = jSONObjectOptJSONObject7.toString();
                                                        }
                                                        JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject6.optJSONObject("function");
                                                        if (jSONObjectOptJSONObject8 != null) {
                                                            String strA6 = C6252nE.a("name", jSONObjectOptJSONObject8);
                                                            int length2 = strA6.length();
                                                            StringBuilder sb = c5716lE2.c;
                                                            if (length2 <= 0 || sb.length() != 0) {
                                                                strA6 = null;
                                                            }
                                                            if (strA6 != null) {
                                                                sb.append(strA6);
                                                                try {
                                                                    InterfaceC0139Bi0 interfaceC0139Bi0 = c6252nE.a;
                                                                    if (interfaceC0139Bi0 != null) {
                                                                        interfaceC0139Bi0.k(strA6);
                                                                    }
                                                                    break;
                                                                } catch (Throwable unused) {
                                                                }
                                                            }
                                                            c5716lE2.d.append(C6252nE.a("arguments", jSONObjectOptJSONObject8));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
                return UG2.a;
            case 1:
                ((Boolean) obj2).getClass();
                return C0675Gm0.M(C0675Gm0.Q, (C4084f8) this.Q, (String) obj, 1, ((C5412k6) this.R).e, 0, false, 15000L, (InterfaceC0139Bi0) this.S, 48);
            case 2:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    CQ.a((C6608oa) this.Q, (C0426Ec) this.R, (InterfaceC0555Fi0) this.S, c7639sQ, 0);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C5286jd2 c5286jd2 = (C5286jd2) this.Q;
                    if (c5286jd2.k) {
                        c7639sQ2.b0(1780654724);
                        AbstractC6905pf3.c((InterfaceC0035Ai0) this.R, null, false, null, null, null, null, null, null, AbstractC3080bO.o, c7639sQ2, 805306368, 510);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(1780820171);
                        AbstractC6905pf3.c(new C1421Nr(c5286jd2, (Context) this.S), null, false, null, null, null, null, null, null, AbstractC3080bO.p, c7639sQ2, 805306368, 510);
                        c7639sQ2.r(false);
                    }
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                    int i11 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i11))) {
                        AbstractC6494o8.n(i11, c7639sQ3, i11, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    String strI = AbstractC5952m63.i(R.string.toolsui_browser_clear_cache, c7639sQ3);
                    BrowserActivity browserActivity = (BrowserActivity) this.Q;
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                    AbstractC3248c11.c(strI, new C3213bt(browserActivity, interfaceC6123mk1, i5), d.d(c2527Yh1, 1.0f), null, false, 0L, c7639sQ3, 384, 56);
                    AbstractC4857i13.a(c7639sQ3, d.l(c2527Yh1, AbstractC7156qc1.b));
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_browser_clear_cookies, c7639sQ3);
                    c7639sQ3.b0(2110612360);
                    Object objQ = c7639sQ3.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C6643oh(interfaceC6123mk1, (InterfaceC6123mk1) this.S, i6);
                        c7639sQ3.l0(objQ);
                    }
                    c7639sQ3.r(false);
                    AbstractC3248c11.c(strI2, (InterfaceC0035Ai0) objQ, d.d(c2527Yh1, 1.0f), null, false, 0L, c7639sQ3, 432, 56);
                    c7639sQ3.r(true);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.S;
                    PT pt = (PT) this.Q;
                    AbstractC3104bU.a(pt, (InterfaceC3170bi1) this.R, ZF2.m(1156688164, c7639sQ4, new C4064f4(i8, interfaceC0139Bi1, pt)), c7639sQ4, 384);
                }
                return UG2.a;
            case 6:
                GY gy = (GY) obj;
                long j = ((C5772lS) obj2).a;
                if (C5772lS.i(j) == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.".toString());
                }
                EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
                InterfaceC1967Sx1 interfaceC1967Sx1 = (InterfaceC1967Sx1) this.Q;
                int i12 = C5772lS.i(j) - gy.V(a.f(interfaceC1967Sx1, enumC8144uI0) + a.g(interfaceC1967Sx1, enumC8144uI0));
                InterfaceC6916pi interfaceC6916pi = (InterfaceC6916pi) this.S;
                int iV = gy.V(interfaceC6916pi.b());
                int i13 = ((C2234Vm0) this.R).a;
                int i14 = i12 - ((i13 - 1) * iV);
                int i15 = i14 / i13;
                int i16 = i14 % i13;
                ArrayList arrayList = new ArrayList(i13);
                int i17 = 0;
                while (i17 < i13) {
                    arrayList.add(Integer.valueOf((i17 < i16 ? 1 : 0) + i15));
                    i17++;
                }
                int[] iArrP0 = AbstractC6552oM.p0(arrayList);
                int[] iArr = new int[iArrP0.length];
                interfaceC6916pi.j(gy, i12, iArrP0, enumC8144uI0, iArr);
                return new C8416vJ0(iArrP0, iArr);
            case 7:
                return f(obj, obj2);
            case 8:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    c7639sQ5.b0(2028891029);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.Q;
                    boolean zG = c7639sQ5.g(interfaceC0555Fi0);
                    Object objQ2 = c7639sQ5.Q();
                    if (zG || objQ2 == C6300nQ.a) {
                        objQ2 = new C8119uC((U7) interfaceC0555Fi0, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, i9);
                        c7639sQ5.l0(objQ2);
                    }
                    c7639sQ5.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, RO.k, c7639sQ5, 805306368, 510);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh2, AbstractC9058xh3.c(0, c7639sQ6, 0, 1));
                    MM mmA2 = KM.a(AbstractC8255ui.g(6), C8289uq0.a0, c7639sQ6, 6);
                    int i18 = c7639sQ6.P;
                    AB1 ab1N2 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ6, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z2 = c7639sQ6.a instanceof InterfaceC5041ii;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD1);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ6, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i18))) {
                        AbstractC6494o8.n(i18, c7639sQ6, i18, mp2);
                    }
                    Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C2);
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_home_manage_note, c7639sQ6);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                    c7639sQ6.b0(-112116721);
                    for (C5020id2 c5020id2 : (List) this.Q) {
                        Integer numValueOf3 = Integer.valueOf(c5020id2.b);
                        C3166bh2 c3166bh2 = (C3166bh2) this.R;
                        Boolean bool = (Boolean) c3166bh2.get(numValueOf3);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : c5020id2.g;
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ6, i3);
                        int i19 = c7639sQ6.P;
                        AB1 ab1N3 = c7639sQ6.n();
                        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ6, c2527Yh2);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD2 = C4962iQ.b;
                        if (!z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ6.f0();
                        if (c7639sQ6.O) {
                            c7639sQ6.m(c4643hD2);
                        } else {
                            c7639sQ6.o0();
                        }
                        Ve3.g(c7639sQ6, C4962iQ.f, c3118bX1B);
                        Ve3.g(c7639sQ6, C4962iQ.e, ab1N3);
                        MP mp3 = C4962iQ.g;
                        if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i19))) {
                            AbstractC6494o8.n(i19, c7639sQ6, i19, mp3);
                        }
                        Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C3);
                        c7639sQ6.b0(-725119416);
                        boolean zG2 = c7639sQ6.g(c3166bh2) | c7639sQ6.g(c5020id2);
                        Object objQ3 = c7639sQ6.Q();
                        C6536oI c6536oI = C6300nQ.a;
                        Object obj5 = objQ3;
                        if (zG2 || objQ3 == c6536oI) {
                            C5697l91 c5697l91 = new C5697l91(c3166bh2, c5020id2, z);
                            c7639sQ6.l0(c5697l91);
                            obj5 = c5697l91;
                        }
                        InterfaceC0139Bi0 interfaceC0139Bi2 = (InterfaceC0139Bi0) obj5;
                        c7639sQ6.r(z);
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        long j2 = C4506gi.c().k;
                        c4506gi.a();
                        IH.h(zBooleanValue, interfaceC0139Bi2, null, null, false, AbstractC4887i73.c(j2, C8427vM.b(0.4f, C4506gi.c().k), 0L, 0L, 0L, 0L, c7639sQ6, 65532), null, c7639sQ6, 0, 92);
                        AbstractC4857i13.a(c7639sQ6, d.p(c2527Yh2, 8));
                        Integer numValueOf4 = Integer.valueOf(c5020id2.b);
                        C3166bh2 c3166bh3 = (C3166bh2) this.S;
                        String str2 = (String) c3166bh3.get(numValueOf4);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ6);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                        c7639sQ6.b0(-725103737);
                        boolean zG3 = c7639sQ6.g(c3166bh3) | c7639sQ6.g(c5020id2);
                        Object objQ4 = c7639sQ6.Q();
                        if (zG3 || objQ4 == c6536oI) {
                            i2 = 1;
                            objQ4 = new C5697l91(c3166bh3, c5020id2, 1);
                            c7639sQ6.l0(objQ4);
                        } else {
                            i2 = 1;
                        }
                        c7639sQ6.r(false);
                        IH.i(str3, (InterfaceC0139Bi0) objQ4, layoutWeightElement, zBooleanValue, false, null, ZF2.m(-433176318, c7639sQ6, new C5429k91(c5020id2, i2)), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ6, 1572864, 12582912, 0, 1966000);
                        c7639sQ6.r(true);
                        i3 = 48;
                        z = 0;
                    }
                    c7639sQ6.r(z);
                    c7639sQ6.r(true);
                }
                return UG2.a;
            case 10:
                C5286jd2 c5286jd3 = (C5286jd2) this.R;
                String str4 = c5286jd3.a;
                C0853Ie2 c0853Ie2 = (C0853Ie2) this.Q;
                c0853Ie2.getClass();
                C7419rb2 c7419rb2 = new C7419rb2((String) obj, i6);
                MH1 mh1 = c0853Ie2.b;
                mh1.g(c7419rb2, str4);
                c0853Ie2.I();
                mh1.g(new C7419rb2((String) obj2, i8), c5286jd3.a);
                c0853Ie2.I();
                ((InterfaceC6123mk1) this.S).setValue(null);
                return UG2.a;
            case 11:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D2 = AbstractC9058xh3.d(a.r(a.o((InterfaceC3170bi1) this.Q, 0.0f, AbstractC5831lf1.d, 1)), (X02) this.R);
                    MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ7, 0);
                    int i20 = c7639sQ7.P;
                    AB1 ab1N4 = c7639sQ7.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ7, interfaceC3170bi1D2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    if (!(c7639sQ7.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ7.f0();
                    if (c7639sQ7.O) {
                        c7639sQ7.m(c4643hD3);
                    } else {
                        c7639sQ7.o0();
                    }
                    Ve3.g(c7639sQ7, C4962iQ.f, mmA3);
                    Ve3.g(c7639sQ7, C4962iQ.e, ab1N4);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ7.O || !AbstractC2894ag3.b(c7639sQ7.Q(), Integer.valueOf(i20))) {
                        AbstractC6494o8.n(i20, c7639sQ7, i20, mp4);
                    }
                    Ve3.g(c7639sQ7, C4962iQ.d, interfaceC3170bi1C4);
                    ((InterfaceC0659Gi0) this.S).i(NM.a, c7639sQ7, 6);
                    c7639sQ7.r(true);
                }
                return UG2.a;
            case 12:
                String str5 = (String) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.Q;
                AbstractC3538d53.e((Context) this.R, (InterfaceC6123mk1) this.S, interfaceC6123mk2, zBooleanValue2 ? B52.h((Set) interfaceC6123mk2.getValue(), str5) : B52.d((Set) interfaceC6123mk2.getValue(), str5));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                LA1 la1 = (LA1) obj;
                long jLongValue = ((Number) obj2).longValue();
                C8006tm1 c8006tm1 = new C8006tm1((C0208Bz1) this.S, i8);
                String str6 = (String) this.Q;
                la1.b(jLongValue, c8006tm1, str6);
                return new C5911ly1(C5434kA1.a((C5434kA1) this.R, la1, str6, jLongValue), Boolean.TRUE);
            case TYPE_ENUM_VALUE:
                LA1 la2 = (LA1) obj;
                long jLongValue2 = ((Number) obj2).longValue();
                C0843Ic0 c0843Ic0 = (C0843Ic0) this.Q;
                EnumC0323Dc0 enumC0323Dc0A = c0843Ic0.a(((C5434kA1) this.R).p);
                String str7 = (String) this.S;
                String strD = c0843Ic0.a;
                KA1 ka1A = la2.a(strD);
                KA1 ka1 = (ka1A != null ? ka1A.b : 0) == 2 ? ka1A : null;
                LinkedHashMap linkedHashMap = la2.a;
                if (ka1 != null) {
                    int iC = AbstractC0094Ax.C(ka1.h);
                    c0896Ip1 = C1000Jp1.a;
                    if (iC != 5 && iC != 6) {
                        if (iC == 7) {
                            c0896Ip1 = new C0688Gp1(ka1.l, ka1.m);
                        } else if (iC == 8) {
                            EnumC0323Dc0 enumC0323Dc0 = ka1.j;
                            if (enumC0323Dc0 == null) {
                                enumC0323Dc0 = EnumC0323Dc0.Y;
                            }
                            if (enumC0323Dc0 != EnumC0323Dc0.k0) {
                                if (!enumC0323Dc0.P || enumC0323Dc0 == EnumC0323Dc0.g0) {
                                    c0896Ip1 = new C0792Hp1(enumC0323Dc0);
                                } else {
                                    if (AbstractC8011tn2.o(str7)) {
                                        str7 = ka1.q;
                                    }
                                    KA1 ka1A2 = KA1.a(ka1, 0L, null, null, 7, 0L, null, "", null, null, null, str7, jLongValue2, false, false, false, false, 5437823);
                                    String str8 = ka1.a;
                                    linkedHashMap.put(str8, ka1A2);
                                    c0896Ip1 = new C0896Ip1(str8);
                                }
                            }
                        }
                    }
                } else {
                    if (AbstractC8011tn2.o(strD)) {
                        strD = AbstractC6079mb1.d(jLongValue2, "in-");
                    }
                    String str9 = strD;
                    linkedHashMap.put(str9, new KA1(str9, 2, c0843Ic0.b, c0843Ic0.c, c0843Ic0.e, c0843Ic0.d, c0843Ic0.a, enumC0323Dc0A == null ? 7 : 9, enumC0323Dc0A, c0843Ic0.f, null, str7, jLongValue2, jLongValue2, 7912704));
                    c0896Ip1 = enumC0323Dc0A == null ? new C0896Ip1(str9) : new C0792Hp1(enumC0323Dc0A);
                }
                return new C5911ly1(c0896Ip1, Boolean.TRUE);
            case TYPE_SFIXED32_VALUE:
                long jLongValue3 = ((Number) obj2).longValue();
                C0104Az1 c0104Az1 = (C0104Az1) this.Q;
                String strY = C6536oI.Y(c0104Az1.b);
                long jC = AbstractC9316yf3.c(c0104Az1.d, 0L);
                String strG = AbstractC0094Ax.g((String) this.R, 300);
                String str10 = (String) this.S;
                ((LA1) obj).a.put(str10, new KA1(str10, 1, strY, jC, c0104Az1.c, null, null, 1, null, strG, c0104Az1.a, null, jLongValue3, jLongValue3, 7946080));
                return new C5911ly1(UG2.a, Boolean.TRUE);
            case 16:
                long jLongValue4 = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                C5498kQ1 c5498kQ1 = (C5498kQ1) this.Q;
                if (jCurrentTimeMillis - c5498kQ1.O > 700) {
                    c5498kQ1.O = jCurrentTimeMillis;
                    C5434kA1 c5434kA1 = (C5434kA1) this.R;
                    AbstractC5030if3.f(c5434kA1.b, null, 0, new C4364gA1(c5434kA1, (String) this.S, jLongValue4, null), 3);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C4964iQ1 c4964iQ1 = (C4964iQ1) this.Q;
                float f = fFloatValue - c4964iQ1.O;
                C9141y12 c9141y12 = (C9141y12) this.R;
                long jG = c9141y12.g(c9141y12.c(f));
                C9141y12 c9141y13 = ((C8337v12) this.S).a;
                c4964iQ1.O += c9141y12.c(c9141y12.f(C9141y12.a(c9141y13, c9141y13.h, jG, 1)));
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                int iIntValue = ((Number) obj2).intValue() & 3;
                UG2 ug2 = UG2.a;
                if (iIntValue == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    C7811t32 c7811t32 = (C7811t32) this.R;
                    c7811t32.getClass();
                    InterfaceC3170bi1 interfaceC3170bi1A = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1A2 = androidx.compose.ui.input.key.a.a(AbstractC2456Xp2.a(c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(androidx.compose.ui.layout.a.d(c7811t32.d() ? AbstractC2456Xp2.a(interfaceC3170bi1A, ug2, new C7543s32(c7811t32, new V22(c7811t32, 3), null)) : interfaceC3170bi1A, new W22(c7811t32, i6)), c7811t32.h), new W22(c7811t32, i8)), true, null), 8675309, new C4598h32(new W22(c7811t32, i7), null)), new W22(c7811t32, i4));
                    if (c7811t32.c() != null && c7811t32.g()) {
                        R22 r22E = c7811t32.e();
                        if (!(r22E != null ? AbstractC2894ag3.b(r22E.a, r22E.b) : true) && AbstractC5781lU0.a()) {
                            interfaceC3170bi1A = AbstractC3172bi3.a(interfaceC3170bi1A, new C3410cd(c7811t32, 22));
                        }
                    }
                    AbstractC0762Hi.c(((InterfaceC3170bi1) this.Q).k(interfaceC3170bi1A2.k(interfaceC3170bi1A)), ZF2.m(1375295262, c7639sQ8, new GA1(i9, (JN) ((InterfaceC0555Fi0) this.S), c7811t32)), c7639sQ8, 48);
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1C5 = androidx.compose.ui.layout.a.c(C2527Yh1.b, "Container");
                    C4198fa c4198fa = new C4198fa(0, 1, InterfaceC6123mk1.class, (InterfaceC6123mk1) this.Q, "value", "getValue()Ljava/lang/Object;");
                    float f2 = AbstractC6439nw1.a;
                    InterfaceC3170bi1 interfaceC3170bi1C6 = androidx.compose.ui.draw.a.c(interfaceC3170bi1C5, new C5891lt1((int) (true ? 1 : 0), (Object) c4198fa, this.R));
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
                    int i21 = c7639sQ9.P;
                    AB1 ab1N5 = c7639sQ9.n();
                    InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ9, interfaceC3170bi1C6);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD4 = C4962iQ.b;
                    if (!(c7639sQ9.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ9.f0();
                    if (c7639sQ9.O) {
                        c7639sQ9.m(c4643hD4);
                    } else {
                        c7639sQ9.o0();
                    }
                    Ve3.g(c7639sQ9, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ9, C4962iQ.e, ab1N5);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ9.O || !AbstractC2894ag3.b(c7639sQ9.Q(), Integer.valueOf(i21))) {
                        AbstractC6494o8.n(i21, c7639sQ9, i21, mp5);
                    }
                    Ve3.g(c7639sQ9, C4962iQ.d, interfaceC3170bi1C7);
                    ((InterfaceC0555Fi0) this.S).j(c7639sQ9, 0);
                    c7639sQ9.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    AbstractC6905pf3.c(new C0761Hh2((InterfaceC0035Ai0) this.Q, (Context) this.R, (String) this.S), null, false, null, null, null, null, null, null, KP.a, c7639sQ10, 805306368, 510);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U7(Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }
}
