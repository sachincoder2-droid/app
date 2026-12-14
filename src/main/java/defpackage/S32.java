package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class S32 {
    public static final long a = Qh3.d(4281652121L);
    public static final ExecutorService b = Executors.newSingleThreadExecutor();

    public static final void a(boolean z, InterfaceC6289nN0 interfaceC6289nN0, K32 k32, C5891lt1 c5891lt1, K32 k33, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(502950830);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1750969373);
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
        Object objI = AbstractC9355yo2.i(-1750965554, c7639sQ, false);
        if (objI == obj) {
            objI = Executors.newSingleThreadExecutor();
            c7639sQ.l0(objI);
        }
        ExecutorService executorService = (ExecutorService) objI;
        c7639sQ.r(false);
        A03.a(UG2.a, new C7036q90(executorService, 2), c7639sQ);
        A03.a(Boolean.valueOf(z), new C6074ma1(z, context, wk2, executorService, interfaceC6289nN0, k32, k33, c5891lt1), c7639sQ);
        a.a(new C8375v90(wk2, 3), d.c, null, c7639sQ, 48);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1317Mr(z, interfaceC6289nN0, k32, c5891lt1, k33, i);
        }
    }

    public static final void b(C4335g42 c4335g42, float f, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1024265856);
        C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "selfie"), 0.0f, 1.0f, Ea3.d(Ea3.h(1100, 0, AbstractC6207n40.d, 2), 1, 4), "arrow", c7639sQ, 29112, 0);
        InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(c4335g42.d, Ea3.h(150, 0, null, 6), "hold", null, c7639sQ, 3120, 20);
        C4506gi.a.a();
        AbstractC6106mg3.a(d.c, new H32(c4335g42.b == null && c4335g42.c != null, c4335g42, C4506gi.c().k, f, interfaceC2232Vl2B, c9184yA0C), c7639sQ, 6);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2926ao0(c4335g42, f, i, 4);
        }
    }

    public static final void c(InterfaceC5008ib0 interfaceC5008ib0, DV0 dv0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1536717439);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC5008ib0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(dv0) ? 32 : 16;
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
                c7639sQ.b0(-637196370);
                String strI = AbstractC5952m63.i(R.string.toolsui_selfie_model_wait, c7639sQ);
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                int i4 = i2;
                DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
                I90 i90 = new I90(interfaceC5008ib0, 2);
                InterfaceC3170bi1 interfaceC3170bi1P = d.p(c2527Yh1, 220);
                c4506gi.a();
                AbstractC3341cM1.b(i90, interfaceC3170bi1P, C4506gi.c().k, 0L, 0, 0.0f, null, c7639sQ, 48, 120);
                AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC6832pP.h, c7639sQ, ((i4 >> 6) & 14) | 805306368, 510);
                c7639sQ.r(false);
            } else {
                int i5 = i2;
                if (interfaceC5008ib0 instanceof C4204fb0) {
                    c7639sQ.b0(-636510557);
                    String strJ = AbstractC5952m63.j(R.string.settings_safety_capture_model_failed, new Object[]{AbstractC7055qD2.p(((C4204fb0) interfaceC5008ib0).a).toLowerCase(Locale.ROOT).replace('_', ' ')}, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().o, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    AbstractC6905pf3.c(dv0, null, false, null, null, null, null, null, null, AbstractC6832pP.i, c7639sQ, ((i5 >> 3) & 14) | 805306368, 510);
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC6832pP.j, c7639sQ, ((i5 >> 6) & 14) | 805306368, 510);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-635931663);
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_selfie_model_wait, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    AbstractC6905pf3.c(dv0, null, false, null, null, null, null, null, null, AbstractC6832pP.k, c7639sQ, ((i5 >> 3) & 14) | 805306368, 510);
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC6832pP.l, c7639sQ, ((i5 >> 6) & 14) | 805306368, 510);
                    c7639sQ.r(false);
                }
            }
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new J90(interfaceC5008ib0, dv0, interfaceC0035Ai0, i, 1);
        }
    }

    public static final void d(C8518vh c8518vh, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(248676789);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(c8518vh) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh1, 16);
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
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
            String strI = AbstractC5952m63.i(R.string.settings_safety_capture_need_camera, c7639sQ);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
            C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
            c4506gi.a();
            IH.c(c8518vh, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.f, c7639sQ, (i2 & 14) | 805306368, 494);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            AbstractC6905pf3.c(new DV0(context, 26), null, false, null, null, null, null, null, null, AbstractC6832pP.g, c7639sQ, 805306368, 510);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_capture_need_camera_hint, c7639sQ);
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 15, c8518vh);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x036a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0377  */
    /* JADX WARN: Code duplicated, block: B:110:0x0390  */
    /* JADX WARN: Code duplicated, block: B:112:0x039c  */
    /* JADX WARN: Code duplicated, block: B:121:0x041a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0427  */
    /* JADX WARN: Code duplicated, block: B:127:0x0456  */
    /* JADX WARN: Code duplicated, block: B:129:0x045d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0461  */
    /* JADX WARN: Code duplicated, block: B:133:0x0470  */
    /* JADX WARN: Code duplicated, block: B:137:0x0482  */
    /* JADX WARN: Code duplicated, block: B:140:0x0495  */
    /* JADX WARN: Code duplicated, block: B:141:0x04c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:145:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:148:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:152:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:154:0x0534  */
    /* JADX WARN: Code duplicated, block: B:156:0x054a  */
    /* JADX WARN: Code duplicated, block: B:157:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:159:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x0624  */
    /* JADX WARN: Code duplicated, block: B:164:0x0667  */
    /* JADX WARN: Code duplicated, block: B:167:0x068a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0696  */
    /* JADX WARN: Code duplicated, block: B:171:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:173:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:177:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:178:0x0715  */
    /* JADX WARN: Code duplicated, block: B:181:0x072d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:213:0x07da  */
    /* JADX WARN: Code duplicated, block: B:215:0x0817  */
    /* JADX WARN: Code duplicated, block: B:218:0x0829  */
    /* JADX WARN: Code duplicated, block: B:220:0x0833  */
    /* JADX WARN: Code duplicated, block: B:222:0x087e  */
    /* JADX WARN: Code duplicated, block: B:226:0x0896  */
    /* JADX WARN: Code duplicated, block: B:229:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:231:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:233:0x0904  */
    /* JADX WARN: Code duplicated, block: B:236:0x0912  */
    /* JADX WARN: Code duplicated, block: B:238:0x0920  */
    /* JADX WARN: Code duplicated, block: B:243:0x093d  */
    /* JADX WARN: Code duplicated, block: B:257:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:259:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:261:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:262:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:271:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:273:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:83:0x030a  */
    /* JADX WARN: Code duplicated, block: B:85:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x030f  */
    /* JADX WARN: Code duplicated, block: B:89:0x031c  */
    /* JADX WARN: Code duplicated, block: B:92:0x032d  */
    /* JADX WARN: Code duplicated, block: B:94:0x033f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0350  */
    /* JADX WARN: Code duplicated, block: B:97:0x0352  */
    public static final void e(KZ0 kz0, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        int iOrdinal;
        boolean z;
        int i3;
        int i4;
        String strC;
        EnumC6246nC1 enumC6246nC1;
        EnumC6246nC1 enumC6246nC2;
        EnumC6246nC1 enumC6246nC3;
        long j;
        long j2;
        GD0 gd0;
        boolean z2;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i5;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        EnumC6246nC1 enumC6246nC4;
        C4643hD0 c4643hD0;
        InterfaceC6123mk1 interfaceC6123mk2;
        int i6;
        MP mp2;
        MP mp3;
        C3532d42 c3532d42;
        Throwable th;
        C2527Yh1 c2527Yh1;
        InterfaceC2142Up0 interfaceC2142Up0;
        InterfaceC5041ii interfaceC5041ii;
        EnumC6246nC1 enumC6246nC5;
        boolean z3;
        Object objQ;
        boolean z4;
        EnumC6246nC1 enumC6246nC6;
        InterfaceC6123mk1 interfaceC6123mk3;
        String str;
        C3118bX1 c3118bX1B;
        int i7;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        int iOrdinal2;
        C7639sQ c7639sQ2;
        C3532d42 c3532d43;
        boolean z5;
        boolean z6;
        String str2;
        boolean z7;
        String strC2;
        int i8;
        int i9;
        long j3;
        EnumC2997b42 enumC2997b42;
        int i10;
        int i11;
        c7639sQ.d0(1038020434);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(kz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            kz0 = kz0;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            InterfaceC2142Up0 interfaceC2142Up1 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
            c7639sQ.b0(2012304887);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ2 == c6536oI) {
                objQ2 = (B32) E32.b.getValue();
                c7639sQ.l0(objQ2);
            }
            B32 b32 = (B32) objQ2;
            Object objI = AbstractC9355yo2.i(2012306811, c7639sQ, false);
            if (objI == c6536oI) {
                String str3 = b32 != null ? b32.a : null;
                if (str3 == null) {
                    str3 = "";
                }
                objI = new C3532d42(str3);
                c7639sQ.l0(objI);
            }
            C3532d42 c3532d44 = (C3532d42) objI;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(c3532d44.h, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(AbstractC6078mb0.j, c7639sQ);
            c7639sQ.b0(2012312884);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = AbstractC1329Mu.b(AbstractC4986iW.d(context, "android.permission.CAMERA") == 0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ3;
            c7639sQ.r(false);
            I2 i12 = new I2(6);
            c7639sQ.b0(2012321472);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = new C4187fX0(interfaceC6123mk4, 28);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(i12, (InterfaceC0139Bi0) objQ4, c7639sQ, 56);
            A03.a(interfaceC6289nN0, new C9179y90(interfaceC6289nN0, context, interfaceC6123mk4, 1), c7639sQ);
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new J32(bu0G, interfaceC6123mk4, applicationContext, null), ug2);
            A03.a(ug2, new K32(c3532d44, 0), c7639sQ);
            boolean z8 = ((InterfaceC5008ib0) interfaceC6123mk1F.getValue()) instanceof C4740hb0;
            c7639sQ.b0(2012377932);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI) {
                objQ5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ5);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ5;
            c7639sQ.r(false);
            A03.e(c7639sQ, new M32(z8, applicationContext, interfaceC6123mk5, null), Boolean.valueOf(z8));
            boolean z9 = ((Boolean) interfaceC6123mk4.getValue()).booleanValue() && z8 && !((Boolean) interfaceC6123mk5.getValue()).booleanValue();
            EnumC6246nC1 enumC6246nC7 = ((C4335g42) interfaceC6123mk1B.getValue()).a;
            EnumC6246nC1 enumC6246nC8 = EnumC6246nC1.O;
            EnumC6246nC1 enumC6246nC9 = EnumC6246nC1.P;
            EnumC6246nC1 enumC6246nC10 = EnumC6246nC1.Q;
            boolean z10 = enumC6246nC7 == enumC6246nC8 || ((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC9 || ((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC10;
            c7639sQ.b0(2012389844);
            boolean z11 = z9 && z10 && !((Boolean) c7639sQ.l(AbstractC6877pa0.a)).booleanValue();
            c7639sQ.r(false);
            boolean z12 = z9;
            A03.e(c7639sQ, new N32(c3532d44, interfaceC2142Up1, applicationContext, interfaceC6123mk1B, null), ((C4335g42) interfaceC6123mk1B.getValue()).a);
            c7639sQ.b0(2012412133);
            Object objQ6 = c7639sQ.Q();
            if (objQ6 == c6536oI) {
                objQ6 = PU0.a(0.0f);
                c7639sQ.l0(objQ6);
            }
            C2505Yc c2505Yc = (C2505Yc) objQ6;
            c7639sQ.r(false);
            boolean z13 = z10;
            A03.e(c7639sQ, new O32(interfaceC2142Up1, c2505Yc, interfaceC6123mk1B, null), ((C4335g42) interfaceC6123mk1B.getValue()).a);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            FillElement fillElement = d.c;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.a(fillElement, AbstractC5386k03.e(), null, 6), 20, 16);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i13 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            InterfaceC5041ii interfaceC5041ii2 = c7639sQ.a;
            if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            MP mp4 = C4962iQ.f;
            Ve3.g(c7639sQ, mp4, mmA);
            MP mp5 = C4962iQ.e;
            Ve3.g(c7639sQ, mp5, ab1N3);
            MP mp6 = C4962iQ.g;
            if (c7639sQ.O) {
                interfaceC6123mk1 = interfaceC6123mk4;
            } else {
                interfaceC6123mk1 = interfaceC6123mk4;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i13))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                DA2.b(AbstractC5952m63.i(R.string.toolsui_selfie_label, c7639sQ), null, AbstractC5386k03.f().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
                DA2.b(PU1.d(c2527Yh2, 4, c7639sQ, R.string.toolsui_selfie_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65530);
                iOrdinal = ((C4335g42) AbstractC6494o8.i(c2527Yh2, 6, c7639sQ, interfaceC6123mk1B)).a.ordinal();
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        c7639sQ.b0(1659536563);
                        enumC2997b42 = ((C4335g42) interfaceC6123mk1B.getValue()).h;
                        if (enumC2997b42 == null) {
                            i10 = -1;
                        } else {
                            i10 = Q32.a[enumC2997b42.ordinal()];
                        }
                        if (i10 != -1 || i10 == 1) {
                            i11 = R.string.toolsui_selfie_timeout_no_face;
                        } else {
                            i11 = i10 != 2 ? R.string.toolsui_selfie_timeout_pose : R.string.toolsui_selfie_timeout_dark;
                        }
                        strC = AbstractC5952m63.i(i11, c7639sQ);
                        c7639sQ.r(false);
                    } else if (iOrdinal != 5) {
                        i3 = 1659541878;
                        i4 = R.string.toolsui_selfie_intro;
                        z = false;
                    } else {
                        c7639sQ.b0(1659538987);
                        String str4 = ((C4335g42) interfaceC6123mk1B.getValue()).i;
                        strC = AbstractC5952m63.j(R.string.toolsui_selfie_failed, new Object[]{str4 != null ? str4 : ""}, c7639sQ);
                        c7639sQ.r(false);
                    }
                    String str5 = strC;
                    enumC6246nC1 = ((C4335g42) interfaceC6123mk1B.getValue()).a;
                    enumC6246nC2 = EnumC6246nC1.S;
                    enumC6246nC3 = EnumC6246nC1.R;
                    long j4 = a;
                    if (enumC6246nC1 != enumC6246nC2 || ((C4335g42) interfaceC6123mk1B.getValue()).a == EnumC6246nC1.T) {
                        j = AbstractC5386k03.f().o;
                    } else {
                        if (((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC3) {
                            z11 = z11;
                            j2 = j4;
                        } else {
                            j = AbstractC5386k03.f().q;
                        }
                        DA2.b(str5, null, j2, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28));
                        long j5 = C8427vM.b;
                        gd0 = AbstractC5416k63.a;
                        InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, j5, gd0);
                        if (z11 || ((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC10) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(interfaceC3170bi1B, z2, null, null, new P32(applicationContext, c3532d44, interfaceC2142Up1, 0), 6);
                        interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                        i5 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                        enumC6246nC4 = enumC6246nC10;
                        if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD1);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                        Ve3.g(c7639sQ, mp5, ab1N);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                        }
                        Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                        if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                            c7639sQ.b0(1582995955);
                            d(new C8518vh(bu0G, 27), c7639sQ, 0);
                            c7639sQ.r(false);
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            mp2 = mp6;
                            mp3 = mp4;
                            interfaceC2142Up0 = interfaceC2142Up1;
                            enumC6246nC4 = enumC6246nC4;
                            enumC6246nC5 = enumC6246nC9;
                            c3532d42 = c3532d44;
                            th = null;
                            c4643hD0 = c4643hD1;
                            c2527Yh1 = c2527Yh2;
                            interfaceC5041ii = interfaceC5041ii2;
                            i6 = 14;
                        } else if (z8) {
                            enumC6246nC4 = enumC6246nC4;
                            if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                                c7639sQ.b0(1828532912);
                                DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                                c7639sQ.r(false);
                                interfaceC6123mk2 = interfaceC6123mk1B;
                                i6 = 14;
                                mp2 = mp6;
                                mp3 = mp4;
                                applicationContext = applicationContext;
                                enumC6246nC5 = enumC6246nC9;
                                c4643hD0 = c4643hD1;
                                c3532d42 = c3532d44;
                                th = null;
                                c2527Yh1 = c2527Yh2;
                                interfaceC2142Up0 = interfaceC2142Up1;
                                interfaceC5041ii = interfaceC5041ii2;
                            } else {
                                c4643hD0 = c4643hD1;
                                if (((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC3 || ((C4335g42) interfaceC6123mk1B.getValue()).f == null) {
                                    interfaceC6123mk2 = interfaceC6123mk1B;
                                    i6 = 14;
                                    mp2 = mp6;
                                    mp3 = mp4;
                                    applicationContext = applicationContext;
                                    c3532d42 = c3532d44;
                                    th = null;
                                    c2527Yh1 = c2527Yh2;
                                    interfaceC2142Up0 = interfaceC2142Up1;
                                    interfaceC5041ii = interfaceC5041ii2;
                                    c7639sQ.b0(1829083472);
                                    a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                                    c7639sQ.b0(1583035356);
                                    if (z13) {
                                        b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                                    }
                                    c7639sQ.r(false);
                                    if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                        enumC6246nC5 = enumC6246nC9;
                                        if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                            applicationContext = applicationContext;
                                            i6 = 14;
                                            DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                        }
                                        c7639sQ.r(false);
                                    } else {
                                        enumC6246nC5 = enumC6246nC9;
                                    }
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(1583016002);
                                    mp3 = mp4;
                                    interfaceC6123mk2 = interfaceC6123mk1B;
                                    mp2 = mp6;
                                    th = null;
                                    c2527Yh1 = c2527Yh2;
                                    c3532d42 = c3532d44;
                                    interfaceC2142Up0 = interfaceC2142Up1;
                                    interfaceC5041ii = interfaceC5041ii2;
                                    AbstractC5030if3.b(new C6613ob(((C4335g42) interfaceC6123mk1B.getValue()).f), null, fillElement, C6044mT.a, c7639sQ, 25016, 232);
                                    c7639sQ.r(false);
                                    i6 = 14;
                                    applicationContext = applicationContext;
                                    enumC6246nC5 = enumC6246nC9;
                                    c4643hD0 = c4643hD0;
                                }
                            }
                        } else {
                            c7639sQ.b0(1582999459);
                            InterfaceC5008ib0 interfaceC5008ib0 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                            DV0 dv0 = new DV0(applicationContext, 27);
                            c7639sQ.b0(1583001845);
                            if ((i2 & 14) == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z3 || objQ == c6536oI) {
                                objQ = new K4(16, kz0);
                                c7639sQ.l0(objQ);
                            }
                            c7639sQ.r(false);
                            c(interfaceC5008ib0, dv0, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                            c7639sQ.r(false);
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            mp2 = mp6;
                            mp3 = mp4;
                            enumC6246nC5 = enumC6246nC9;
                            c3532d42 = c3532d44;
                            th = null;
                            c4643hD0 = c4643hD1;
                            c2527Yh1 = c2527Yh2;
                            interfaceC5041ii = interfaceC5041ii2;
                            i6 = 14;
                            interfaceC2142Up0 = interfaceC2142Up1;
                        }
                        c7639sQ.b0(1583048427);
                        if (((Number) c2505Yc.d()).floatValue() > 0.0f) {
                            z4 = false;
                            AbstractC1837Rr.a(androidx.compose.foundation.a.b(fillElement, C8427vM.b(((Number) c2505Yc.d()).floatValue(), C8427vM.d), gd0), c7639sQ, 0);
                        } else {
                            z4 = false;
                        }
                        c7639sQ.r(z4);
                        c7639sQ.r(true);
                        float f = i6;
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                        c7639sQ.b0(1659629693);
                        if (z12 || !z13) {
                            enumC6246nC6 = enumC6246nC4;
                        } else {
                            enumC6246nC6 = enumC6246nC4;
                            if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC6) {
                                i9 = 1659632214;
                                z7 = false;
                            } else {
                                z7 = false;
                                if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                    i9 = 1659635190;
                                } else if (((C4335g42) interfaceC6123mk2.getValue()).b != null) {
                                    c7639sQ.b0(1659637871);
                                    switch (((C4335g42) interfaceC6123mk2.getValue()).b.ordinal()) {
                                        case 0:
                                            i8 = R.string.toolsui_selfie_hint_no_face;
                                            break;
                                        case 1:
                                            i8 = R.string.toolsui_selfie_hint_dark;
                                            break;
                                        case 2:
                                            i8 = R.string.toolsui_selfie_hint_too_far;
                                            break;
                                        case 3:
                                            i8 = R.string.toolsui_selfie_hint_too_close;
                                            break;
                                        case 4:
                                            i8 = R.string.toolsui_selfie_hint_move_up;
                                            break;
                                        case 5:
                                            i8 = R.string.toolsui_selfie_hint_move_down;
                                            break;
                                        case 6:
                                            i8 = R.string.toolsui_selfie_hint_off_centre;
                                            break;
                                        case 7:
                                            i8 = R.string.toolsui_selfie_hint_turned;
                                            break;
                                        case 8:
                                            i8 = R.string.toolsui_selfie_hint_tilted;
                                            break;
                                        default:
                                            throw new C6288nN();
                                    }
                                    strC2 = AbstractC5952m63.i(i8, c7639sQ);
                                    c7639sQ.r(false);
                                } else if (((C4335g42) interfaceC6123mk2.getValue()).c != null) {
                                    strC2 = PU1.c(c7639sQ, 1659640250, R.string.toolsui_selfie_hint_hold, c7639sQ, false);
                                } else {
                                    c7639sQ.b0(-90686858);
                                    c7639sQ.r(false);
                                    strC2 = " ";
                                }
                                String str6 = strC2;
                                if (((C4335g42) interfaceC6123mk2.getValue()).b == null) {
                                    j3 = j4;
                                } else {
                                    j3 = AbstractC5386k03.f().q;
                                }
                                DA2.b(str6, null, j3, 0L, null, C1794Rg0.U, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 196608, 0, 64986);
                            }
                            strC2 = PU1.c(c7639sQ, i9, R.string.toolsui_selfie_smile, c7639sQ, z7);
                            String str7 = strC2;
                            if (((C4335g42) interfaceC6123mk2.getValue()).b == null) {
                                j3 = j4;
                            } else {
                                j3 = AbstractC5386k03.f().q;
                            }
                            DA2.b(str7, null, j3, 0L, null, C1794Rg0.U, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 196608, 0, 64986);
                        }
                        interfaceC6123mk3 = interfaceC6123mk2;
                        if (((C4335g42) AbstractC6494o8.h(c7639sQ, false, 1659651717, interfaceC6123mk3)).a == enumC6246nC3) {
                            str2 = c3532d42.a;
                            if (!AbstractC8011tn2.o(str2)) {
                                DA2.b(AbstractC5952m63.j(R.string.toolsui_selfie_send_hint, new Object[]{str2}, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                            }
                        }
                        c7639sQ.r(false);
                        str = ((C4335g42) interfaceC6123mk3.getValue()).j;
                        c7639sQ.b0(1659661389);
                        if (str != null) {
                            DA2.b(str, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                        }
                        c7639sQ.r(false);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                        i7 = c7639sQ.P;
                        ab1N2 = c7639sQ.n();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw th;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp3, c3118bX1B);
                        Ve3.g(c7639sQ, mp5, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                            AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                        }
                        Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                        iOrdinal2 = ((C4335g42) interfaceC6123mk3.getValue()).a.ordinal();
                        if (iOrdinal2 != 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                            c7639sQ2 = c7639sQ;
                            c3532d43 = c3532d42;
                            c7639sQ2.b0(1831306172);
                            c7639sQ2.b0(1583095598);
                            if (z12) {
                                P32 p32 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                                if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                                IH.c(p32, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                            }
                            c7639sQ2.r(r12);
                            IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                            c7639sQ2.r(false);
                        } else if (iOrdinal2 != 3) {
                            if (iOrdinal2 == 4 || iOrdinal2 == 5) {
                                c7639sQ.b0(1832139948);
                                C4956iO1 c4956iO1 = new C4956iO1(c3532d42, 7);
                                C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                                IH.c(c4956iO1, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.d, c7639sQ, 805306368, 494);
                                IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.e, c7639sQ, (i2 & 14) | 805306368, 510);
                                c7639sQ.r(false);
                                c7639sQ2 = c7639sQ;
                            } else {
                                c7639sQ.b0(1832505562);
                                c7639sQ.r(false);
                                kz0 = kz0;
                                z6 = true;
                                c7639sQ2 = c7639sQ;
                            }
                            c7639sQ2.r(z6);
                            c7639sQ2.r(z6);
                        } else {
                            c7639sQ.b0(1583114026);
                            C2175Ux1 c2175Ux3 = AbstractC0186Bu.a;
                            c7639sQ2 = c7639sQ;
                            IH.c(kz0, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.c, c7639sQ, 805306368 | (i2 & 14), 494);
                            c7639sQ2.r(false);
                        }
                        z6 = true;
                        c7639sQ2.r(z6);
                        c7639sQ2.r(z6);
                    }
                    j2 = j;
                    DA2.b(str5, null, j2, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28));
                    long j6 = C8427vM.b;
                    gd0 = AbstractC5416k63.a;
                    InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(interfaceC3170bi1A2, j6, gd0);
                    if (z11) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1E2 = androidx.compose.foundation.a.e(interfaceC3170bi1B2, z2, null, null, new P32(applicationContext, c3532d44, interfaceC2142Up1, 0), 6);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    i5 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
                    enumC6246nC4 = enumC6246nC10;
                    if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, mp5, ab1N);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                    } else {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                    if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        c7639sQ.b0(1582995955);
                        d(new C8518vh(bu0G, 27), c7639sQ, 0);
                        c7639sQ.r(false);
                        interfaceC6123mk2 = interfaceC6123mk1B;
                        mp2 = mp6;
                        mp3 = mp4;
                        interfaceC2142Up0 = interfaceC2142Up1;
                        enumC6246nC4 = enumC6246nC4;
                        enumC6246nC5 = enumC6246nC9;
                        c3532d42 = c3532d44;
                        th = null;
                        c4643hD0 = c4643hD1;
                        c2527Yh1 = c2527Yh2;
                        interfaceC5041ii = interfaceC5041ii2;
                        i6 = 14;
                    } else if (z8) {
                        c7639sQ.b0(1582999459);
                        InterfaceC5008ib0 interfaceC5008ib1 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                        DV0 dv1 = new DV0(applicationContext, 27);
                        c7639sQ.b0(1583001845);
                        if ((i2 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z3) {
                            objQ = new K4(16, kz0);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new K4(16, kz0);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        c(interfaceC5008ib1, dv1, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                        c7639sQ.r(false);
                        interfaceC6123mk2 = interfaceC6123mk1B;
                        mp2 = mp6;
                        mp3 = mp4;
                        enumC6246nC5 = enumC6246nC9;
                        c3532d42 = c3532d44;
                        th = null;
                        c4643hD0 = c4643hD1;
                        c2527Yh1 = c2527Yh2;
                        interfaceC5041ii = interfaceC5041ii2;
                        i6 = 14;
                        interfaceC2142Up0 = interfaceC2142Up1;
                    } else {
                        enumC6246nC4 = enumC6246nC4;
                        if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                            c7639sQ.b0(1828532912);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                            c7639sQ.r(false);
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            i6 = 14;
                            mp2 = mp6;
                            mp3 = mp4;
                            applicationContext = applicationContext;
                            enumC6246nC5 = enumC6246nC9;
                            c4643hD0 = c4643hD1;
                            c3532d42 = c3532d44;
                            th = null;
                            c2527Yh1 = c2527Yh2;
                            interfaceC2142Up0 = interfaceC2142Up1;
                            interfaceC5041ii = interfaceC5041ii2;
                        } else {
                            c4643hD0 = c4643hD1;
                            if (((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC3) {
                                interfaceC6123mk2 = interfaceC6123mk1B;
                                i6 = 14;
                                mp2 = mp6;
                                mp3 = mp4;
                                applicationContext = applicationContext;
                                c3532d42 = c3532d44;
                                th = null;
                                c2527Yh1 = c2527Yh2;
                                interfaceC2142Up0 = interfaceC2142Up1;
                                interfaceC5041ii = interfaceC5041ii2;
                                c7639sQ.b0(1829083472);
                                a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                                c7639sQ.b0(1583035356);
                                if (z13) {
                                    b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                                }
                                c7639sQ.r(false);
                                if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                    enumC6246nC5 = enumC6246nC9;
                                    if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                        applicationContext = applicationContext;
                                        i6 = 14;
                                        DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                    }
                                    c7639sQ.r(false);
                                } else {
                                    enumC6246nC5 = enumC6246nC9;
                                }
                                c7639sQ.r(false);
                            } else {
                                interfaceC6123mk2 = interfaceC6123mk1B;
                                i6 = 14;
                                mp2 = mp6;
                                mp3 = mp4;
                                applicationContext = applicationContext;
                                c3532d42 = c3532d44;
                                th = null;
                                c2527Yh1 = c2527Yh2;
                                interfaceC2142Up0 = interfaceC2142Up1;
                                interfaceC5041ii = interfaceC5041ii2;
                                c7639sQ.b0(1829083472);
                                a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                                c7639sQ.b0(1583035356);
                                if (z13) {
                                    b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                                }
                                c7639sQ.r(false);
                                if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                    enumC6246nC5 = enumC6246nC9;
                                    if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                        applicationContext = applicationContext;
                                        i6 = 14;
                                        DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                    }
                                    c7639sQ.r(false);
                                } else {
                                    enumC6246nC5 = enumC6246nC9;
                                }
                                c7639sQ.r(false);
                            }
                        }
                    }
                    c7639sQ.b0(1583048427);
                    if (((Number) c2505Yc.d()).floatValue() > 0.0f) {
                        z4 = false;
                        AbstractC1837Rr.a(androidx.compose.foundation.a.b(fillElement, C8427vM.b(((Number) c2505Yc.d()).floatValue(), C8427vM.d), gd0), c7639sQ, 0);
                    } else {
                        z4 = false;
                    }
                    c7639sQ.r(z4);
                    c7639sQ.r(true);
                    float f2 = i6;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    c7639sQ.b0(1659629693);
                    if (z12) {
                        enumC6246nC6 = enumC6246nC4;
                    } else {
                        enumC6246nC6 = enumC6246nC4;
                    }
                    interfaceC6123mk3 = interfaceC6123mk2;
                    if (((C4335g42) AbstractC6494o8.h(c7639sQ, false, 1659651717, interfaceC6123mk3)).a == enumC6246nC3) {
                        str2 = c3532d42.a;
                        if (!AbstractC8011tn2.o(str2)) {
                            DA2.b(AbstractC5952m63.j(R.string.toolsui_selfie_send_hint, new Object[]{str2}, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                        }
                    }
                    c7639sQ.r(false);
                    str = ((C4335g42) interfaceC6123mk3.getValue()).j;
                    c7639sQ.b0(1659661389);
                    if (str != null) {
                        DA2.b(str, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                    i7 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp3, c3118bX1B);
                    Ve3.g(c7639sQ, mp5, ab1N2);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    } else {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                    iOrdinal2 = ((C4335g42) interfaceC6123mk3.getValue()).a.ordinal();
                    if (iOrdinal2 != 0) {
                        c7639sQ2 = c7639sQ;
                        c3532d43 = c3532d42;
                        c7639sQ2.b0(1831306172);
                        c7639sQ2.b0(1583095598);
                        if (z12) {
                            P32 p33 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                            if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            C2175Ux1 c2175Ux4 = AbstractC0186Bu.a;
                            IH.c(p33, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                        }
                        c7639sQ2.r(r12);
                        IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                        c7639sQ2.r(false);
                        z6 = true;
                    } else {
                        c7639sQ2 = c7639sQ;
                        c3532d43 = c3532d42;
                        c7639sQ2.b0(1831306172);
                        c7639sQ2.b0(1583095598);
                        if (z12) {
                            P32 p34 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                            if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            C2175Ux1 c2175Ux5 = AbstractC0186Bu.a;
                            IH.c(p34, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                        }
                        c7639sQ2.r(r12);
                        IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                        c7639sQ2.r(false);
                        z6 = true;
                    }
                    c7639sQ2.r(z6);
                    c7639sQ2.r(z6);
                } else {
                    z = false;
                    i3 = 1659534038;
                    i4 = R.string.toolsui_selfie_saved;
                }
                strC = PU1.c(c7639sQ, i3, i4, c7639sQ, z);
                String str8 = strC;
                enumC6246nC1 = ((C4335g42) interfaceC6123mk1B.getValue()).a;
                enumC6246nC2 = EnumC6246nC1.S;
                enumC6246nC3 = EnumC6246nC1.R;
                long j7 = a;
                if (enumC6246nC1 != enumC6246nC2) {
                    j = AbstractC5386k03.f().o;
                    j2 = j;
                } else {
                    j = AbstractC5386k03.f().o;
                    j2 = j;
                }
                DA2.b(str8, null, j2, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28));
                long j8 = C8427vM.b;
                gd0 = AbstractC5416k63.a;
                InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(interfaceC3170bi1A3, j8, gd0);
                if (z11) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1E3 = androidx.compose.foundation.a.e(interfaceC3170bi1B3, z2, null, null, new P32(applicationContext, c3532d44, interfaceC2142Up1, 0), 6);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E3);
                enumC6246nC4 = enumC6246nC10;
                if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp5, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                } else {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    c7639sQ.b0(1582995955);
                    d(new C8518vh(bu0G, 27), c7639sQ, 0);
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk1B;
                    mp2 = mp6;
                    mp3 = mp4;
                    interfaceC2142Up0 = interfaceC2142Up1;
                    enumC6246nC4 = enumC6246nC4;
                    enumC6246nC5 = enumC6246nC9;
                    c3532d42 = c3532d44;
                    th = null;
                    c4643hD0 = c4643hD1;
                    c2527Yh1 = c2527Yh2;
                    interfaceC5041ii = interfaceC5041ii2;
                    i6 = 14;
                } else if (z8) {
                    c7639sQ.b0(1582999459);
                    InterfaceC5008ib0 interfaceC5008ib2 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                    DV0 dv2 = new DV0(applicationContext, 27);
                    c7639sQ.b0(1583001845);
                    if ((i2 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z3) {
                        objQ = new K4(16, kz0);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new K4(16, kz0);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    c(interfaceC5008ib2, dv2, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk1B;
                    mp2 = mp6;
                    mp3 = mp4;
                    enumC6246nC5 = enumC6246nC9;
                    c3532d42 = c3532d44;
                    th = null;
                    c4643hD0 = c4643hD1;
                    c2527Yh1 = c2527Yh2;
                    interfaceC5041ii = interfaceC5041ii2;
                    i6 = 14;
                    interfaceC2142Up0 = interfaceC2142Up1;
                } else {
                    enumC6246nC4 = enumC6246nC4;
                    if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                        c7639sQ.b0(1828532912);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                        c7639sQ.r(false);
                        interfaceC6123mk2 = interfaceC6123mk1B;
                        i6 = 14;
                        mp2 = mp6;
                        mp3 = mp4;
                        applicationContext = applicationContext;
                        enumC6246nC5 = enumC6246nC9;
                        c4643hD0 = c4643hD1;
                        c3532d42 = c3532d44;
                        th = null;
                        c2527Yh1 = c2527Yh2;
                        interfaceC2142Up0 = interfaceC2142Up1;
                        interfaceC5041ii = interfaceC5041ii2;
                    } else {
                        c4643hD0 = c4643hD1;
                        if (((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC3) {
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            i6 = 14;
                            mp2 = mp6;
                            mp3 = mp4;
                            applicationContext = applicationContext;
                            c3532d42 = c3532d44;
                            th = null;
                            c2527Yh1 = c2527Yh2;
                            interfaceC2142Up0 = interfaceC2142Up1;
                            interfaceC5041ii = interfaceC5041ii2;
                            c7639sQ.b0(1829083472);
                            a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                            c7639sQ.b0(1583035356);
                            if (z13) {
                                b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                            }
                            c7639sQ.r(false);
                            if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                enumC6246nC5 = enumC6246nC9;
                                if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                    applicationContext = applicationContext;
                                    i6 = 14;
                                    DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                }
                                c7639sQ.r(false);
                            } else {
                                enumC6246nC5 = enumC6246nC9;
                            }
                            c7639sQ.r(false);
                        } else {
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            i6 = 14;
                            mp2 = mp6;
                            mp3 = mp4;
                            applicationContext = applicationContext;
                            c3532d42 = c3532d44;
                            th = null;
                            c2527Yh1 = c2527Yh2;
                            interfaceC2142Up0 = interfaceC2142Up1;
                            interfaceC5041ii = interfaceC5041ii2;
                            c7639sQ.b0(1829083472);
                            a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                            c7639sQ.b0(1583035356);
                            if (z13) {
                                b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                            }
                            c7639sQ.r(false);
                            if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                enumC6246nC5 = enumC6246nC9;
                                if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                    applicationContext = applicationContext;
                                    i6 = 14;
                                    DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                }
                                c7639sQ.r(false);
                            } else {
                                enumC6246nC5 = enumC6246nC9;
                            }
                            c7639sQ.r(false);
                        }
                    }
                }
                c7639sQ.b0(1583048427);
                if (((Number) c2505Yc.d()).floatValue() > 0.0f) {
                    z4 = false;
                    AbstractC1837Rr.a(androidx.compose.foundation.a.b(fillElement, C8427vM.b(((Number) c2505Yc.d()).floatValue(), C8427vM.d), gd0), c7639sQ, 0);
                } else {
                    z4 = false;
                }
                c7639sQ.r(z4);
                c7639sQ.r(true);
                float f3 = i6;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
                c7639sQ.b0(1659629693);
                if (z12) {
                    enumC6246nC6 = enumC6246nC4;
                } else {
                    enumC6246nC6 = enumC6246nC4;
                }
                interfaceC6123mk3 = interfaceC6123mk2;
                if (((C4335g42) AbstractC6494o8.h(c7639sQ, false, 1659651717, interfaceC6123mk3)).a == enumC6246nC3) {
                    str2 = c3532d42.a;
                    if (!AbstractC8011tn2.o(str2)) {
                        DA2.b(AbstractC5952m63.j(R.string.toolsui_selfie_send_hint, new Object[]{str2}, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    }
                }
                c7639sQ.r(false);
                str = ((C4335g42) interfaceC6123mk3.getValue()).j;
                c7639sQ.b0(1659661389);
                if (str != null) {
                    DA2.b(str, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                Ve3.g(c7639sQ, mp5, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                iOrdinal2 = ((C4335g42) interfaceC6123mk3.getValue()).a.ordinal();
                if (iOrdinal2 != 0) {
                    c7639sQ2 = c7639sQ;
                    c3532d43 = c3532d42;
                    c7639sQ2.b0(1831306172);
                    c7639sQ2.b0(1583095598);
                    if (z12) {
                        P32 p35 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                        if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        C2175Ux1 c2175Ux6 = AbstractC0186Bu.a;
                        IH.c(p35, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                    }
                    c7639sQ2.r(r12);
                    IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                    c7639sQ2.r(false);
                    z6 = true;
                } else {
                    c7639sQ2 = c7639sQ;
                    c3532d43 = c3532d42;
                    c7639sQ2.b0(1831306172);
                    c7639sQ2.b0(1583095598);
                    if (z12) {
                        P32 p36 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                        if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        C2175Ux1 c2175Ux7 = AbstractC0186Bu.a;
                        IH.c(p36, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                    }
                    c7639sQ2.r(r12);
                    IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                    c7639sQ2.r(false);
                    z6 = true;
                }
                c7639sQ2.r(z6);
                c7639sQ2.r(z6);
            }
            AbstractC6494o8.n(i13, c7639sQ, i13, mp6);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_selfie_label, c7639sQ), null, AbstractC5386k03.f().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            DA2.b(PU1.d(c2527Yh2, 4, c7639sQ, R.string.toolsui_selfie_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65530);
            iOrdinal = ((C4335g42) AbstractC6494o8.i(c2527Yh2, 6, c7639sQ, interfaceC6123mk1B)).a.ordinal();
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    c7639sQ.b0(1659536563);
                    enumC2997b42 = ((C4335g42) interfaceC6123mk1B.getValue()).h;
                    if (enumC2997b42 == null) {
                        i10 = -1;
                    } else {
                        i10 = Q32.a[enumC2997b42.ordinal()];
                    }
                    if (i10 != -1) {
                        i11 = R.string.toolsui_selfie_timeout_no_face;
                    } else {
                        i11 = R.string.toolsui_selfie_timeout_no_face;
                    }
                    strC = AbstractC5952m63.i(i11, c7639sQ);
                    c7639sQ.r(false);
                } else if (iOrdinal != 5) {
                    i3 = 1659541878;
                    i4 = R.string.toolsui_selfie_intro;
                    z = false;
                } else {
                    c7639sQ.b0(1659538987);
                    String str9 = ((C4335g42) interfaceC6123mk1B.getValue()).i;
                    strC = AbstractC5952m63.j(R.string.toolsui_selfie_failed, new Object[]{str9 != null ? str9 : ""}, c7639sQ);
                    c7639sQ.r(false);
                }
                String str10 = strC;
                enumC6246nC1 = ((C4335g42) interfaceC6123mk1B.getValue()).a;
                enumC6246nC2 = EnumC6246nC1.S;
                enumC6246nC3 = EnumC6246nC1.R;
                long j9 = a;
                if (enumC6246nC1 != enumC6246nC2) {
                    j = AbstractC5386k03.f().o;
                    j2 = j;
                } else {
                    j = AbstractC5386k03.f().o;
                    j2 = j;
                }
                DA2.b(str10, null, j2, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28));
                long j10 = C8427vM.b;
                gd0 = AbstractC5416k63.a;
                InterfaceC3170bi1 interfaceC3170bi1B4 = androidx.compose.foundation.a.b(interfaceC3170bi1A4, j10, gd0);
                if (z11) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1E4 = androidx.compose.foundation.a.e(interfaceC3170bi1B4, z2, null, null, new P32(applicationContext, c3532d44, interfaceC2142Up1, 0), 6);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E4);
                enumC6246nC4 = enumC6246nC10;
                if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp5, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                } else {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    c7639sQ.b0(1582995955);
                    d(new C8518vh(bu0G, 27), c7639sQ, 0);
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk1B;
                    mp2 = mp6;
                    mp3 = mp4;
                    interfaceC2142Up0 = interfaceC2142Up1;
                    enumC6246nC4 = enumC6246nC4;
                    enumC6246nC5 = enumC6246nC9;
                    c3532d42 = c3532d44;
                    th = null;
                    c4643hD0 = c4643hD1;
                    c2527Yh1 = c2527Yh2;
                    interfaceC5041ii = interfaceC5041ii2;
                    i6 = 14;
                } else if (z8) {
                    c7639sQ.b0(1582999459);
                    InterfaceC5008ib0 interfaceC5008ib3 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                    DV0 dv3 = new DV0(applicationContext, 27);
                    c7639sQ.b0(1583001845);
                    if ((i2 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z3) {
                        objQ = new K4(16, kz0);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new K4(16, kz0);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    c(interfaceC5008ib3, dv3, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk1B;
                    mp2 = mp6;
                    mp3 = mp4;
                    enumC6246nC5 = enumC6246nC9;
                    c3532d42 = c3532d44;
                    th = null;
                    c4643hD0 = c4643hD1;
                    c2527Yh1 = c2527Yh2;
                    interfaceC5041ii = interfaceC5041ii2;
                    i6 = 14;
                    interfaceC2142Up0 = interfaceC2142Up1;
                } else {
                    enumC6246nC4 = enumC6246nC4;
                    if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                        c7639sQ.b0(1828532912);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                        c7639sQ.r(false);
                        interfaceC6123mk2 = interfaceC6123mk1B;
                        i6 = 14;
                        mp2 = mp6;
                        mp3 = mp4;
                        applicationContext = applicationContext;
                        enumC6246nC5 = enumC6246nC9;
                        c4643hD0 = c4643hD1;
                        c3532d42 = c3532d44;
                        th = null;
                        c2527Yh1 = c2527Yh2;
                        interfaceC2142Up0 = interfaceC2142Up1;
                        interfaceC5041ii = interfaceC5041ii2;
                    } else {
                        c4643hD0 = c4643hD1;
                        if (((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC3) {
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            i6 = 14;
                            mp2 = mp6;
                            mp3 = mp4;
                            applicationContext = applicationContext;
                            c3532d42 = c3532d44;
                            th = null;
                            c2527Yh1 = c2527Yh2;
                            interfaceC2142Up0 = interfaceC2142Up1;
                            interfaceC5041ii = interfaceC5041ii2;
                            c7639sQ.b0(1829083472);
                            a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                            c7639sQ.b0(1583035356);
                            if (z13) {
                                b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                            }
                            c7639sQ.r(false);
                            if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                enumC6246nC5 = enumC6246nC9;
                                if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                    applicationContext = applicationContext;
                                    i6 = 14;
                                    DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                }
                                c7639sQ.r(false);
                            } else {
                                enumC6246nC5 = enumC6246nC9;
                            }
                            c7639sQ.r(false);
                        } else {
                            interfaceC6123mk2 = interfaceC6123mk1B;
                            i6 = 14;
                            mp2 = mp6;
                            mp3 = mp4;
                            applicationContext = applicationContext;
                            c3532d42 = c3532d44;
                            th = null;
                            c2527Yh1 = c2527Yh2;
                            interfaceC2142Up0 = interfaceC2142Up1;
                            interfaceC5041ii = interfaceC5041ii2;
                            c7639sQ.b0(1829083472);
                            a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                            c7639sQ.b0(1583035356);
                            if (z13) {
                                b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                            }
                            c7639sQ.r(false);
                            if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                                enumC6246nC5 = enumC6246nC9;
                                if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                    applicationContext = applicationContext;
                                    i6 = 14;
                                    DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                                }
                                c7639sQ.r(false);
                            } else {
                                enumC6246nC5 = enumC6246nC9;
                            }
                            c7639sQ.r(false);
                        }
                    }
                }
                c7639sQ.b0(1583048427);
                if (((Number) c2505Yc.d()).floatValue() > 0.0f) {
                    z4 = false;
                    AbstractC1837Rr.a(androidx.compose.foundation.a.b(fillElement, C8427vM.b(((Number) c2505Yc.d()).floatValue(), C8427vM.d), gd0), c7639sQ, 0);
                } else {
                    z4 = false;
                }
                c7639sQ.r(z4);
                c7639sQ.r(true);
                float f4 = i6;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f4));
                c7639sQ.b0(1659629693);
                if (z12) {
                    enumC6246nC6 = enumC6246nC4;
                } else {
                    enumC6246nC6 = enumC6246nC4;
                }
                interfaceC6123mk3 = interfaceC6123mk2;
                if (((C4335g42) AbstractC6494o8.h(c7639sQ, false, 1659651717, interfaceC6123mk3)).a == enumC6246nC3) {
                    str2 = c3532d42.a;
                    if (!AbstractC8011tn2.o(str2)) {
                        DA2.b(AbstractC5952m63.j(R.string.toolsui_selfie_send_hint, new Object[]{str2}, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    }
                }
                c7639sQ.r(false);
                str = ((C4335g42) interfaceC6123mk3.getValue()).j;
                c7639sQ.b0(1659661389);
                if (str != null) {
                    DA2.b(str, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f4));
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                Ve3.g(c7639sQ, mp5, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                iOrdinal2 = ((C4335g42) interfaceC6123mk3.getValue()).a.ordinal();
                if (iOrdinal2 != 0) {
                    c7639sQ2 = c7639sQ;
                    c3532d43 = c3532d42;
                    c7639sQ2.b0(1831306172);
                    c7639sQ2.b0(1583095598);
                    if (z12) {
                        P32 p37 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                        if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        C2175Ux1 c2175Ux8 = AbstractC0186Bu.a;
                        IH.c(p37, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                    }
                    c7639sQ2.r(r12);
                    IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                    c7639sQ2.r(false);
                    z6 = true;
                } else {
                    c7639sQ2 = c7639sQ;
                    c3532d43 = c3532d42;
                    c7639sQ2.b0(1831306172);
                    c7639sQ2.b0(1583095598);
                    if (z12) {
                        P32 p38 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                        if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        C2175Ux1 c2175Ux9 = AbstractC0186Bu.a;
                        IH.c(p38, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                    }
                    c7639sQ2.r(r12);
                    IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                    c7639sQ2.r(false);
                    z6 = true;
                }
                c7639sQ2.r(z6);
                c7639sQ2.r(z6);
            } else {
                z = false;
                i3 = 1659534038;
                i4 = R.string.toolsui_selfie_saved;
            }
            strC = PU1.c(c7639sQ, i3, i4, c7639sQ, z);
            String str11 = strC;
            enumC6246nC1 = ((C4335g42) interfaceC6123mk1B.getValue()).a;
            enumC6246nC2 = EnumC6246nC1.S;
            enumC6246nC3 = EnumC6246nC1.R;
            long j11 = a;
            if (enumC6246nC1 != enumC6246nC2) {
                j = AbstractC5386k03.f().o;
                j2 = j;
            } else {
                j = AbstractC5386k03.f().o;
                j2 = j;
            }
            DA2.b(str11, null, j2, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
            InterfaceC3170bi1 interfaceC3170bi1A5 = AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, 12, c7639sQ, c2527Yh2, 1.0f), 0.75f), RW1.b(28));
            long j12 = C8427vM.b;
            gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B5 = androidx.compose.foundation.a.b(interfaceC3170bi1A5, j12, gd0);
            if (z11) {
                z2 = false;
            } else {
                z2 = false;
            }
            InterfaceC3170bi1 interfaceC3170bi1E5 = androidx.compose.foundation.a.e(interfaceC3170bi1B5, z2, null, null, new P32(applicationContext, c3532d44, interfaceC2142Up1, 0), 6);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i5 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E5);
            enumC6246nC4 = enumC6246nC10;
            if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp5, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                c7639sQ.b0(1582995955);
                d(new C8518vh(bu0G, 27), c7639sQ, 0);
                c7639sQ.r(false);
                interfaceC6123mk2 = interfaceC6123mk1B;
                mp2 = mp6;
                mp3 = mp4;
                interfaceC2142Up0 = interfaceC2142Up1;
                enumC6246nC4 = enumC6246nC4;
                enumC6246nC5 = enumC6246nC9;
                c3532d42 = c3532d44;
                th = null;
                c4643hD0 = c4643hD1;
                c2527Yh1 = c2527Yh2;
                interfaceC5041ii = interfaceC5041ii2;
                i6 = 14;
            } else if (z8) {
                c7639sQ.b0(1582999459);
                InterfaceC5008ib0 interfaceC5008ib4 = (InterfaceC5008ib0) interfaceC6123mk1F.getValue();
                DV0 dv4 = new DV0(applicationContext, 27);
                c7639sQ.b0(1583001845);
                if ((i2 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objQ = c7639sQ.Q();
                if (z3) {
                    objQ = new K4(16, kz0);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new K4(16, kz0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                c(interfaceC5008ib4, dv4, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
                c7639sQ.r(false);
                interfaceC6123mk2 = interfaceC6123mk1B;
                mp2 = mp6;
                mp3 = mp4;
                enumC6246nC5 = enumC6246nC9;
                c3532d42 = c3532d44;
                th = null;
                c4643hD0 = c4643hD1;
                c2527Yh1 = c2527Yh2;
                interfaceC5041ii = interfaceC5041ii2;
                i6 = 14;
                interfaceC2142Up0 = interfaceC2142Up1;
            } else {
                enumC6246nC4 = enumC6246nC4;
                if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                    c7639sQ.b0(1828532912);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_engine_failed, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk1B;
                    i6 = 14;
                    mp2 = mp6;
                    mp3 = mp4;
                    applicationContext = applicationContext;
                    enumC6246nC5 = enumC6246nC9;
                    c4643hD0 = c4643hD1;
                    c3532d42 = c3532d44;
                    th = null;
                    c2527Yh1 = c2527Yh2;
                    interfaceC2142Up0 = interfaceC2142Up1;
                    interfaceC5041ii = interfaceC5041ii2;
                } else {
                    c4643hD0 = c4643hD1;
                    if (((C4335g42) interfaceC6123mk1B.getValue()).a == enumC6246nC3) {
                        interfaceC6123mk2 = interfaceC6123mk1B;
                        i6 = 14;
                        mp2 = mp6;
                        mp3 = mp4;
                        applicationContext = applicationContext;
                        c3532d42 = c3532d44;
                        th = null;
                        c2527Yh1 = c2527Yh2;
                        interfaceC2142Up0 = interfaceC2142Up1;
                        interfaceC5041ii = interfaceC5041ii2;
                        c7639sQ.b0(1829083472);
                        a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                        c7639sQ.b0(1583035356);
                        if (z13) {
                            b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                        }
                        c7639sQ.r(false);
                        if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                            enumC6246nC5 = enumC6246nC9;
                            if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                applicationContext = applicationContext;
                                i6 = 14;
                                DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                            }
                            c7639sQ.r(false);
                        } else {
                            enumC6246nC5 = enumC6246nC9;
                        }
                        c7639sQ.r(false);
                    } else {
                        interfaceC6123mk2 = interfaceC6123mk1B;
                        i6 = 14;
                        mp2 = mp6;
                        mp3 = mp4;
                        applicationContext = applicationContext;
                        c3532d42 = c3532d44;
                        th = null;
                        c2527Yh1 = c2527Yh2;
                        interfaceC2142Up0 = interfaceC2142Up1;
                        interfaceC5041ii = interfaceC5041ii2;
                        c7639sQ.b0(1829083472);
                        a(z11, interfaceC6289nN0, new K32(c3532d42, 1), new C5891lt1(17, applicationContext, c3532d42), new K32(c3532d42, 2), c7639sQ, 64);
                        c7639sQ.b0(1583035356);
                        if (z13) {
                            b((C4335g42) interfaceC6123mk2.getValue(), ((Number) c2505Yc.d()).floatValue(), c7639sQ, 8);
                        }
                        c7639sQ.r(false);
                        if (((C4335g42) interfaceC6123mk2.getValue()).e > 0) {
                            enumC6246nC5 = enumC6246nC9;
                            if (((C4335g42) interfaceC6123mk2.getValue()).a == enumC6246nC5) {
                                applicationContext = applicationContext;
                                i6 = 14;
                                DA2.b(String.valueOf(((C4335g42) interfaceC6123mk2.getValue()).e), null, C8427vM.d, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 196992, 0, 65498);
                            }
                            c7639sQ.r(false);
                        } else {
                            enumC6246nC5 = enumC6246nC9;
                        }
                        c7639sQ.r(false);
                    }
                }
            }
            c7639sQ.b0(1583048427);
            if (((Number) c2505Yc.d()).floatValue() > 0.0f) {
                z4 = false;
                AbstractC1837Rr.a(androidx.compose.foundation.a.b(fillElement, C8427vM.b(((Number) c2505Yc.d()).floatValue(), C8427vM.d), gd0), c7639sQ, 0);
            } else {
                z4 = false;
            }
            c7639sQ.r(z4);
            c7639sQ.r(true);
            float f5 = i6;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f5));
            c7639sQ.b0(1659629693);
            if (z12) {
                enumC6246nC6 = enumC6246nC4;
            } else {
                enumC6246nC6 = enumC6246nC4;
            }
            interfaceC6123mk3 = interfaceC6123mk2;
            if (((C4335g42) AbstractC6494o8.h(c7639sQ, false, 1659651717, interfaceC6123mk3)).a == enumC6246nC3) {
                str2 = c3532d42.a;
                if (!AbstractC8011tn2.o(str2)) {
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_selfie_send_hint, new Object[]{str2}, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                }
            }
            c7639sQ.r(false);
            str = ((C4335g42) interfaceC6123mk3.getValue()).j;
            c7639sQ.b0(1659661389);
            if (str != null) {
                DA2.b(str, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            }
            c7639sQ.r(false);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f5));
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
            i7 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, c3118bX1B);
            Ve3.g(c7639sQ, mp5, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            iOrdinal2 = ((C4335g42) interfaceC6123mk3.getValue()).a.ordinal();
            if (iOrdinal2 != 0) {
                c7639sQ2 = c7639sQ;
                c3532d43 = c3532d42;
                c7639sQ2.b0(1831306172);
                c7639sQ2.b0(1583095598);
                if (z12) {
                    P32 p39 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                    if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    C2175Ux1 c2175Ux10 = AbstractC0186Bu.a;
                    IH.c(p39, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                }
                c7639sQ2.r(r12);
                IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                c7639sQ2.r(false);
                z6 = true;
            } else {
                c7639sQ2 = c7639sQ;
                c3532d43 = c3532d42;
                c7639sQ2.b0(1831306172);
                c7639sQ2.b0(1583095598);
                if (z12) {
                    P32 p310 = new P32(applicationContext, c3532d43, interfaceC2142Up0, 1);
                    if (((C4335g42) interfaceC6123mk3.getValue()).a != enumC6246nC6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    C2175Ux1 c2175Ux11 = AbstractC0186Bu.a;
                    IH.c(p310, null, z5, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC6832pP.a, c7639sQ, 805306368, 490);
                }
                c7639sQ2.r(r12);
                IH.g(kz0, null, false, null, null, null, null, null, null, AbstractC6832pP.b, c7639sQ, (i2 & 14) | 805306368, 510);
                c7639sQ2.r(false);
                z6 = true;
            }
            c7639sQ2.r(z6);
            c7639sQ2.r(z6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 16, kz0);
        }
    }

    public static final void f(C3532d42 c3532d42, String str, long j) {
        Object value;
        c3532d42.g = true;
        C2544Yl2 c2544Yl2 = c3532d42.h;
        do {
            value = c2544Yl2.getValue();
        } while (!c2544Yl2.h(value, C4335g42.a((C4335g42) value, EnumC6246nC1.T, null, null, 0.0f, 0, null, null, null, str, null, 750)));
        C2544Yl2 c2544Yl3 = E32.e;
        A32 a32 = new A32(3, j, "", str);
        c2544Yl3.getClass();
        c2544Yl3.j(null, a32);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0128  */
    public static final C5911ly1 g(Context context, InterfaceC1446Nx0 interfaceC1446Nx0) throws Exception {
        Object nu1;
        Bitmap bitmapCreateScaledBitmap;
        String str;
        String string;
        try {
            ByteBuffer byteBufferA = interfaceC1446Nx0.k()[0].A();
            int iRemaining = byteBufferA.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBufferA.get(bArr);
            int iB = interfaceC1446Nx0.p().b();
            interfaceC1446Nx0.close();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
            int i = 1;
            while (true) {
                int i2 = i * 2;
                if (Math.max(options.outWidth, options.outHeight) / i2 < 1600) {
                    break;
                }
                i = i2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options2);
            if (bitmapDecodeByteArray == null) {
                throw new IllegalStateException("decode");
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iB);
            matrix.postScale(-1.0f, 1.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
            if (bitmapCreateBitmap != bitmapDecodeByteArray) {
                bitmapDecodeByteArray.recycle();
            }
            String strE = AbstractC6079mb1.e("Maya_selfie_", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()), ".jpg");
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", strE);
            contentValues.put("mime_type", "image/jpeg");
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                contentValues.put("relative_path", "Pictures/Maya");
                contentValues.put("is_pending", (Integer) 1);
            } else {
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Maya");
                file.mkdirs();
                contentValues.put("_data", new File(file, strE).getAbsolutePath());
            }
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                throw new IllegalStateException("MediaStore refused the file");
            }
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream == null) {
                    throw new IllegalStateException("could not open the file");
                }
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 92, outputStreamOpenOutputStream);
                    AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                    if (i3 >= 29) {
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues2, null, null);
                    }
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(uriInsert, new String[]{"_data"}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (!cursorQuery.moveToFirst() || (string = cursorQuery.getString(0)) == null) {
                                    str = null;
                                } else {
                                    boolean z = !AbstractC8011tn2.o(string);
                                    str = string;
                                    if (!z) {
                                        str = null;
                                    }
                                }
                                AbstractC8254uh3.a(cursorQuery, null);
                                nu1 = str;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(cursorQuery, th);
                                    throw th2;
                                }
                            }
                        } else {
                            nu1 = null;
                        }
                    } catch (Throwable th3) {
                        nu1 = new NU1(th3);
                    }
                    String strH = (String) (nu1 instanceof NU1 ? null : nu1);
                    if (strH == null) {
                        strH = AbstractC1329Mu.h("/storage/emulated/0/Pictures/Maya/", strE);
                    }
                    float fMin = Math.min(1.0f, 720.0f / Math.max(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()));
                    if (fMin < 1.0f) {
                        int width = (int) (bitmapCreateBitmap.getWidth() * fMin);
                        if (width < 1) {
                            width = 1;
                        }
                        int height = (int) (bitmapCreateBitmap.getHeight() * fMin);
                        if (height < 1) {
                            height = 1;
                        }
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, width, height, true);
                    } else {
                        bitmapCreateScaledBitmap = bitmapCreateBitmap;
                    }
                    if (bitmapCreateScaledBitmap != bitmapCreateBitmap) {
                        bitmapCreateBitmap.recycle();
                    }
                    return new C5911ly1(bitmapCreateScaledBitmap, strH);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        AbstractC8254uh3.a(outputStreamOpenOutputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    contentResolver.delete(uriInsert, null, null);
                } catch (Throwable unused) {
                }
                bitmapCreateBitmap.recycle();
                throw th6;
            }
        } catch (Throwable th7) {
            interfaceC1446Nx0.close();
            throw th7;
        }
    }

    public static final void h(Context context, C3532d42 c3532d42, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object value;
        Object value2;
        EnumC6246nC1 enumC6246nC1 = ((C4335g42) c3532d42.h.getValue()).a;
        if (enumC6246nC1 == EnumC6246nC1.O || enumC6246nC1 == EnumC6246nC1.P) {
            C9653zw0 c9653zw0 = c3532d42.f;
            if (c9653zw0 == null) {
                C2544Yl2 c2544Yl2 = c3532d42.h;
                do {
                    value2 = c2544Yl2.getValue();
                } while (!c2544Yl2.h(value2, C4335g42.a((C4335g42) value2, null, null, null, 0.0f, 0, null, null, null, null, AbstractC8765wc3.h(context, R.string.settings_safety_capture_camera_busy, new Object[0]), 511)));
            } else {
                C2544Yl2 c2544Yl3 = c3532d42.h;
                do {
                    value = c2544Yl3.getValue();
                } while (!c2544Yl3.h(value, C4335g42.a((C4335g42) value, EnumC6246nC1.Q, null, null, 0.0f, 0, null, null, null, null, null, 1006)));
                interfaceC0139Bi0.k(new C2246Vp0());
                c9653zw0.I(b, new R32(context, c3532d42));
            }
        }
    }

    public static final float i(Bitmap bitmap, int i, int i2, int i3, int i4) {
        int i5 = AbstractC9316yf3.i(i, 0, bitmap.getWidth() - 1);
        int i6 = AbstractC9316yf3.i(i2, 0, bitmap.getHeight() - 1);
        int i7 = AbstractC9316yf3.i(i3, i5 + 1, bitmap.getWidth());
        int i8 = AbstractC9316yf3.i(i4, i6 + 1, bitmap.getHeight());
        int i9 = 0;
        float f = 0.0f;
        for (int i10 = 0; i10 < 12; i10++) {
            for (int i11 = 0; i11 < 12; i11++) {
                float f2 = 12;
                int pixel = bitmap.getPixel(((int) (((i11 + 0.5f) * ((i7 - i5) - 1)) / f2)) + i5, ((int) (((i10 + 0.5f) * ((i8 - i6) - 1)) / f2)) + i6);
                f += ((pixel & 255) * 0.114f) + (((pixel >> 8) & 255) * 0.587f) + (((pixel >> 16) & 255) * 0.299f);
                i9++;
            }
        }
        if (i9 == 0) {
            return 0.0f;
        }
        return f / i9;
    }
}
