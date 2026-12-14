package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class M90 {
    public static final long a = Qh3.d(4281652121L);
    public static final /* synthetic */ int b = 0;

    static {
        Qh3.d(4294688548L);
    }

    public static final void a(int i, boolean z, InterfaceC6289nN0 interfaceC6289nN0, C1 c1, I i2, C7639sQ c7639sQ, int i3) {
        c7639sQ.d0(397731714);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-2106599800);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        Object obj2 = objQ;
        if (objQ == obj) {
            WK1 wk1 = new WK1(context);
            wk1.setScaleType(UK1.FILL_CENTER);
            c7639sQ.l0(wk1);
            obj2 = wk1;
        }
        WK1 wk2 = (WK1) obj2;
        Object objI = AbstractC9355yo2.i(-2106595981, c7639sQ, false);
        if (objI == obj) {
            objI = Executors.newSingleThreadExecutor();
            c7639sQ.l0(objI);
        }
        ExecutorService executorService = (ExecutorService) objI;
        c7639sQ.r(false);
        A03.a(UG2.a, new C7036q90(executorService, 0), c7639sQ);
        A03.b(Integer.valueOf(i), Boolean.valueOf(z), new C8107u90(z, context, wk2, executorService, i, interfaceC6289nN0, i2, c1), c7639sQ);
        a.a(new C8375v90(wk2, 0), d.c, null, c7639sQ, 48);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8643w90(i, z, interfaceC6289nN0, c1, i2, i3);
        }
    }

    public static final void b(C1833Rq c1833Rq, KZ0 kz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-734456802);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(c1833Rq) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(kz0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh1, 24);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strI = AbstractC5952m63.i(R.string.settings_safety_capture_consent, c7639sQ);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 14));
            C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
            c4506gi.a();
            IH.c(c1833Rq, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.l, c7639sQ, (i3 & 14) | 805306368, 494);
            AbstractC6905pf3.c(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.m, c7639sQ, ((i3 >> 3) & 14) | 805306368, 510);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(c1833Rq, kz0, i, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:112:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:114:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:124:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:126:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:127:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:129:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:130:0x0402  */
    /* JADX WARN: Code duplicated, block: B:131:0x0407  */
    /* JADX WARN: Code duplicated, block: B:132:0x040d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0413  */
    /* JADX WARN: Code duplicated, block: B:137:0x0429 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x042b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0436  */
    /* JADX WARN: Code duplicated, block: B:142:0x0441  */
    /* JADX WARN: Code duplicated, block: B:144:0x0448  */
    /* JADX WARN: Code duplicated, block: B:147:0x047e  */
    /* JADX WARN: Code duplicated, block: B:150:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:152:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x0517  */
    /* JADX WARN: Code duplicated, block: B:163:0x053f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0548  */
    /* JADX WARN: Code duplicated, block: B:166:0x054c  */
    /* JADX WARN: Code duplicated, block: B:169:0x0567  */
    /* JADX WARN: Code duplicated, block: B:171:0x0575  */
    /* JADX WARN: Code duplicated, block: B:175:0x0665  */
    /* JADX WARN: Code duplicated, block: B:177:0x066b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0685  */
    /* JADX WARN: Code duplicated, block: B:181:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:182:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:185:0x06b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:191:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:193:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:194:0x0734  */
    /* JADX WARN: Code duplicated, block: B:195:0x0736  */
    /* JADX WARN: Code duplicated, block: B:200:0x076c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0778  */
    /* JADX WARN: Code duplicated, block: B:204:0x079a  */
    /* JADX WARN: Code duplicated, block: B:206:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:211:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:214:0x0800  */
    /* JADX WARN: Code duplicated, block: B:215:0x0802  */
    /* JADX WARN: Code duplicated, block: B:219:0x082c  */
    /* JADX WARN: Code duplicated, block: B:247:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:250:0x08eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:257:0x0948 A[LOOP:0: B:255:0x0942->B:257:0x0948, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:261:0x099c  */
    /* JADX WARN: Code duplicated, block: B:264:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:265:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:267:0x09ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:270:0x09f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:272:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:273:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:274:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:276:0x0ac5  */
    /* JADX WARN: Code duplicated, block: B:278:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:279:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:282:0x0aed  */
    /* JADX WARN: Code duplicated, block: B:284:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:288:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:291:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:293:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:294:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:297:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:299:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:302:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:308:0x0c46  */
    /* JADX WARN: Code duplicated, block: B:311:0x0c5e  */
    /* JADX WARN: Code duplicated, block: B:313:0x0c6a  */
    /* JADX WARN: Code duplicated, block: B:316:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:317:0x0ceb  */
    /* JADX WARN: Code duplicated, block: B:323:0x0d25  */
    /* JADX WARN: Code duplicated, block: B:325:0x0d29  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(KZ0 kz0, C7639sQ c7639sQ, int i) {
        boolean z;
        String strJ;
        int i2;
        int i3;
        float f;
        int iOrdinal;
        boolean z2;
        char c;
        int i4;
        String strI;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int iL;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0A;
        MP mpB;
        C1206Lp c1206Lp;
        boolean z3;
        C2527Yh1 c2527Yh1;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        boolean z4;
        Throwable th;
        C7639sQ c7639sQ2;
        char c2;
        int i5;
        C6536oI c6536oI2;
        int i6;
        int i7;
        char c3;
        boolean z5;
        C7843tA c7843tA;
        int i8;
        boolean z6;
        Object objG;
        boolean z7;
        Object objQ;
        int i9;
        String strB;
        EnumC2063Tv1 enumC2063Tv1C;
        int i10;
        C3118bX1 c3118bX1B;
        int iL2;
        AB1 ab1B;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD0A2;
        MP mpB2;
        MM mmA;
        int iL3;
        AB1 ab1B2;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        C4643hD0 c4643hD0A3;
        MP mpB3;
        int i11;
        Object objI;
        MM mmA2;
        int iL4;
        AB1 ab1B3;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        C4643hD0 c4643hD0A4;
        MP mpB4;
        long j;
        ZA2 za2K;
        c7639sQ.d0(1835044575);
        int i12 = (i & 14) == 0 ? (c7639sQ.i(kz0) ? 4 : 2) | i : i;
        if ((i12 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            InterfaceC2142Up0 interfaceC2142Up0 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
            c7639sQ.b0(548582949);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI3 = C6300nQ.a;
            if (objQ2 == c6536oI3) {
                objQ2 = (C6232n90) AbstractC6500o90.a.getValue();
                if (objQ2 == null) {
                    objQ2 = new C6232n90(2, "", "", false);
                }
                c7639sQ.l0(objQ2);
            }
            C6232n90 c6232n90 = (C6232n90) objQ2;
            Object objI2 = AbstractC9355yo2.i(548587741, c7639sQ, false);
            if (objI2 == c6536oI3) {
                objI2 = new C7843tA(c6232n90.b, c6232n90.a, c6232n90.c);
                c7639sQ.l0(objI2);
            }
            C7843tA c7843tA2 = (C7843tA) objI2;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(c7843tA2.h, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(AbstractC6078mb0.f, c7639sQ);
            c7639sQ.b0(548593662);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI3) {
                objQ3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ3;
            Object objI3 = AbstractC9355yo2.i(548595321, c7639sQ, false);
            if (objI3 == c6536oI3) {
                objI3 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(548597972, c7639sQ, false);
            if (objI4 == c6536oI3) {
                objI4 = AbstractC1329Mu.b(context.getSharedPreferences("maya_faces", 0).getLong("consent_v1", 0L) > 0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            c7639sQ.r(false);
            boolean z8 = c6232n90.a == 1;
            c7639sQ.b0(548602854);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI3) {
                objQ4 = AbstractC1329Mu.b(AbstractC4986iW.d(context, "android.permission.CAMERA") == 0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objQ4;
            c7639sQ.r(false);
            I2 i13 = new I2(6);
            c7639sQ.b0(548611442);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI3) {
                objQ5 = new C7540s3(interfaceC6123mk6, 26);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(i13, (InterfaceC0139Bi0) objQ5, c7639sQ, 56);
            A03.a(interfaceC6289nN0, new C9179y90(interfaceC6289nN0, context, interfaceC6123mk6, 0), c7639sQ);
            c7639sQ.b0(548641226);
            Object objQ6 = c7639sQ.Q();
            String str = c6232n90.c;
            if (objQ6 == c6536oI3) {
                objQ6 = AbstractC1329Mu.b(!z8 || AbstractC2894ag3.b(str, "boss") || c6232n90.d, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ6;
            c7639sQ.r(false);
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new A90(bu0G, interfaceC6123mk6, applicationContext, c7843tA2, interfaceC6123mk3, null), ug2);
            A03.a(ug2, new C1585Pg(z8, c7843tA2, c6232n90, 2), c7639sQ);
            boolean z9 = ((InterfaceC5008ib0) interfaceC6123mk1F.getValue()) instanceof C4740hb0;
            c7639sQ.b0(548684414);
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == c6536oI3) {
                objQ7 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ7);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objQ7;
            c7639sQ.r(false);
            A03.e(c7639sQ, new D90(z9, applicationContext, interfaceC6123mk8, null), Boolean.valueOf(z9));
            boolean z10 = ((Boolean) interfaceC6123mk6.getValue()).booleanValue() && ((Boolean) interfaceC6123mk3.getValue()).booleanValue() && z9 && !((Boolean) interfaceC6123mk8.getValue()).booleanValue() && (((Boolean) interfaceC6123mk5.getValue()).booleanValue() || !z8) && ((Boolean) interfaceC6123mk7.getValue()).booleanValue();
            c7639sQ.b0(548696567);
            Object objQ8 = c7639sQ.Q();
            if (objQ8 == c6536oI3) {
                objQ8 = PU0.a(0.0f);
                c7639sQ.l0(objQ8);
            }
            C2505Yc c2505Yc = (C2505Yc) objQ8;
            c7639sQ.r(false);
            A03.e(c7639sQ, new E90(interfaceC2142Up0, c2505Yc, interfaceC6123mk1B, null), Integer.valueOf(((CA) interfaceC6123mk1B.getValue()).b));
            A03.e(c7639sQ, new F90(interfaceC2142Up0, interfaceC6123mk1B, null), ((CA) interfaceC6123mk1B.getValue()).f);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            float f2 = 16;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.a(d.c, AbstractC5386k03.e(), null, 6), 20, f2);
            C1206Lp c1206Lp2 = C8289uq0.b0;
            C6536oI c6536oI4 = AbstractC8255ui.c;
            MM mmA3 = KM.a(c6536oI4, c1206Lp2, c7639sQ, 48);
            int i14 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA3);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i14))) {
                AbstractC6494o8.n(i14, c7639sQ, i14, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C5);
            String strI2 = AbstractC5952m63.i(z8 ? R.string.settings_safety_capture_label_setup : R.string.settings_safety_capture_label_test, c7639sQ);
            long j2 = AbstractC5386k03.f().k;
            C6536oI c6536oI5 = C6536oI.Z;
            DA2.b(strI2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 4));
            if (z8) {
                z = false;
                if (AbstractC2894ag3.b(str, "boss")) {
                    i2 = 1839718039;
                    i3 = R.string.settings_safety_capture_title_owner;
                } else {
                    c7639sQ.b0(1839720550);
                    strJ = AbstractC5952m63.j(R.string.settings_safety_capture_title_person, new Object[]{c6232n90.b}, c7639sQ);
                    c7639sQ.r(false);
                }
                DA2.b(strJ, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65530);
                f = 6;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
                if (z8) {
                    if (((CA) interfaceC6123mk1B.getValue()).f != null) {
                        c7639sQ.b0(1197109186);
                        c7639sQ.r(false);
                        strI = null;
                    } else {
                        c7639sQ.b0(1839732572);
                        iOrdinal = ((CA) interfaceC6123mk1B.getValue()).a.ordinal();
                        if (iOrdinal != 0) {
                            z2 = true;
                            if (iOrdinal != 1) {
                                c = 3;
                                i4 = R.string.settings_safety_capture_step_left;
                            } else if (iOrdinal != 2) {
                                c = 3;
                                if (iOrdinal != 3) {
                                    i4 = R.string.settings_safety_capture_step_up;
                                } else if (iOrdinal != 4) {
                                    i4 = R.string.settings_safety_capture_step_down;
                                } else {
                                    if (iOrdinal == 5) {
                                        throw new C6288nN();
                                    }
                                    i4 = R.string.settings_safety_capture_step_saving;
                                }
                            } else {
                                c = 3;
                                i4 = R.string.settings_safety_capture_step_right;
                            }
                        } else {
                            z2 = true;
                            c = 3;
                            i4 = R.string.settings_safety_capture_step_straight;
                        }
                        strI = AbstractC5952m63.i(i4, c7639sQ);
                        c7639sQ.r(false);
                    }
                    c7639sQ.b0(1839734515);
                    if (strI != null) {
                        if (z8) {
                            j = AbstractC5386k03.f().p;
                        } else {
                            j = AbstractC5386k03.f().q;
                        }
                        long j3 = j;
                        if (z8) {
                            za2K = C6536oI.N();
                        } else {
                            za2K = c6536oI5.K();
                        }
                        DA2.b(strI, null, j3, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2K, c7639sQ, 0, 0, 65018);
                    } else {
                        interfaceC6123mk1B = interfaceC6123mk1B;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28)), C8427vM.b, AbstractC5416k63.a);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    iL = AbstractC2904ai3.l(c7639sQ);
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
                    Ve3.g(c7639sQ, C4962iQ.e(), ab1N);
                    mpB = C4962iQ.b();
                    if (c7639sQ.E() || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(iL))) {
                        AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C);
                    if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                        c1206Lp = c1206Lp2;
                        z3 = z8;
                        c2527Yh1 = c2527Yh2;
                        c6536oI = c6536oI5;
                        interfaceC6123mk1 = interfaceC6123mk1B;
                        interfaceC6123mk2 = interfaceC6123mk4;
                        z4 = z2;
                        th = null;
                        c7639sQ2 = c7639sQ;
                        c2 = 23;
                        if (z9) {
                            i5 = 0;
                            c6536oI2 = c6536oI3;
                            i6 = 14;
                            if (((Boolean) interfaceC6123mk8.getValue()).booleanValue()) {
                                c7639sQ2.b0(816677310);
                                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ2), androidx.compose.foundation.layout.a.m(c2527Yh1, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 48, 0, 65016);
                                c7639sQ.u();
                            } else if (z3 || ((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                                i7 = 3;
                                if (((Boolean) interfaceC6123mk7.getValue()).booleanValue()) {
                                    c3 = 6;
                                    c7639sQ2.b0(817268697);
                                    int iIntValue = ((Number) interfaceC6123mk2.getValue()).intValue();
                                    c7639sQ2.b0(-1359107119);
                                    if (z10 || d(interfaceC6123mk1).c() != null || ((Boolean) c7639sQ2.l(AbstractC6877pa0.a)).booleanValue()) {
                                        z5 = false;
                                    } else {
                                        z5 = z4;
                                    }
                                    c7639sQ.u();
                                    c7843tA = c7843tA2;
                                    i8 = 0;
                                    a(iIntValue, z5, interfaceC6289nN0, new C1(28, applicationContext, c7843tA2), new I(c7843tA2, 23), c7639sQ, 512);
                                    CA caD = d(interfaceC6123mk1);
                                    if (((Number) interfaceC6123mk2.getValue()).intValue() == 0) {
                                        z6 = z4;
                                    } else {
                                        z6 = false;
                                    }
                                    e(z3, caD, z6, ((Number) c2505Yc.d()).floatValue(), c7639sQ, 70);
                                    c7639sQ.u();
                                } else {
                                    objG = AbstractC6494o8.g(-1359113349, -1359112687, c7639sQ2);
                                    if (objG == c6536oI2) {
                                        objG = new C7879tJ(interfaceC6123mk7, 18);
                                        c7639sQ2.l0(objG);
                                    }
                                    c7639sQ.u();
                                    c3 = 6;
                                    g((InterfaceC0035Ai0) objG, kz0, c7639sQ2, ((i12 << 3) & 112) | 6);
                                    c7639sQ.u();
                                    i8 = 0;
                                    c7843tA = c7843tA2;
                                }
                            } else {
                                c7639sQ2.b0(-1359119090);
                                i7 = 3;
                                b(new C1833Rq(4, interfaceC6123mk5, context), kz0, c7639sQ2, (i12 << 3) & 112);
                                c7639sQ.u();
                                i8 = 0;
                                c7843tA = c7843tA2;
                                c3 = 6;
                            }
                            c7639sQ.t();
                            float f3 = i6;
                            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f3));
                            c7639sQ2.b0(1839866320);
                            if (!z3 && d(interfaceC6123mk1).c() == null && z10) {
                                h(d(interfaceC6123mk1).a, d(interfaceC6123mk1).b, c7639sQ2, i8);
                                i9 = 10;
                                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 10));
                                int i15 = d(interfaceC6123mk1).c;
                                c7639sQ2.b0(1839871135);
                                if (i15 == 0) {
                                    objI = th;
                                } else {
                                    switch (AbstractC0094Ax.C(i15)) {
                                        case 0:
                                            i11 = R.string.settings_safety_capture_hint_no_face;
                                            break;
                                        case 1:
                                            i11 = R.string.settings_safety_capture_hint_many_faces;
                                            break;
                                        case 2:
                                            i11 = R.string.settings_safety_lock_come_closer;
                                            break;
                                        case 3:
                                            i11 = R.string.settings_safety_capture_hint_too_close;
                                            break;
                                        case 4:
                                            i11 = R.string.settings_safety_capture_hint_off_centre;
                                            break;
                                        case 5:
                                            i11 = R.string.settings_safety_capture_hint_hold_pose;
                                            break;
                                        case 6:
                                            i11 = R.string.settings_safety_capture_hint_hold_still;
                                            break;
                                        case 7:
                                            i11 = R.string.settings_safety_capture_hint_wait;
                                            break;
                                        default:
                                            throw new C6288nN();
                                    }
                                    objI = AbstractC5952m63.i(i11, c7639sQ2);
                                }
                                c7639sQ.u();
                                if (objI == null) {
                                    objI = " ";
                                }
                                DA2.b(objI, null, d(interfaceC6123mk1).c == 7 ? a : AbstractC5386k03.i(), 0L, null, C1794Rg0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.J(), c7639sQ, 196608, 0, 65498);
                            } else {
                                i9 = 10;
                            }
                            c7639sQ.u();
                            c7639sQ2.b0(1839881445);
                            if (!z3 && z10) {
                                c7639sQ2.b0(1839882574);
                                if (d(interfaceC6123mk1).g.isEmpty()) {
                                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                                }
                                c7639sQ.u();
                                for (String str2 : d(interfaceC6123mk1).g) {
                                    C4506gi.a.a();
                                    DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                                }
                            }
                            c7639sQ.u();
                            strB = d(interfaceC6123mk1).b();
                            c7639sQ2.b0(1839891551);
                            if (strB != null) {
                                C4506gi.a.a();
                                DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                            }
                            c7639sQ.u();
                            enumC2063Tv1C = d(interfaceC6123mk1).c();
                            if (enumC2063Tv1C == null) {
                                i10 = -1;
                            } else {
                                i10 = L90.a[enumC2063Tv1C.ordinal()];
                            }
                            if (i10 != -1) {
                                c7639sQ2.b0(1839924671);
                                c7639sQ.u();
                            } else if (i10 != z4) {
                                c7639sQ2.b0(1839895939);
                                mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                                iL3 = AbstractC2904ai3.l(c7639sQ);
                                ab1B2 = c7639sQ.B();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                                InterfaceC5228jQ.g.getClass();
                                c4643hD0A3 = C4962iQ.a();
                                if (c7639sQ.A() instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw th;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.E()) {
                                    c7639sQ2.m(c4643hD0A3);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                                Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                                mpB3 = C4962iQ.b();
                                if (c7639sQ.E() || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(iL3))) {
                                    AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                                }
                                Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                                String strI3 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                                C4506gi.a.a();
                                DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                                c7639sQ.t();
                                c7639sQ.u();
                            } else if (i10 != 2) {
                                c7639sQ2.b0(1202649538);
                                String strI4 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                                C4506gi.a.a();
                                DA2.b(strI4, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                                c7639sQ.u();
                            } else if (i10 != i7) {
                                c7639sQ2.b0(1203103719);
                                c7639sQ.u();
                            } else {
                                c7639sQ2.b0(1202880643);
                                String strI5 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                                C4506gi.a.a();
                                DA2.b(strI5, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                                c7639sQ.u();
                            }
                            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f3));
                            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                            iL2 = AbstractC2904ai3.l(c7639sQ);
                            ab1B = c7639sQ.B();
                            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0A2 = C4962iQ.a();
                            if (c7639sQ.A() instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw th;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.E()) {
                                c7639sQ2.m(c4643hD0A2);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                            Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                            mpB2 = C4962iQ.b();
                            if (c7639sQ.E() || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(iL2))) {
                                AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                            }
                            Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                            c7639sQ2.b0(-1359021746);
                            if (!z10 && d(interfaceC6123mk1).c() == null) {
                                c7639sQ2.b0(-1359019376);
                                Object objQ9 = c7639sQ.Q();
                                if (objQ9 == c6536oI2) {
                                    objQ9 = new C7879tJ(interfaceC6123mk2, 19);
                                    c7639sQ2.l0(objQ9);
                                }
                                c7639sQ.u();
                                IH.g((InterfaceC0035Ai0) objQ9, null, false, null, null, null, null, null, null, AbstractC8435vO.c, c7639sQ, 805306374, 510);
                            }
                            c7639sQ.u();
                            c7639sQ2.b0(-1359010445);
                            if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P || d(interfaceC6123mk1).c() == EnumC2063Tv1.Q) {
                                C8864x c8864x = new C8864x(c7843tA, c2);
                                C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                                C4506gi.a.a();
                                IH.c(c8864x, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                            }
                            c7639sQ.u();
                            if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                                c7639sQ2.b0(820732606);
                                C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                                C4506gi.a.a();
                                IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                                c7639sQ.u();
                            } else {
                                c7639sQ2.b0(820967524);
                                IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                                c7639sQ.u();
                            }
                            c7639sQ.t();
                            c7639sQ.t();
                        } else {
                            c7639sQ2.b0(-1359134523);
                            InterfaceC5008ib0 interfaceC5008ib0 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                            E0 e0 = new E0(applicationContext, 18);
                            c7639sQ2.b0(-1359132385);
                            i6 = 14;
                            if ((i12 & 14) == 4) {
                                z7 = z4;
                            } else {
                                z7 = false;
                            }
                            objQ = c7639sQ.Q();
                            c6536oI2 = c6536oI3;
                            if (z7 || objQ == c6536oI2) {
                                objQ = new K4(4, kz0);
                                c7639sQ2.l0(objQ);
                            }
                            c7639sQ.u();
                            i5 = 0;
                            f(interfaceC5008ib0, e0, (InterfaceC0035Ai0) objQ, c7639sQ2, 0);
                            c7639sQ.u();
                        }
                        i8 = i5;
                        c7843tA = c7843tA2;
                    } else {
                        c7639sQ.b0(814675392);
                        InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh2, f2);
                        mmA2 = KM.a(c6536oI4, c1206Lp2, c7639sQ, 48);
                        iL4 = AbstractC2904ai3.l(c7639sQ);
                        ab1B3 = c7639sQ.B();
                        interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                        c4643hD0A4 = C4962iQ.a();
                        if (c7639sQ.A() instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.E()) {
                            c7639sQ.m(c4643hD0A4);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.c(), mmA2);
                        Ve3.g(c7639sQ, C4962iQ.e(), ab1B3);
                        mpB4 = C4962iQ.b();
                        if (c7639sQ.E() || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(iL4))) {
                            AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C4);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera, c7639sQ), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI5.K(), c7639sQ, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                        C8518vh c8518vh = new C8518vh(bu0G, 11);
                        C2175Ux1 c2175Ux3 = AbstractC0186Bu.a;
                        c1206Lp = c1206Lp2;
                        interfaceC6123mk1 = interfaceC6123mk1B;
                        th = null;
                        interfaceC6123mk2 = interfaceC6123mk4;
                        z3 = z8;
                        c6536oI = c6536oI5;
                        c7639sQ2 = c7639sQ;
                        IH.c(c8518vh, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.g(), 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.a, c7639sQ, 805306368, 494);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                        AbstractC6905pf3.c(new E0(context, 17), null, false, null, null, null, null, null, null, AbstractC8435vO.b, c7639sQ, 805306368, 510);
                        c2 = 23;
                        c2527Yh1 = c2527Yh2;
                        z4 = true;
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera_hint, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65018);
                        c7639sQ.t();
                        c7639sQ.u();
                        c7843tA = c7843tA2;
                        c6536oI2 = c6536oI3;
                        i8 = 0;
                        i6 = 14;
                    }
                    i7 = 3;
                    c3 = 6;
                    c7639sQ.t();
                    float f4 = i6;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f4));
                    c7639sQ2.b0(1839866320);
                    if (!z3) {
                        i9 = 10;
                    } else {
                        i9 = 10;
                    }
                    c7639sQ.u();
                    c7639sQ2.b0(1839881445);
                    if (!z3) {
                        c7639sQ2.b0(1839882574);
                        if (d(interfaceC6123mk1).g.isEmpty()) {
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.u();
                        while (r2.hasNext()) {
                            C4506gi.a.a();
                            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                        }
                    }
                    c7639sQ.u();
                    strB = d(interfaceC6123mk1).b();
                    c7639sQ2.b0(1839891551);
                    if (strB != null) {
                        C4506gi.a.a();
                        DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.u();
                    enumC2063Tv1C = d(interfaceC6123mk1).c();
                    if (enumC2063Tv1C == null) {
                        i10 = -1;
                    } else {
                        i10 = L90.a[enumC2063Tv1C.ordinal()];
                    }
                    if (i10 != -1) {
                        c7639sQ2.b0(1839924671);
                        c7639sQ.u();
                    } else if (i10 != z4) {
                        c7639sQ2.b0(1839895939);
                        mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                        iL3 = AbstractC2904ai3.l(c7639sQ);
                        ab1B2 = c7639sQ.B();
                        interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0A3 = C4962iQ.a();
                        if (c7639sQ.A() instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw th;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.E()) {
                            c7639sQ2.m(c4643hD0A3);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                        Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                        mpB3 = C4962iQ.b();
                        if (c7639sQ.E()) {
                            AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                        } else {
                            AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                        }
                        Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                        String strI6 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                        C4506gi.a.a();
                        DA2.b(strI6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                        c7639sQ.t();
                        c7639sQ.u();
                    } else if (i10 != 2) {
                        c7639sQ2.b0(1202649538);
                        String strI7 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                        C4506gi.a.a();
                        DA2.b(strI7, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                        c7639sQ.u();
                    } else if (i10 != i7) {
                        c7639sQ2.b0(1203103719);
                        c7639sQ.u();
                    } else {
                        c7639sQ2.b0(1202880643);
                        String strI8 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                        C4506gi.a.a();
                        DA2.b(strI8, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                        c7639sQ.u();
                    }
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f4));
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                    iL2 = AbstractC2904ai3.l(c7639sQ);
                    ab1B = c7639sQ.B();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0A2 = C4962iQ.a();
                    if (c7639sQ.A() instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.E()) {
                        c7639sQ2.m(c4643hD0A2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                    Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                    mpB2 = C4962iQ.b();
                    if (c7639sQ.E()) {
                        AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                    } else {
                        AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                    c7639sQ2.b0(-1359021746);
                    if (!z10) {
                    }
                    c7639sQ.u();
                    c7639sQ2.b0(-1359010445);
                    if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                        C8864x c8864x2 = new C8864x(c7843tA, c2);
                        C2175Ux1 c2175Ux4 = AbstractC0186Bu.a;
                        C4506gi.a.a();
                        IH.c(c8864x2, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                    } else {
                        C8864x c8864x3 = new C8864x(c7843tA, c2);
                        C2175Ux1 c2175Ux5 = AbstractC0186Bu.a;
                        C4506gi.a.a();
                        IH.c(c8864x3, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                    }
                    c7639sQ.u();
                    if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                        c7639sQ2.b0(820732606);
                        C2175Ux1 c2175Ux6 = AbstractC0186Bu.a;
                        C4506gi.a.a();
                        IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                        c7639sQ.u();
                    } else {
                        c7639sQ2.b0(820967524);
                        IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                        c7639sQ.u();
                    }
                    c7639sQ.t();
                    c7639sQ.t();
                } else {
                    strI = PU1.c(c7639sQ, 1839728822, R.string.settings_safety_capture_test_intro, c7639sQ, false);
                }
                z2 = true;
                c = 3;
                c7639sQ.b0(1839734515);
                if (strI != null) {
                    if (z8) {
                        j = AbstractC5386k03.f().p;
                    } else {
                        j = AbstractC5386k03.f().q;
                    }
                    long j4 = j;
                    if (z8) {
                        za2K = C6536oI.N();
                    } else {
                        za2K = c6536oI5.K();
                    }
                    DA2.b(strI, null, j4, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2K, c7639sQ, 0, 0, 65018);
                } else {
                    interfaceC6123mk1B = interfaceC6123mk1B;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28)), C8427vM.b, AbstractC5416k63.a);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                iL = AbstractC2904ai3.l(c7639sQ);
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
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
                Ve3.g(c7639sQ, C4962iQ.e(), ab1N);
                mpB = C4962iQ.b();
                if (c7639sQ.E()) {
                    AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                } else {
                    AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                }
                Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C);
                if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                    c7639sQ.b0(814675392);
                    InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(c2527Yh2, f2);
                    mmA2 = KM.a(c6536oI4, c1206Lp2, c7639sQ, 48);
                    iL4 = AbstractC2904ai3.l(c7639sQ);
                    ab1B3 = c7639sQ.B();
                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M2);
                    c4643hD0A4 = C4962iQ.a();
                    if (c7639sQ.A() instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.E()) {
                        c7639sQ.m(c4643hD0A4);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.c(), mmA2);
                    Ve3.g(c7639sQ, C4962iQ.e(), ab1B3);
                    mpB4 = C4962iQ.b();
                    if (c7639sQ.E()) {
                        AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                    } else {
                        AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C4);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera, c7639sQ), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI5.K(), c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                    C8518vh c8518vh2 = new C8518vh(bu0G, 11);
                    C2175Ux1 c2175Ux7 = AbstractC0186Bu.a;
                    c1206Lp = c1206Lp2;
                    interfaceC6123mk1 = interfaceC6123mk1B;
                    th = null;
                    interfaceC6123mk2 = interfaceC6123mk4;
                    z3 = z8;
                    c6536oI = c6536oI5;
                    c7639sQ2 = c7639sQ;
                    IH.c(c8518vh2, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.g(), 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.a, c7639sQ, 805306368, 494);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                    AbstractC6905pf3.c(new E0(context, 17), null, false, null, null, null, null, null, null, AbstractC8435vO.b, c7639sQ, 805306368, 510);
                    c2 = 23;
                    c2527Yh1 = c2527Yh2;
                    z4 = true;
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera_hint, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65018);
                    c7639sQ.t();
                    c7639sQ.u();
                    c7843tA = c7843tA2;
                    c6536oI2 = c6536oI3;
                    i8 = 0;
                    i6 = 14;
                } else {
                    c1206Lp = c1206Lp2;
                    z3 = z8;
                    c2527Yh1 = c2527Yh2;
                    c6536oI = c6536oI5;
                    interfaceC6123mk1 = interfaceC6123mk1B;
                    interfaceC6123mk2 = interfaceC6123mk4;
                    z4 = z2;
                    th = null;
                    c7639sQ2 = c7639sQ;
                    c2 = 23;
                    if (z9) {
                        c7639sQ2.b0(-1359134523);
                        InterfaceC5008ib0 interfaceC5008ib1 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                        E0 e1 = new E0(applicationContext, 18);
                        c7639sQ2.b0(-1359132385);
                        i6 = 14;
                        if ((i12 & 14) == 4) {
                            z7 = z4;
                        } else {
                            z7 = false;
                        }
                        objQ = c7639sQ.Q();
                        c6536oI2 = c6536oI3;
                        if (z7) {
                            objQ = new K4(4, kz0);
                            c7639sQ2.l0(objQ);
                        } else {
                            objQ = new K4(4, kz0);
                            c7639sQ2.l0(objQ);
                        }
                        c7639sQ.u();
                        i5 = 0;
                        f(interfaceC5008ib1, e1, (InterfaceC0035Ai0) objQ, c7639sQ2, 0);
                        c7639sQ.u();
                    } else {
                        i5 = 0;
                        c6536oI2 = c6536oI3;
                        i6 = 14;
                        if (((Boolean) interfaceC6123mk8.getValue()).booleanValue()) {
                            c7639sQ2.b0(816677310);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ2), androidx.compose.foundation.layout.a.m(c2527Yh1, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 48, 0, 65016);
                            c7639sQ.u();
                        } else {
                            if (z3) {
                            }
                            i7 = 3;
                            if (((Boolean) interfaceC6123mk7.getValue()).booleanValue()) {
                                objG = AbstractC6494o8.g(-1359113349, -1359112687, c7639sQ2);
                                if (objG == c6536oI2) {
                                    objG = new C7879tJ(interfaceC6123mk7, 18);
                                    c7639sQ2.l0(objG);
                                }
                                c7639sQ.u();
                                c3 = 6;
                                g((InterfaceC0035Ai0) objG, kz0, c7639sQ2, ((i12 << 3) & 112) | 6);
                                c7639sQ.u();
                                i8 = 0;
                                c7843tA = c7843tA2;
                            } else {
                                c3 = 6;
                                c7639sQ2.b0(817268697);
                                int iIntValue2 = ((Number) interfaceC6123mk2.getValue()).intValue();
                                c7639sQ2.b0(-1359107119);
                                if (z10) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                c7639sQ.u();
                                c7843tA = c7843tA2;
                                i8 = 0;
                                a(iIntValue2, z5, interfaceC6289nN0, new C1(28, applicationContext, c7843tA2), new I(c7843tA2, 23), c7639sQ, 512);
                                CA caD2 = d(interfaceC6123mk1);
                                if (((Number) interfaceC6123mk2.getValue()).intValue() == 0) {
                                    z6 = z4;
                                } else {
                                    z6 = false;
                                }
                                e(z3, caD2, z6, ((Number) c2505Yc.d()).floatValue(), c7639sQ, 70);
                                c7639sQ.u();
                            }
                        }
                        c7639sQ.t();
                        float f5 = i6;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f5));
                        c7639sQ2.b0(1839866320);
                        if (!z3) {
                            i9 = 10;
                        } else {
                            i9 = 10;
                        }
                        c7639sQ.u();
                        c7639sQ2.b0(1839881445);
                        if (!z3) {
                            c7639sQ2.b0(1839882574);
                            if (d(interfaceC6123mk1).g.isEmpty()) {
                                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                            }
                            c7639sQ.u();
                            while (r2.hasNext()) {
                                C4506gi.a.a();
                                DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                            }
                        }
                        c7639sQ.u();
                        strB = d(interfaceC6123mk1).b();
                        c7639sQ2.b0(1839891551);
                        if (strB != null) {
                            C4506gi.a.a();
                            DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.u();
                        enumC2063Tv1C = d(interfaceC6123mk1).c();
                        if (enumC2063Tv1C == null) {
                            i10 = -1;
                        } else {
                            i10 = L90.a[enumC2063Tv1C.ordinal()];
                        }
                        if (i10 != -1) {
                            c7639sQ2.b0(1839924671);
                            c7639sQ.u();
                        } else if (i10 != z4) {
                            c7639sQ2.b0(1839895939);
                            mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                            iL3 = AbstractC2904ai3.l(c7639sQ);
                            ab1B2 = c7639sQ.B();
                            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0A3 = C4962iQ.a();
                            if (c7639sQ.A() instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw th;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.E()) {
                                c7639sQ2.m(c4643hD0A3);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                            Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                            mpB3 = C4962iQ.b();
                            if (c7639sQ.E()) {
                                AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                            } else {
                                AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                            }
                            Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                            String strI9 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                            C4506gi.a.a();
                            DA2.b(strI9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                            c7639sQ.t();
                            c7639sQ.u();
                        } else if (i10 != 2) {
                            c7639sQ2.b0(1202649538);
                            String strI10 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                            C4506gi.a.a();
                            DA2.b(strI10, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                            c7639sQ.u();
                        } else if (i10 != i7) {
                            c7639sQ2.b0(1203103719);
                            c7639sQ.u();
                        } else {
                            c7639sQ2.b0(1202880643);
                            String strI11 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                            C4506gi.a.a();
                            DA2.b(strI11, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                            c7639sQ.u();
                        }
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f5));
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                        iL2 = AbstractC2904ai3.l(c7639sQ);
                        ab1B = c7639sQ.B();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0A2 = C4962iQ.a();
                        if (c7639sQ.A() instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw th;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.E()) {
                            c7639sQ2.m(c4643hD0A2);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                        Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                        mpB2 = C4962iQ.b();
                        if (c7639sQ.E()) {
                            AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                        } else {
                            AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                        }
                        Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                        c7639sQ2.b0(-1359021746);
                        if (!z10) {
                        }
                        c7639sQ.u();
                        c7639sQ2.b0(-1359010445);
                        if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                            C8864x c8864x4 = new C8864x(c7843tA, c2);
                            C2175Ux1 c2175Ux8 = AbstractC0186Bu.a;
                            C4506gi.a.a();
                            IH.c(c8864x4, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                        } else {
                            C8864x c8864x5 = new C8864x(c7843tA, c2);
                            C2175Ux1 c2175Ux9 = AbstractC0186Bu.a;
                            C4506gi.a.a();
                            IH.c(c8864x5, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                        }
                        c7639sQ.u();
                        if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                            c7639sQ2.b0(820732606);
                            C2175Ux1 c2175Ux10 = AbstractC0186Bu.a;
                            C4506gi.a.a();
                            IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                            c7639sQ.u();
                        } else {
                            c7639sQ2.b0(820967524);
                            IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                            c7639sQ.u();
                        }
                        c7639sQ.t();
                        c7639sQ.t();
                    }
                    i8 = i5;
                    c7843tA = c7843tA2;
                }
                i7 = 3;
                c3 = 6;
                c7639sQ.t();
                float f6 = i6;
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f6));
                c7639sQ2.b0(1839866320);
                if (!z3) {
                    i9 = 10;
                } else {
                    i9 = 10;
                }
                c7639sQ.u();
                c7639sQ2.b0(1839881445);
                if (!z3) {
                    c7639sQ2.b0(1839882574);
                    if (d(interfaceC6123mk1).g.isEmpty()) {
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.u();
                    while (r2.hasNext()) {
                        C4506gi.a.a();
                        DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                    }
                }
                c7639sQ.u();
                strB = d(interfaceC6123mk1).b();
                c7639sQ2.b0(1839891551);
                if (strB != null) {
                    C4506gi.a.a();
                    DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.u();
                enumC2063Tv1C = d(interfaceC6123mk1).c();
                if (enumC2063Tv1C == null) {
                    i10 = -1;
                } else {
                    i10 = L90.a[enumC2063Tv1C.ordinal()];
                }
                if (i10 != -1) {
                    c7639sQ2.b0(1839924671);
                    c7639sQ.u();
                } else if (i10 != z4) {
                    c7639sQ2.b0(1839895939);
                    mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                    iL3 = AbstractC2904ai3.l(c7639sQ);
                    ab1B2 = c7639sQ.B();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0A3 = C4962iQ.a();
                    if (c7639sQ.A() instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.E()) {
                        c7639sQ2.m(c4643hD0A3);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                    mpB3 = C4962iQ.b();
                    if (c7639sQ.E()) {
                        AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                    } else {
                        AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                    String strI12 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI12, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                    c7639sQ.t();
                    c7639sQ.u();
                } else if (i10 != 2) {
                    c7639sQ2.b0(1202649538);
                    String strI13 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI13, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                    c7639sQ.u();
                } else if (i10 != i7) {
                    c7639sQ2.b0(1203103719);
                    c7639sQ.u();
                } else {
                    c7639sQ2.b0(1202880643);
                    String strI14 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI14, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                    c7639sQ.u();
                }
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f6));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                iL2 = AbstractC2904ai3.l(c7639sQ);
                ab1B = c7639sQ.B();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                c4643hD0A2 = C4962iQ.a();
                if (c7639sQ.A() instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.E()) {
                    c7639sQ2.m(c4643hD0A2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                mpB2 = C4962iQ.b();
                if (c7639sQ.E()) {
                    AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                } else {
                    AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                }
                Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                c7639sQ2.b0(-1359021746);
                if (!z10) {
                }
                c7639sQ.u();
                c7639sQ2.b0(-1359010445);
                if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                    C8864x c8864x6 = new C8864x(c7843tA, c2);
                    C2175Ux1 c2175Ux11 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c8864x6, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                } else {
                    C8864x c8864x7 = new C8864x(c7843tA, c2);
                    C2175Ux1 c2175Ux12 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c8864x7, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                }
                c7639sQ.u();
                if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                    c7639sQ2.b0(820732606);
                    C2175Ux1 c2175Ux13 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                    c7639sQ.u();
                } else {
                    c7639sQ2.b0(820967524);
                    IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                    c7639sQ.u();
                }
                c7639sQ.t();
                c7639sQ.t();
            } else {
                i2 = 1839714230;
                i3 = R.string.settings_safety_capture_title_test;
                z = false;
            }
            strJ = PU1.c(c7639sQ, i2, i3, c7639sQ, z);
            DA2.b(strJ, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65530);
            f = 6;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
            if (z8) {
                strI = PU1.c(c7639sQ, 1839728822, R.string.settings_safety_capture_test_intro, c7639sQ, false);
            } else {
                if (((CA) interfaceC6123mk1B.getValue()).f != null) {
                    c7639sQ.b0(1197109186);
                    c7639sQ.r(false);
                    strI = null;
                } else {
                    c7639sQ.b0(1839732572);
                    iOrdinal = ((CA) interfaceC6123mk1B.getValue()).a.ordinal();
                    if (iOrdinal != 0) {
                        z2 = true;
                        if (iOrdinal != 1) {
                            c = 3;
                            i4 = R.string.settings_safety_capture_step_left;
                        } else if (iOrdinal != 2) {
                            c = 3;
                            if (iOrdinal != 3) {
                                i4 = R.string.settings_safety_capture_step_up;
                            } else if (iOrdinal != 4) {
                                i4 = R.string.settings_safety_capture_step_down;
                            } else {
                                if (iOrdinal == 5) {
                                    throw new C6288nN();
                                }
                                i4 = R.string.settings_safety_capture_step_saving;
                            }
                        } else {
                            c = 3;
                            i4 = R.string.settings_safety_capture_step_right;
                        }
                    } else {
                        z2 = true;
                        c = 3;
                        i4 = R.string.settings_safety_capture_step_straight;
                    }
                    strI = AbstractC5952m63.i(i4, c7639sQ);
                    c7639sQ.r(false);
                }
                c7639sQ.b0(1839734515);
                if (strI != null) {
                    if (z8) {
                        j = AbstractC5386k03.f().p;
                    } else {
                        j = AbstractC5386k03.f().q;
                    }
                    long j5 = j;
                    if (z8) {
                        za2K = C6536oI.N();
                    } else {
                        za2K = c6536oI5.K();
                    }
                    DA2.b(strI, null, j5, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2K, c7639sQ, 0, 0, 65018);
                } else {
                    interfaceC6123mk1B = interfaceC6123mk1B;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28)), C8427vM.b, AbstractC5416k63.a);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                iL = AbstractC2904ai3.l(c7639sQ);
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B3);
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
                Ve3.g(c7639sQ, C4962iQ.e(), ab1N);
                mpB = C4962iQ.b();
                if (c7639sQ.E()) {
                    AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                } else {
                    AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
                }
                Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C);
                if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                    c7639sQ.b0(814675392);
                    InterfaceC3170bi1 interfaceC3170bi1M3 = androidx.compose.foundation.layout.a.m(c2527Yh2, f2);
                    mmA2 = KM.a(c6536oI4, c1206Lp2, c7639sQ, 48);
                    iL4 = AbstractC2904ai3.l(c7639sQ);
                    ab1B3 = c7639sQ.B();
                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M3);
                    c4643hD0A4 = C4962iQ.a();
                    if (c7639sQ.A() instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.E()) {
                        c7639sQ.m(c4643hD0A4);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.c(), mmA2);
                    Ve3.g(c7639sQ, C4962iQ.e(), ab1B3);
                    mpB4 = C4962iQ.b();
                    if (c7639sQ.E()) {
                        AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                    } else {
                        AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C4);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera, c7639sQ), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI5.K(), c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                    C8518vh c8518vh3 = new C8518vh(bu0G, 11);
                    C2175Ux1 c2175Ux14 = AbstractC0186Bu.a;
                    c1206Lp = c1206Lp2;
                    interfaceC6123mk1 = interfaceC6123mk1B;
                    th = null;
                    interfaceC6123mk2 = interfaceC6123mk4;
                    z3 = z8;
                    c6536oI = c6536oI5;
                    c7639sQ2 = c7639sQ;
                    IH.c(c8518vh3, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.g(), 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.a, c7639sQ, 805306368, 494);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                    AbstractC6905pf3.c(new E0(context, 17), null, false, null, null, null, null, null, null, AbstractC8435vO.b, c7639sQ, 805306368, 510);
                    c2 = 23;
                    c2527Yh1 = c2527Yh2;
                    z4 = true;
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera_hint, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65018);
                    c7639sQ.t();
                    c7639sQ.u();
                    c7843tA = c7843tA2;
                    c6536oI2 = c6536oI3;
                    i8 = 0;
                    i6 = 14;
                } else {
                    c1206Lp = c1206Lp2;
                    z3 = z8;
                    c2527Yh1 = c2527Yh2;
                    c6536oI = c6536oI5;
                    interfaceC6123mk1 = interfaceC6123mk1B;
                    interfaceC6123mk2 = interfaceC6123mk4;
                    z4 = z2;
                    th = null;
                    c7639sQ2 = c7639sQ;
                    c2 = 23;
                    if (z9) {
                        c7639sQ2.b0(-1359134523);
                        InterfaceC5008ib0 interfaceC5008ib2 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                        E0 e2 = new E0(applicationContext, 18);
                        c7639sQ2.b0(-1359132385);
                        i6 = 14;
                        if ((i12 & 14) == 4) {
                            z7 = z4;
                        } else {
                            z7 = false;
                        }
                        objQ = c7639sQ.Q();
                        c6536oI2 = c6536oI3;
                        if (z7) {
                            objQ = new K4(4, kz0);
                            c7639sQ2.l0(objQ);
                        } else {
                            objQ = new K4(4, kz0);
                            c7639sQ2.l0(objQ);
                        }
                        c7639sQ.u();
                        i5 = 0;
                        f(interfaceC5008ib2, e2, (InterfaceC0035Ai0) objQ, c7639sQ2, 0);
                        c7639sQ.u();
                    } else {
                        i5 = 0;
                        c6536oI2 = c6536oI3;
                        i6 = 14;
                        if (((Boolean) interfaceC6123mk8.getValue()).booleanValue()) {
                            c7639sQ2.b0(816677310);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ2), androidx.compose.foundation.layout.a.m(c2527Yh1, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 48, 0, 65016);
                            c7639sQ.u();
                        } else {
                            if (z3) {
                            }
                            i7 = 3;
                            if (((Boolean) interfaceC6123mk7.getValue()).booleanValue()) {
                                objG = AbstractC6494o8.g(-1359113349, -1359112687, c7639sQ2);
                                if (objG == c6536oI2) {
                                    objG = new C7879tJ(interfaceC6123mk7, 18);
                                    c7639sQ2.l0(objG);
                                }
                                c7639sQ.u();
                                c3 = 6;
                                g((InterfaceC0035Ai0) objG, kz0, c7639sQ2, ((i12 << 3) & 112) | 6);
                                c7639sQ.u();
                                i8 = 0;
                                c7843tA = c7843tA2;
                            } else {
                                c3 = 6;
                                c7639sQ2.b0(817268697);
                                int iIntValue3 = ((Number) interfaceC6123mk2.getValue()).intValue();
                                c7639sQ2.b0(-1359107119);
                                if (z10) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                c7639sQ.u();
                                c7843tA = c7843tA2;
                                i8 = 0;
                                a(iIntValue3, z5, interfaceC6289nN0, new C1(28, applicationContext, c7843tA2), new I(c7843tA2, 23), c7639sQ, 512);
                                CA caD3 = d(interfaceC6123mk1);
                                if (((Number) interfaceC6123mk2.getValue()).intValue() == 0) {
                                    z6 = z4;
                                } else {
                                    z6 = false;
                                }
                                e(z3, caD3, z6, ((Number) c2505Yc.d()).floatValue(), c7639sQ, 70);
                                c7639sQ.u();
                            }
                        }
                        c7639sQ.t();
                        float f7 = i6;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f7));
                        c7639sQ2.b0(1839866320);
                        if (!z3) {
                            i9 = 10;
                        } else {
                            i9 = 10;
                        }
                        c7639sQ.u();
                        c7639sQ2.b0(1839881445);
                        if (!z3) {
                            c7639sQ2.b0(1839882574);
                            if (d(interfaceC6123mk1).g.isEmpty()) {
                                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                            }
                            c7639sQ.u();
                            while (r2.hasNext()) {
                                C4506gi.a.a();
                                DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                            }
                        }
                        c7639sQ.u();
                        strB = d(interfaceC6123mk1).b();
                        c7639sQ2.b0(1839891551);
                        if (strB != null) {
                            C4506gi.a.a();
                            DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.u();
                        enumC2063Tv1C = d(interfaceC6123mk1).c();
                        if (enumC2063Tv1C == null) {
                            i10 = -1;
                        } else {
                            i10 = L90.a[enumC2063Tv1C.ordinal()];
                        }
                        if (i10 != -1) {
                            c7639sQ2.b0(1839924671);
                            c7639sQ.u();
                        } else if (i10 != z4) {
                            c7639sQ2.b0(1839895939);
                            mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                            iL3 = AbstractC2904ai3.l(c7639sQ);
                            ab1B2 = c7639sQ.B();
                            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0A3 = C4962iQ.a();
                            if (c7639sQ.A() instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw th;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.E()) {
                                c7639sQ2.m(c4643hD0A3);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                            Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                            mpB3 = C4962iQ.b();
                            if (c7639sQ.E()) {
                                AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                            } else {
                                AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                            }
                            Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                            String strI15 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                            C4506gi.a.a();
                            DA2.b(strI15, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                            c7639sQ.t();
                            c7639sQ.u();
                        } else if (i10 != 2) {
                            c7639sQ2.b0(1202649538);
                            String strI16 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                            C4506gi.a.a();
                            DA2.b(strI16, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                            c7639sQ.u();
                        } else if (i10 != i7) {
                            c7639sQ2.b0(1203103719);
                            c7639sQ.u();
                        } else {
                            c7639sQ2.b0(1202880643);
                            String strI17 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                            C4506gi.a.a();
                            DA2.b(strI17, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                            c7639sQ.u();
                        }
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f7));
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                        iL2 = AbstractC2904ai3.l(c7639sQ);
                        ab1B = c7639sQ.B();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0A2 = C4962iQ.a();
                        if (c7639sQ.A() instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw th;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.E()) {
                            c7639sQ2.m(c4643hD0A2);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                        Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                        mpB2 = C4962iQ.b();
                        if (c7639sQ.E()) {
                            AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                        } else {
                            AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                        }
                        Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                        c7639sQ2.b0(-1359021746);
                        if (!z10) {
                        }
                        c7639sQ.u();
                        c7639sQ2.b0(-1359010445);
                        if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                            C8864x c8864x8 = new C8864x(c7843tA, c2);
                            C2175Ux1 c2175Ux15 = AbstractC0186Bu.a;
                            C4506gi.a.a();
                            IH.c(c8864x8, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                        } else {
                            C8864x c8864x9 = new C8864x(c7843tA, c2);
                            C2175Ux1 c2175Ux16 = AbstractC0186Bu.a;
                            C4506gi.a.a();
                            IH.c(c8864x9, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                        }
                        c7639sQ.u();
                        if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                            c7639sQ2.b0(820732606);
                            C2175Ux1 c2175Ux17 = AbstractC0186Bu.a;
                            C4506gi.a.a();
                            IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                            c7639sQ.u();
                        } else {
                            c7639sQ2.b0(820967524);
                            IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                            c7639sQ.u();
                        }
                        c7639sQ.t();
                        c7639sQ.t();
                    }
                    i8 = i5;
                    c7843tA = c7843tA2;
                }
                i7 = 3;
                c3 = 6;
                c7639sQ.t();
                float f8 = i6;
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f8));
                c7639sQ2.b0(1839866320);
                if (!z3) {
                    i9 = 10;
                } else {
                    i9 = 10;
                }
                c7639sQ.u();
                c7639sQ2.b0(1839881445);
                if (!z3) {
                    c7639sQ2.b0(1839882574);
                    if (d(interfaceC6123mk1).g.isEmpty()) {
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.u();
                    while (r2.hasNext()) {
                        C4506gi.a.a();
                        DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                    }
                }
                c7639sQ.u();
                strB = d(interfaceC6123mk1).b();
                c7639sQ2.b0(1839891551);
                if (strB != null) {
                    C4506gi.a.a();
                    DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.u();
                enumC2063Tv1C = d(interfaceC6123mk1).c();
                if (enumC2063Tv1C == null) {
                    i10 = -1;
                } else {
                    i10 = L90.a[enumC2063Tv1C.ordinal()];
                }
                if (i10 != -1) {
                    c7639sQ2.b0(1839924671);
                    c7639sQ.u();
                } else if (i10 != z4) {
                    c7639sQ2.b0(1839895939);
                    mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                    iL3 = AbstractC2904ai3.l(c7639sQ);
                    ab1B2 = c7639sQ.B();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0A3 = C4962iQ.a();
                    if (c7639sQ.A() instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.E()) {
                        c7639sQ2.m(c4643hD0A3);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                    mpB3 = C4962iQ.b();
                    if (c7639sQ.E()) {
                        AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                    } else {
                        AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                    String strI18 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI18, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                    c7639sQ.t();
                    c7639sQ.u();
                } else if (i10 != 2) {
                    c7639sQ2.b0(1202649538);
                    String strI19 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI19, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                    c7639sQ.u();
                } else if (i10 != i7) {
                    c7639sQ2.b0(1203103719);
                    c7639sQ.u();
                } else {
                    c7639sQ2.b0(1202880643);
                    String strI110 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI110, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                    c7639sQ.u();
                }
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f8));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                iL2 = AbstractC2904ai3.l(c7639sQ);
                ab1B = c7639sQ.B();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                c4643hD0A2 = C4962iQ.a();
                if (c7639sQ.A() instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.E()) {
                    c7639sQ2.m(c4643hD0A2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                mpB2 = C4962iQ.b();
                if (c7639sQ.E()) {
                    AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                } else {
                    AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                }
                Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                c7639sQ2.b0(-1359021746);
                if (!z10) {
                }
                c7639sQ.u();
                c7639sQ2.b0(-1359010445);
                if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                    C8864x c8864x10 = new C8864x(c7843tA, c2);
                    C2175Ux1 c2175Ux18 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c8864x10, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                } else {
                    C8864x c8864x11 = new C8864x(c7843tA, c2);
                    C2175Ux1 c2175Ux19 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c8864x11, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                }
                c7639sQ.u();
                if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                    c7639sQ2.b0(820732606);
                    C2175Ux1 c2175Ux110 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                    c7639sQ.u();
                } else {
                    c7639sQ2.b0(820967524);
                    IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                    c7639sQ.u();
                }
                c7639sQ.t();
                c7639sQ.t();
            }
            z2 = true;
            c = 3;
            c7639sQ.b0(1839734515);
            if (strI != null) {
                if (z8) {
                    j = AbstractC5386k03.f().p;
                } else {
                    j = AbstractC5386k03.f().q;
                }
                long j6 = j;
                if (z8) {
                    za2K = C6536oI.N();
                } else {
                    za2K = c6536oI5.K();
                }
                DA2.b(strI, null, j6, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, za2K, c7639sQ, 0, 0, 65018);
            } else {
                interfaceC6123mk1B = interfaceC6123mk1B;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B4 = androidx.compose.foundation.a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28)), C8427vM.b, AbstractC5416k63.a);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            iL = AbstractC2904ai3.l(c7639sQ);
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B4);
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
            Ve3.g(c7639sQ, C4962iQ.e(), ab1N);
            mpB = C4962iQ.b();
            if (c7639sQ.E()) {
                AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
            } else {
                AbstractC6494o8.n(iL, c7639sQ, iL, mpB);
            }
            Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C);
            if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                c7639sQ.b0(814675392);
                InterfaceC3170bi1 interfaceC3170bi1M4 = androidx.compose.foundation.layout.a.m(c2527Yh2, f2);
                mmA2 = KM.a(c6536oI4, c1206Lp2, c7639sQ, 48);
                iL4 = AbstractC2904ai3.l(c7639sQ);
                ab1B3 = c7639sQ.B();
                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M4);
                c4643hD0A4 = C4962iQ.a();
                if (c7639sQ.A() instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.E()) {
                    c7639sQ.m(c4643hD0A4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.c(), mmA2);
                Ve3.g(c7639sQ, C4962iQ.e(), ab1B3);
                mpB4 = C4962iQ.b();
                if (c7639sQ.E()) {
                    AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                } else {
                    AbstractC6494o8.n(iL4, c7639sQ, iL4, mpB4);
                }
                Ve3.g(c7639sQ, C4962iQ.d(), interfaceC3170bi1C4);
                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera, c7639sQ), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI5.K(), c7639sQ, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                C8518vh c8518vh4 = new C8518vh(bu0G, 11);
                C2175Ux1 c2175Ux111 = AbstractC0186Bu.a;
                c1206Lp = c1206Lp2;
                interfaceC6123mk1 = interfaceC6123mk1B;
                th = null;
                interfaceC6123mk2 = interfaceC6123mk4;
                z3 = z8;
                c6536oI = c6536oI5;
                c7639sQ2 = c7639sQ;
                IH.c(c8518vh4, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.g(), 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.a, c7639sQ, 805306368, 494);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f));
                AbstractC6905pf3.c(new E0(context, 17), null, false, null, null, null, null, null, null, AbstractC8435vO.b, c7639sQ, 805306368, 510);
                c2 = 23;
                c2527Yh1 = c2527Yh2;
                z4 = true;
                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_need_camera_hint, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65018);
                c7639sQ.t();
                c7639sQ.u();
                c7843tA = c7843tA2;
                c6536oI2 = c6536oI3;
                i8 = 0;
                i6 = 14;
            } else {
                c1206Lp = c1206Lp2;
                z3 = z8;
                c2527Yh1 = c2527Yh2;
                c6536oI = c6536oI5;
                interfaceC6123mk1 = interfaceC6123mk1B;
                interfaceC6123mk2 = interfaceC6123mk4;
                z4 = z2;
                th = null;
                c7639sQ2 = c7639sQ;
                c2 = 23;
                if (z9) {
                    c7639sQ2.b0(-1359134523);
                    InterfaceC5008ib0 interfaceC5008ib3 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                    E0 e3 = new E0(applicationContext, 18);
                    c7639sQ2.b0(-1359132385);
                    i6 = 14;
                    if ((i12 & 14) == 4) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    objQ = c7639sQ.Q();
                    c6536oI2 = c6536oI3;
                    if (z7) {
                        objQ = new K4(4, kz0);
                        c7639sQ2.l0(objQ);
                    } else {
                        objQ = new K4(4, kz0);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ.u();
                    i5 = 0;
                    f(interfaceC5008ib3, e3, (InterfaceC0035Ai0) objQ, c7639sQ2, 0);
                    c7639sQ.u();
                } else {
                    i5 = 0;
                    c6536oI2 = c6536oI3;
                    i6 = 14;
                    if (((Boolean) interfaceC6123mk8.getValue()).booleanValue()) {
                        c7639sQ2.b0(816677310);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ2), androidx.compose.foundation.layout.a.m(c2527Yh1, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 48, 0, 65016);
                        c7639sQ.u();
                    } else {
                        if (z3) {
                        }
                        i7 = 3;
                        if (((Boolean) interfaceC6123mk7.getValue()).booleanValue()) {
                            objG = AbstractC6494o8.g(-1359113349, -1359112687, c7639sQ2);
                            if (objG == c6536oI2) {
                                objG = new C7879tJ(interfaceC6123mk7, 18);
                                c7639sQ2.l0(objG);
                            }
                            c7639sQ.u();
                            c3 = 6;
                            g((InterfaceC0035Ai0) objG, kz0, c7639sQ2, ((i12 << 3) & 112) | 6);
                            c7639sQ.u();
                            i8 = 0;
                            c7843tA = c7843tA2;
                        } else {
                            c3 = 6;
                            c7639sQ2.b0(817268697);
                            int iIntValue4 = ((Number) interfaceC6123mk2.getValue()).intValue();
                            c7639sQ2.b0(-1359107119);
                            if (z10) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            c7639sQ.u();
                            c7843tA = c7843tA2;
                            i8 = 0;
                            a(iIntValue4, z5, interfaceC6289nN0, new C1(28, applicationContext, c7843tA2), new I(c7843tA2, 23), c7639sQ, 512);
                            CA caD4 = d(interfaceC6123mk1);
                            if (((Number) interfaceC6123mk2.getValue()).intValue() == 0) {
                                z6 = z4;
                            } else {
                                z6 = false;
                            }
                            e(z3, caD4, z6, ((Number) c2505Yc.d()).floatValue(), c7639sQ, 70);
                            c7639sQ.u();
                        }
                    }
                    c7639sQ.t();
                    float f9 = i6;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f9));
                    c7639sQ2.b0(1839866320);
                    if (!z3) {
                        i9 = 10;
                    } else {
                        i9 = 10;
                    }
                    c7639sQ.u();
                    c7639sQ2.b0(1839881445);
                    if (!z3) {
                        c7639sQ2.b0(1839882574);
                        if (d(interfaceC6123mk1).g.isEmpty()) {
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.u();
                        while (r2.hasNext()) {
                            C4506gi.a.a();
                            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                        }
                    }
                    c7639sQ.u();
                    strB = d(interfaceC6123mk1).b();
                    c7639sQ2.b0(1839891551);
                    if (strB != null) {
                        C4506gi.a.a();
                        DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.u();
                    enumC2063Tv1C = d(interfaceC6123mk1).c();
                    if (enumC2063Tv1C == null) {
                        i10 = -1;
                    } else {
                        i10 = L90.a[enumC2063Tv1C.ordinal()];
                    }
                    if (i10 != -1) {
                        c7639sQ2.b0(1839924671);
                        c7639sQ.u();
                    } else if (i10 != z4) {
                        c7639sQ2.b0(1839895939);
                        mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                        iL3 = AbstractC2904ai3.l(c7639sQ);
                        ab1B2 = c7639sQ.B();
                        interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0A3 = C4962iQ.a();
                        if (c7639sQ.A() instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw th;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.E()) {
                            c7639sQ2.m(c4643hD0A3);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                        Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                        mpB3 = C4962iQ.b();
                        if (c7639sQ.E()) {
                            AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                        } else {
                            AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                        }
                        Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                        String strI111 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                        C4506gi.a.a();
                        DA2.b(strI111, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                        c7639sQ.t();
                        c7639sQ.u();
                    } else if (i10 != 2) {
                        c7639sQ2.b0(1202649538);
                        String strI112 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                        C4506gi.a.a();
                        DA2.b(strI112, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                        c7639sQ.u();
                    } else if (i10 != i7) {
                        c7639sQ2.b0(1203103719);
                        c7639sQ.u();
                    } else {
                        c7639sQ2.b0(1202880643);
                        String strI113 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                        C4506gi.a.a();
                        DA2.b(strI113, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                        c7639sQ.u();
                    }
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f9));
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
                    iL2 = AbstractC2904ai3.l(c7639sQ);
                    ab1B = c7639sQ.B();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0A2 = C4962iQ.a();
                    if (c7639sQ.A() instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.E()) {
                        c7639sQ2.m(c4643hD0A2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
                    Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
                    mpB2 = C4962iQ.b();
                    if (c7639sQ.E()) {
                        AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                    } else {
                        AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
                    c7639sQ2.b0(-1359021746);
                    if (!z10) {
                    }
                    c7639sQ.u();
                    c7639sQ2.b0(-1359010445);
                    if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                        C8864x c8864x12 = new C8864x(c7843tA, c2);
                        C2175Ux1 c2175Ux112 = AbstractC0186Bu.a;
                        C4506gi.a.a();
                        IH.c(c8864x12, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                    } else {
                        C8864x c8864x13 = new C8864x(c7843tA, c2);
                        C2175Ux1 c2175Ux113 = AbstractC0186Bu.a;
                        C4506gi.a.a();
                        IH.c(c8864x13, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
                    }
                    c7639sQ.u();
                    if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                        c7639sQ2.b0(820732606);
                        C2175Ux1 c2175Ux114 = AbstractC0186Bu.a;
                        C4506gi.a.a();
                        IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                        c7639sQ.u();
                    } else {
                        c7639sQ2.b0(820967524);
                        IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                        c7639sQ.u();
                    }
                    c7639sQ.t();
                    c7639sQ.t();
                }
                i8 = i5;
                c7843tA = c7843tA2;
            }
            i7 = 3;
            c3 = 6;
            c7639sQ.t();
            float f10 = i6;
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f10));
            c7639sQ2.b0(1839866320);
            if (!z3) {
                i9 = 10;
            } else {
                i9 = 10;
            }
            c7639sQ.u();
            c7639sQ2.b0(1839881445);
            if (!z3) {
                c7639sQ2.b0(1839882574);
                if (d(interfaceC6123mk1).g.isEmpty()) {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_no_face, c7639sQ2), null, AbstractC5386k03.i(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.u();
                while (r2.hasNext()) {
                    C4506gi.a.a();
                    DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                }
            }
            c7639sQ.u();
            strB = d(interfaceC6123mk1).b();
            c7639sQ2.b0(1839891551);
            if (strB != null) {
                C4506gi.a.a();
                DA2.b(strB, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ, 0, 0, 65530);
            }
            c7639sQ.u();
            enumC2063Tv1C = d(interfaceC6123mk1).c();
            if (enumC2063Tv1C == null) {
                i10 = -1;
            } else {
                i10 = L90.a[enumC2063Tv1C.ordinal()];
            }
            if (i10 != -1) {
                c7639sQ2.b0(1839924671);
                c7639sQ.u();
            } else if (i10 != z4) {
                c7639sQ2.b0(1839895939);
                mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ2, 48);
                iL3 = AbstractC2904ai3.l(c7639sQ);
                ab1B2 = c7639sQ.B();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                c4643hD0A3 = C4962iQ.a();
                if (c7639sQ.A() instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.E()) {
                    c7639sQ2.m(c4643hD0A3);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.c(), mmA);
                Ve3.g(c7639sQ2, C4962iQ.e(), ab1B2);
                mpB3 = C4962iQ.b();
                if (c7639sQ.E()) {
                    AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                } else {
                    AbstractC6494o8.n(iL3, c7639sQ2, iL3, mpB3);
                }
                Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C3);
                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_saved, c7639sQ2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 384, 0, 65530);
                String strI114 = AbstractC5952m63.i(R.string.settings_safety_capture_saved_hint, c7639sQ2);
                C4506gi.a.a();
                DA2.b(strI114, null, C4506gi.c().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                c7639sQ.t();
                c7639sQ.u();
            } else if (i10 != 2) {
                c7639sQ2.b0(1202649538);
                String strI115 = AbstractC5952m63.i(R.string.settings_safety_capture_inconsistent, c7639sQ2);
                C4506gi.a.a();
                DA2.b(strI115, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                c7639sQ.u();
            } else if (i10 != i7) {
                c7639sQ2.b0(1203103719);
                c7639sQ.u();
            } else {
                c7639sQ2.b0(1202880643);
                String strI116 = AbstractC5952m63.i(R.string.settings_safety_capture_save_failed, c7639sQ2);
                C4506gi.a.a();
                DA2.b(strI116, null, C4506gi.c().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, c6536oI.K(), c7639sQ, 0, 0, 65018);
                c7639sQ.u();
            }
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f10));
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(i9), C8289uq0.X, c7639sQ2, c3);
            iL2 = AbstractC2904ai3.l(c7639sQ);
            ab1B = c7639sQ.B();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            c4643hD0A2 = C4962iQ.a();
            if (c7639sQ.A() instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.E()) {
                c7639sQ2.m(c4643hD0A2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.c(), c3118bX1B);
            Ve3.g(c7639sQ2, C4962iQ.e(), ab1B);
            mpB2 = C4962iQ.b();
            if (c7639sQ.E()) {
                AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
            } else {
                AbstractC6494o8.n(iL2, c7639sQ2, iL2, mpB2);
            }
            Ve3.g(c7639sQ2, C4962iQ.d(), interfaceC3170bi1C2);
            c7639sQ2.b0(-1359021746);
            if (!z10) {
            }
            c7639sQ.u();
            c7639sQ2.b0(-1359010445);
            if (d(interfaceC6123mk1).c() != EnumC2063Tv1.P) {
                C8864x c8864x14 = new C8864x(c7843tA, c2);
                C2175Ux1 c2175Ux115 = AbstractC0186Bu.a;
                C4506gi.a.a();
                IH.c(c8864x14, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
            } else {
                C8864x c8864x15 = new C8864x(c7843tA, c2);
                C2175Ux1 c2175Ux116 = AbstractC0186Bu.a;
                C4506gi.a.a();
                IH.c(c8864x15, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.d, c7639sQ, 805306368, 494);
            }
            c7639sQ.u();
            if (d(interfaceC6123mk1).c() == EnumC2063Tv1.O) {
                c7639sQ2.b0(820732606);
                C2175Ux1 c2175Ux117 = AbstractC0186Bu.a;
                C4506gi.a.a();
                IH.c(kz0, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.e, c7639sQ, (i12 & 14) | 805306368, 494);
                c7639sQ.u();
            } else {
                c7639sQ2.b0(820967524);
                IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.f, c7639sQ, (i12 & 14) | 805306368, 510);
                c7639sQ.u();
            }
            c7639sQ.t();
            c7639sQ.t();
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.e(new O4(i, 4, kz0));
        }
    }

    public static final CA d(InterfaceC6123mk1 interfaceC6123mk1) {
        return (CA) interfaceC6123mk1.getValue();
    }

    public static final void e(boolean z, CA ca, boolean z2, float f, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-389026630);
        BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "guide");
        C5407k5 c5407k5 = AbstractC6207n40.d;
        C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(1100, 0, c5407k5, 2), 1, 4), "arrows", c7639sQ, 29112, 0);
        C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(2200, 0, c5407k5, 2), 1, 4), "sweep", c7639sQ, 29112, 0);
        InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(ca.d, Ea3.h(180, 0, null, 6), "progress", null, c7639sQ, 3120, 20);
        C4506gi.a.a();
        AbstractC6106mg3.a(d.c, new G90(z, C4506gi.c().k, ca.c == 7, ca, z2, f, interfaceC2232Vl2B, c9184yA0C2, c9184yA0C), c7639sQ, 6);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new H90(z, ca, z2, f, i);
        }
    }

    public static final void f(InterfaceC5008ib0 interfaceC5008ib0, E0 e0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1442036933);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC5008ib0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(e0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh1, 24);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (interfaceC5008ib0 instanceof C3936eb0) {
                c7639sQ.b0(149652880);
                C3936eb0 c3936eb0 = (C3936eb0) interfaceC5008ib0;
                long j = 1000000;
                String strJ = AbstractC5952m63.j(R.string.settings_safety_capture_model_downloading, new Object[]{String.valueOf(c3936eb0.a / j), String.valueOf(c3936eb0.b / j)}, c7639sQ);
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                int i4 = i2;
                DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
                I90 i90 = new I90(interfaceC5008ib0, 0);
                InterfaceC3170bi1 interfaceC3170bi1P = d.p(c2527Yh1, 220);
                c4506gi.a();
                AbstractC3341cM1.b(i90, interfaceC3170bi1P, C4506gi.c().k, 0L, 0, 0.0f, null, c7639sQ, 48, 120);
                AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC8435vO.g, c7639sQ, ((i4 >> 6) & 14) | 805306368, 510);
                c7639sQ.r(false);
            } else {
                int i5 = i2;
                if (interfaceC5008ib0 instanceof C4204fb0) {
                    c7639sQ.b0(150557088);
                    String strJ2 = AbstractC5952m63.j(R.string.settings_safety_capture_model_failed, new Object[]{AbstractC7055qD2.p(((C4204fb0) interfaceC5008ib0).a).toLowerCase(Locale.ROOT).replace('_', ' ')}, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strJ2, null, C4506gi.c().o, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    AbstractC6905pf3.c(e0, null, false, null, null, null, null, null, null, AbstractC8435vO.h, c7639sQ, ((i5 >> 3) & 14) | 805306368, 510);
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC8435vO.i, c7639sQ, ((i5 >> 6) & 14) | 805306368, 510);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(151143670);
                    String strI = AbstractC5952m63.i(R.string.settings_safety_capture_model_getting_ready, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                    AbstractC6905pf3.c(e0, null, false, null, null, null, null, null, null, AbstractC8435vO.j, c7639sQ, ((i5 >> 3) & 14) | 805306368, 510);
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC8435vO.k, c7639sQ, ((i5 >> 6) & 14) | 805306368, 510);
                    c7639sQ.r(false);
                }
            }
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new J90(interfaceC5008ib0, e0, interfaceC0035Ai0, i, 0);
        }
    }

    public static final void g(InterfaceC0035Ai0 interfaceC0035Ai0, KZ0 kz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1674213667);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(kz0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-820474924);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh1, 24);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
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
            C1309Mp c1309Mp = C8289uq0.Y;
            c7639sQ.b0(-193335099);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C7879tJ(interfaceC6123mk1, 20);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(c2527Yh1, false, null, null, (InterfaceC0035Ai0) objQ2, 7);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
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
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            c7639sQ.b0(2024129535);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C7540s3(interfaceC6123mk1, 27);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC7591sE.a(zBooleanValue, (InterfaceC0139Bi0) objQ3, null, false, AbstractC2899ah3.b(C4506gi.c().k, c7639sQ), null, c7639sQ, 48);
            String strI = AbstractC5952m63.i(R.string.settings_safety_faces_present_consent, c7639sQ);
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            boolean zBooleanValue2 = ((Boolean) AbstractC6494o8.i(c2527Yh1, 14, c7639sQ, interfaceC6123mk1)).booleanValue();
            C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
            c4506gi.a();
            IH.c(interfaceC0035Ai0, null, zBooleanValue2, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8435vO.n, c7639sQ, (i3 & 14) | 805306368, 490);
            AbstractC6905pf3.c(kz0, null, false, null, null, null, null, null, null, AbstractC8435vO.o, c7639sQ, ((i3 >> 3) & 14) | 805306368, 510);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(interfaceC0035Ai0, kz0, i, 7);
        }
    }

    public static final void h(V90 v90, int i, C7639sQ c7639sQ, int i2) {
        long jB;
        long j;
        char c;
        char c2;
        int i3;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(937488332);
        int i4 = (i2 & 14) == 0 ? (c7639sQ2.g(v90) ? 4 : 2) | i2 : i2;
        if ((i2 & 112) == 0) {
            i4 |= c7639sQ2.e(i) ? 32 : 16;
        }
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5954m70 c5954m70 = V90.R;
            ArrayList arrayList = new ArrayList();
            c5954m70.getClass();
            C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
            while (c2974b0.hasNext()) {
                Object next = c2974b0.next();
                if (((V90) next) != V90.P) {
                    arrayList.add(next);
                }
            }
            C7184qi c7184qiG = AbstractC8255ui.g(6);
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ2, 54);
            int i5 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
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
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ2.b0(1175280802);
            boolean z2 = false;
            int i6 = 0;
            for (Object obj : arrayList) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                V90 v91 = (V90) obj;
                boolean z3 = i6 < i ? true : z2;
                boolean z4 = v91 == v90 ? true : z2;
                long j2 = a;
                if (z3) {
                    jB = C8427vM.b(0.18f, j2);
                } else if (z4) {
                    C4506gi.a.a();
                    jB = C8427vM.b(0.22f, C4506gi.c().k);
                } else {
                    jB = C8427vM.b(0.06f, C8427vM.d);
                }
                if (!z3) {
                    if (z4) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().p;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().q;
                    }
                }
                long j3 = j2;
                InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a()), jB, AbstractC5416k63.a);
                float f = 1;
                if (z4) {
                    C4506gi.a.a();
                    j = C4506gi.c().k;
                } else {
                    j = C8427vM.g;
                }
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(C4401gJ2.b(f, j, interfaceC3170bi1B, RW1.a()), 10, 5);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, z2);
                int i8 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!z) {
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
                String str = z3 ? "✓ " : "";
                int iOrdinal = v91.ordinal();
                if (iOrdinal == 0) {
                    c = 4;
                    c2 = 2;
                    i3 = R.string.settings_safety_capture_chip_straight;
                } else if (iOrdinal != 1) {
                    c2 = 2;
                    if (iOrdinal == 2) {
                        c = 4;
                        i3 = R.string.settings_safety_capture_chip_right;
                    } else if (iOrdinal != 3) {
                        c = 4;
                        if (iOrdinal == 4) {
                            i3 = R.string.settings_safety_capture_chip_down;
                        } else {
                            if (iOrdinal != 5) {
                                throw new C6288nN();
                            }
                            i3 = R.string.settings_safety_capture_step_saving;
                        }
                    } else {
                        c = 4;
                        i3 = R.string.settings_safety_capture_chip_up;
                    }
                } else {
                    c = 4;
                    c2 = 2;
                    i3 = R.string.settings_safety_capture_chip_left;
                }
                DA2.b(AbstractC3708dj.j(str, AbstractC5952m63.i(i3, c7639sQ2)), null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                c7639sQ2 = c7639sQ;
                i6 = i7;
                z = z;
                c2527Yh1 = c2527Yh1;
                z2 = false;
            }
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(z2);
            c7639sQ3.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new K90(v90, i, i2, 0);
        }
    }

    public static final void i(C7843tA c7843tA, W90 w90) {
        Object nu1;
        Object value;
        Object value2;
        ArrayList arrayList;
        int i = 1;
        c7843tA.f = true;
        ArrayList arrayList2 = w90.b;
        int size = arrayList2.size();
        float fMin = 1.0f;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            int size2 = arrayList2.size();
            int i4 = i3;
            while (i4 < size2) {
                float[] fArr = (float[]) arrayList2.get(i2);
                float[] fArr2 = (float[]) arrayList2.get(i4);
                float fSqrt = 0.0f;
                if (fArr.length != fArr2.length || fArr.length == 0) {
                    arrayList = arrayList2;
                } else {
                    int length = fArr.length;
                    double d = 0.0d;
                    double d2 = 0.0d;
                    double d3 = 0.0d;
                    int i5 = 0;
                    while (i5 < length) {
                        float f = fArr[i5];
                        float f2 = fArr2[i5];
                        d2 += (double) (f * f2);
                        d += (double) (f * f);
                        d3 += (double) (f2 * f2);
                        i5++;
                        arrayList2 = arrayList2;
                    }
                    arrayList = arrayList2;
                    if (d >= 1.0E-12d && d3 >= 1.0E-12d) {
                        fSqrt = (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
                    }
                }
                fMin = Math.min(fMin, fSqrt);
                i = 1;
                i4++;
                arrayList2 = arrayList;
            }
            i2 = i3;
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("FACE enrol views=" + w90.b.size() + " consistency=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fMin)}, i)));
        if (fMin < 0.45f) {
            C2544Yl2 c2544Yl2 = c7843tA.h;
            do {
                value2 = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value2, CA.a((CA) value2, null, 0, 0, 0.0f, false, EnumC2063Tv1.P, null, null, 223)));
            EnumC5964m90 enumC5964m90 = EnumC5964m90.P;
            C2544Yl2 c2544Yl3 = AbstractC6500o90.c;
            C5696l90 c5696l90 = new C5696l90(enumC5964m90, c7843tA.b, c7843tA.c, SystemClock.elapsedRealtime());
            c2544Yl3.getClass();
            c2544Yl3.j(null, c5696l90);
            return;
        }
        String str = c7843tA.b;
        if (AbstractC8011tn2.o(str)) {
            str = AbstractC2894ag3.b(c7843tA.c, "boss") ? "Boss" : "Someone";
        }
        C9561zb0 c9561zb0 = C9561zb0.a;
        try {
            nu1 = C9561zb0.i(str, C9561zb0.b.contains(c7843tA.c) ? c7843tA.c : "family", w90.b);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z = !(nu1 instanceof NU1);
        C2544Yl2 c2544Yl4 = c7843tA.h;
        do {
            value = c2544Yl4.getValue();
        } while (!c2544Yl4.h(value, CA.a((CA) value, null, 0, 0, 0.0f, false, z ? EnumC2063Tv1.O : EnumC2063Tv1.Q, null, null, 223)));
        EnumC5964m90 enumC5964m91 = z ? EnumC5964m90.O : EnumC5964m90.Q;
        C2544Yl2 c2544Yl5 = AbstractC6500o90.c;
        C5696l90 c5696l91 = new C5696l90(enumC5964m91, c7843tA.b, c7843tA.c, SystemClock.elapsedRealtime());
        c2544Yl5.getClass();
        c2544Yl5.j(null, c5696l91);
    }

    public static final String j(Context context, P90 p90) {
        C3401cb0 c3401cb0 = p90.b;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3401cb0.c)}, 1));
        C3134bb0 c3134bb0 = c3401cb0.b;
        String strValueOf = String.valueOf(c3134bb0 != null ? c3134bb0.b : null);
        int iOrdinal = c3401cb0.a.ordinal();
        if (iOrdinal == 0) {
            return AbstractC8765wc3.h(context, R.string.settings_safety_capture_live_sure, strValueOf, str);
        }
        if (iOrdinal == 1) {
            return AbstractC8765wc3.h(context, R.string.settings_safety_capture_live_maybe, strValueOf, str);
        }
        if (iOrdinal == 2) {
            return AbstractC8765wc3.h(context, R.string.settings_safety_capture_live_unknown, str);
        }
        if (iOrdinal == 3) {
            return AbstractC8765wc3.h(context, R.string.settings_safety_capture_live_too_far, new Object[0]);
        }
        throw new C6288nN();
    }
}
