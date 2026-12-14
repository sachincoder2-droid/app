package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaNotificationListener;
import java.util.List;

/* JADX INFO: renamed from: ic3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5016ic3 {
    public static final void a(int i, C7639sQ c7639sQ) {
        boolean z;
        boolean z2;
        Object objValueOf;
        C7606sH2 c7606sH2;
        C3816e8 c3816e8;
        C2527Yh1 c2527Yh1;
        Object nu1;
        c7639sQ.d0(-188483465);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-507318860);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C2017Tk.b.o(context);
                c7639sQ.l0(objQ);
            }
            C2017Tk c2017Tk = (C2017Tk) objQ;
            Object objI = AbstractC9355yo2.i(-507317028, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI == c6536oI) {
                objI = T03.h(Boolean.valueOf(c2017Tk.f()), h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-507314877, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.valueOf(c2017Tk.a.getBoolean("only_asleep", true)), h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-507312645, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(c2017Tk.p(), h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-507310463, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(c2017Tk.h(), h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-507308351, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(c2017Tk.g(), h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(-507306191, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(AbstractC6552oM.Q(C2017Tk.d(c2017Tk.a.getString("allow", null)), ", ", null, null, null, 62), h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(-507303535, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = T03.h(AbstractC6552oM.Q(c2017Tk.a(), ", ", null, null, null, 62), h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI7;
            Object objI8 = AbstractC9355yo2.i(-507300968, c7639sQ, false);
            if (objI8 == c6536oI) {
                objI8 = T03.h(c2017Tk.i(), h53);
                c7639sQ.l0(objI8);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI8;
            Object objI9 = AbstractC9355yo2.i(-507293858, c7639sQ, false);
            if (objI9 == c6536oI) {
                c2017Tk.m();
                objI9 = T03.h(Integer.valueOf(c2017Tk.a.getInt("total_today", 0)), h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI9;
            Object objI10 = AbstractC9355yo2.i(-507289483, c7639sQ, false);
            if (objI10 == c6536oI) {
                C5321jl c5321jl = C5321jl.a;
                C7833t8 c7833t8 = C7833t8.a;
                C7833t8.i(context);
                try {
                    nu1 = C0675Gm0.u(6, context, false);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                C4610h6 c4610h6 = nu1 instanceof C4610h6 ? (C4610h6) nu1 : null;
                objI10 = c4610h6 != null ? new C2641Zk(EnumC2433Xk.AGENTIC, c4610h6.a.a.c) : new C2641Zk(EnumC2433Xk.HELPER, "");
                c7639sQ.l0(objI10);
            }
            C2641Zk c2641Zk = (C2641Zk) objI10;
            c7639sQ.r(false);
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            boolean z3 = C7324rE0.z(context);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C7833t8.c, c7639sQ);
            AH2 ah2 = (AH2) interfaceC6123mk1B.getValue();
            c7639sQ.b0(-507272792);
            boolean zG = c7639sQ.g(ah2);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == c6536oI) {
                AH2 ah3 = (AH2) interfaceC6123mk1B.getValue();
                C9214yH2 c9214yH2 = ah3 instanceof C9214yH2 ? (C9214yH2) ah3 : null;
                if (c9214yH2 == null || (c7606sH2 = c9214yH2.a) == null || (c3816e8 = c7606sH2.a) == null) {
                    z = false;
                    z2 = c2017Tk.a.getBoolean("support_granted", false);
                } else {
                    z2 = c3816e8.e;
                    z = false;
                }
                objValueOf = Boolean.valueOf(z2);
                c7639sQ.l0(objValueOf);
            } else {
                objValueOf = objQ2;
                z = false;
            }
            boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
            c7639sQ.r(z);
            A03.e(c7639sQ, new C1082Kk(context, null), UG2.a);
            AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_autoreply_disclosure, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            float f = AbstractC7156qc1.d;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
            c7639sQ.b0(-507261474);
            if (!z3) {
                AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_autoreply_notif_off, c7639sQ), null, EnumC4567gx.Q, c7639sQ, 384, 2);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
            }
            c7639sQ.r(false);
            AbstractC2904ai3.j(AbstractC6726p03.m(), AbstractC5952m63.i(R.string.settings_safety_autoreply_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_autoreply_subtitle, c7639sQ), 0L, null, false, "messages.autoreply", ZF2.m(-1917536010, c7639sQ, new C8880x3(interfaceC6123mk1, c2017Tk, interfaceC6123mk2, interfaceC6123mk3, 4)), c7639sQ, 113246208, 116);
            c7639sQ.b0(-507172860);
            if (zBooleanValue) {
                c2527Yh1 = c2527Yh2;
                c(c2017Tk, c2641Zk, (AH2) AbstractC6494o8.i(c2527Yh1, 20, c7639sQ, interfaceC6123mk1B), c7639sQ, 56);
            } else {
                c2527Yh1 = c2527Yh2;
            }
            c7639sQ.r(false);
            float f2 = 20;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            C2527Yh1 c2527Yh3 = c2527Yh1;
            AbstractC2904ai3.j(P53.a(), AbstractC5952m63.i(R.string.settings_safety_autoreply_how_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_autoreply_how_subtitle, c7639sQ), 0L, null, false, "autoreply.how", ZF2.m(622192557, c7639sQ, new C8880x3(c2641Zk, interfaceC6123mk4, c2017Tk, interfaceC6123mk5, 5)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f2));
            AbstractC2904ai3.j(AbstractC6726p03.L(), AbstractC5952m63.i(R.string.settings_safety_autoreply_chats_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_autoreply_chats_subtitle, c7639sQ), 0L, null, false, "autoreply.chats", ZF2.m(236825774, c7639sQ, new C1289Mk(interfaceC6123mk6, c2017Tk, interfaceC6123mk7, 0)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f2));
            AbstractC2904ai3.j(AbstractC6726p03.M(), AbstractC5952m63.i(R.string.settings_safety_autoreply_log_title, c7639sQ), null, AbstractC5952m63.j(R.string.settings_safety_autoreply_log_subtitle, new Object[]{String.valueOf(((Number) interfaceC6123mk9.getValue()).intValue()), String.valueOf(((EnumC1809Rk) interfaceC6123mk3.getValue()).P), String.valueOf(((EnumC1809Rk) interfaceC6123mk3.getValue()).Q)}, c7639sQ), 0L, null, false, "autoreply.log", ZF2.m(-148541009, c7639sQ, new C1289Mk(interfaceC6123mk8, c2017Tk, interfaceC6123mk9, 1)), c7639sQ, 113246208, 116);
            AbstractC2904ai3.a(PU1.d(c2527Yh3, f2, c7639sQ, R.string.settings_safety_autoreply_built_in_note, c7639sQ), null, null, c7639sQ, 0, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166  */
    /* JADX WARN: Code duplicated, block: B:101:0x016f  */
    /* JADX WARN: Code duplicated, block: B:104:0x017b  */
    /* JADX WARN: Code duplicated, block: B:105:0x017d  */
    /* JADX WARN: Code duplicated, block: B:108:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x019c  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x020c  */
    /* JADX WARN: Code duplicated, block: B:128:0x020e  */
    /* JADX WARN: Code duplicated, block: B:131:0x021f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:186:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:192:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:198:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:200:0x0301  */
    /* JADX WARN: Code duplicated, block: B:203:0x0306 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x030c  */
    /* JADX WARN: Code duplicated, block: B:209:0x0329 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x032b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x032d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0330  */
    /* JADX WARN: Code duplicated, block: B:214:0x0339  */
    /* JADX WARN: Code duplicated, block: B:218:0x0344  */
    /* JADX WARN: Code duplicated, block: B:222:0x0356 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x038f  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:238:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:248:0x03fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:251:0x040a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x040c  */
    /* JADX WARN: Code duplicated, block: B:253:0x040e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0440  */
    /* JADX WARN: Code duplicated, block: B:259:0x0442  */
    /* JADX WARN: Code duplicated, block: B:262:0x044a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x0450  */
    /* JADX WARN: Code duplicated, block: B:268:0x0471  */
    /* JADX WARN: Code duplicated, block: B:270:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:272:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:274:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:276:0x0508  */
    /* JADX WARN: Code duplicated, block: B:277:0x050a  */
    /* JADX WARN: Code duplicated, block: B:280:0x0516 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x051c  */
    /* JADX WARN: Code duplicated, block: B:286:0x052c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0535  */
    /* JADX WARN: Code duplicated, block: B:290:0x0539  */
    /* JADX WARN: Code duplicated, block: B:291:0x0541  */
    /* JADX WARN: Code duplicated, block: B:294:0x0549  */
    /* JADX WARN: Code duplicated, block: B:300:0x0580  */
    /* JADX WARN: Code duplicated, block: B:308:0x059c  */
    /* JADX WARN: Code duplicated, block: B:310:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:312:0x05af  */
    /* JADX WARN: Code duplicated, block: B:315:0x05d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:316:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:319:0x061b  */
    /* JADX WARN: Code duplicated, block: B:321:0x0637  */
    /* JADX WARN: Code duplicated, block: B:323:0x0655  */
    /* JADX WARN: Code duplicated, block: B:324:0x065c  */
    /* JADX WARN: Code duplicated, block: B:328:0x0691  */
    /* JADX WARN: Code duplicated, block: B:333:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x011f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:85:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x012a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140  */
    /* JADX WARN: Code duplicated, block: B:90:0x0142  */
    /* JADX WARN: Code duplicated, block: B:93:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x015c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163  */
    public static final void b(String str, UU1 uu1, ZA2 za2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, boolean z3, C7639sQ c7639sQ, int i, int i2) {
        boolean z4;
        int i3;
        boolean z5;
        int i4;
        int i5;
        boolean z6;
        int i6;
        C2527Yh1 c2527Yh1;
        boolean z7;
        boolean z8;
        Context context;
        GY gy;
        Object objQ;
        Object obj;
        boolean z9;
        int i7;
        boolean z10;
        Object objQ2;
        List list;
        boolean z11;
        Object objQ3;
        String str2;
        boolean z12;
        TU1 tu1;
        Object objValueOf;
        boolean z13;
        boolean zG;
        int i8;
        int[] iArr;
        int size;
        float fB;
        float[] fArr;
        int i9;
        float f;
        boolean z14;
        int i10;
        String str3;
        float f2;
        int i11;
        float f3;
        int i12;
        String str4;
        int length;
        int i13;
        int i14;
        String strV0;
        Character chValueOf;
        float f4;
        Object obj2;
        int[] iArr2;
        TU1 tu2;
        Integer numValueOf;
        int iIntValue;
        boolean z15;
        boolean zG2;
        Object objQ4;
        long jUptimeMillis;
        long jC;
        C8590vy1 c8590vy1;
        boolean z16;
        float fC;
        int i15;
        boolean z17;
        boolean z18;
        boolean zD;
        Object objQ5;
        ZA2 za3;
        boolean z19;
        QV2 qv2;
        C7192qj2 c7192qj2;
        float fL0;
        boolean zD2;
        Object objQ6;
        float fA;
        int i16;
        C2353Wq[] c2353WqArr;
        int i17;
        C2353Wq c2353Wq;
        C2353Wq[] c2353WqArr2;
        String str5;
        boolean z20;
        boolean z21;
        Object objQ7;
        boolean z22;
        InterfaceC3170bi1 interfaceC3170bi1A;
        boolean z23;
        boolean z24;
        float fB0;
        C7184qi c7184qiG;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean zG3;
        Object objQ8;
        C0742Hd c0742Hd;
        int i18;
        Integer numValueOf2;
        int i19;
        boolean z29;
        String str6;
        int iF;
        int iIntValue2;
        int i20;
        boolean zG4;
        Object objQ9;
        BO1 bo1V;
        boolean z30;
        boolean z31;
        BO1 bo1V2;
        BO1 bo1V3;
        c7639sQ.d0(-1185082855);
        int i21 = (i & 14) == 0 ? (c7639sQ.g(str) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i21 |= c7639sQ.g(uu1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i21 |= c7639sQ.g(za2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i22 = i21 | 3072;
        int i23 = i2 & 16;
        if (i23 == 0) {
            if ((i & 57344) == 0) {
                z4 = z;
                i22 |= c7639sQ.h(z4) ? 16384 : 8192;
            }
            i3 = i2 & 32;
            if (i3 != 0) {
                i22 |= 196608;
                z5 = z2;
            } else {
                z5 = z2;
                if ((i & 458752) == 0) {
                    if (c7639sQ.h(z5)) {
                        i4 = 131072;
                    } else {
                        i4 = 65536;
                    }
                    i22 |= i4;
                }
            }
            i5 = i2 & 64;
            if (i5 != 0) {
                i22 |= 1572864;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 3670016) == 0) {
                    if (c7639sQ.h(z6)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i22 |= i6;
                }
            }
            if ((i22 & 2995931) == 599186 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i23 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i3 != 0) {
                    z5 = true;
                }
                if (i5 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                gy = (GY) c7639sQ.l(CQ.f);
                c7639sQ.b0(-1078207747);
                objQ = c7639sQ.Q();
                obj = C6300nQ.a;
                if (objQ == obj) {
                    try {
                        if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    } catch (Exception unused) {
                    }
                    objQ = Boolean.valueOf(z9);
                    c7639sQ.l0(objQ);
                }
                boolean zBooleanValue = ((Boolean) objQ).booleanValue();
                c7639sQ.r(false);
                c7639sQ.b0(-1078205765);
                i7 = i22 & 14;
                if (i7 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objQ2 = c7639sQ.Q();
                if (z10 || objQ2 == obj) {
                    objQ2 = AbstractC5550kc3.e(str);
                    c7639sQ.l0(objQ2);
                }
                list = (List) objQ2;
                c7639sQ.r(false);
                c7639sQ.b0(-1078203845);
                if (i7 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objQ3 = c7639sQ.Q();
                if (z11 || objQ3 == obj) {
                    objQ3 = AbstractC5550kc3.f(str);
                    c7639sQ.l0(objQ3);
                }
                str2 = (String) objQ3;
                c7639sQ.r(false);
                z12 = uu1 instanceof TU1;
                if (z12) {
                    tu1 = (TU1) uu1;
                } else {
                    tu1 = null;
                }
                if (tu1 != null) {
                    objValueOf = Integer.valueOf(tu1.b);
                } else {
                    objValueOf = null;
                }
                c7639sQ.b0(-1078200556);
                if (i7 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zG = z13 | c7639sQ.g(objValueOf);
                Object objQ10 = c7639sQ.Q();
                if (!zG || objQ10 == obj) {
                    if (tu1 != null) {
                        i8 = tu1.b;
                    } else {
                        i8 = 0;
                    }
                    iArr = new int[list.size()];
                    size = list.size();
                    if (size == 0) {
                        z14 = z7;
                        i10 = i22;
                        str3 = str2;
                    } else {
                        fB = AbstractC9316yf3.b((i8 * 0.86f) - 520, 0.0f);
                        fArr = new float[size];
                        i9 = 0;
                        f = 0.0f;
                        while (i9 < size) {
                            String str7 = str2;
                            str4 = ((C3469cq0) list.get(i9)).a;
                            boolean z32 = z7;
                            length = str4.length();
                            int i24 = i22;
                            i14 = 0;
                            for (i13 = 0; i13 < length; i13++) {
                                if (Character.isLetterOrDigit(str4.charAt(i13))) {
                                    i14++;
                                }
                            }
                            float fMax = Math.max(3.0f, i14);
                            strV0 = AbstractC5868ln2.v0(str4, '\'', '\"', ')', 8217, 8221);
                            if (strV0.length() == 0) {
                                chValueOf = null;
                            } else {
                                chValueOf = Character.valueOf(strV0.charAt(strV0.length() - 1));
                            }
                            if ((chValueOf != null || chValueOf.charValue() != ',') && ((chValueOf == null || chValueOf.charValue() != ';') && ((chValueOf == null || chValueOf.charValue() != ':') && (chValueOf == null || chValueOf.charValue() != 1548)))) {
                                f4 = ((chValueOf != null && chValueOf.charValue() == '.') || (chValueOf != null && chValueOf.charValue() == '!') || ((chValueOf != null && chValueOf.charValue() == '?') || ((chValueOf != null && chValueOf.charValue() == 2404) || ((chValueOf != null && chValueOf.charValue() == 1748) || (chValueOf != null && chValueOf.charValue() == 8230))))) ? 7.0f : 0.0f;
                            }
                            float f5 = fMax + f4;
                            fArr[i9] = f5;
                            f += f5;
                            i9++;
                            i22 = i24;
                            str2 = str7;
                            z7 = z32;
                        }
                        z14 = z7;
                        i10 = i22;
                        str3 = str2;
                        f2 = f - fArr[size - 1];
                        f3 = 0.0f;
                        for (i11 = 0; i11 < size; i11++) {
                            if (f2 <= 0.0f) {
                                i12 = 0;
                            } else {
                                i12 = (int) ((fB * f3) / f2);
                            }
                            iArr[i11] = i12;
                            f3 += fArr[i11];
                        }
                    }
                    c7639sQ.l0(iArr);
                    obj2 = iArr;
                } else {
                    z14 = z7;
                    z5 = z5;
                    i10 = i22;
                    str3 = str2;
                    obj2 = objQ10;
                }
                iArr2 = (int[]) obj2;
                c7639sQ.r(false);
                int size2 = list.size();
                c7639sQ.b0(-1206803359);
                if (z12) {
                    tu2 = (TU1) uu1;
                } else {
                    tu2 = null;
                }
                if (iArr2.length == 0) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(iArr2[iArr2.length - 1]);
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                int i25 = iIntValue + 520;
                if (tu2 != null || zBooleanValue || size2 <= 0) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                c7639sQ.b0(-1347328963);
                zG2 = c7639sQ.g(tu2) | c7639sQ.h(z15) | c7639sQ.e(i25);
                objQ4 = c7639sQ.Q();
                if (zG2 || objQ4 == obj) {
                    if (tu2 == null) {
                        jUptimeMillis = -1;
                    } else {
                        jUptimeMillis = SystemClock.uptimeMillis() - tu2.a;
                    }
                    if (z15 || jUptimeMillis >= i25) {
                        jC = -1;
                    } else {
                        jC = AbstractC9316yf3.c(jUptimeMillis, 0L);
                    }
                    objQ4 = S03.e(jC);
                    c7639sQ.l0(objQ4);
                }
                c8590vy1 = (C8590vy1) objQ4;
                c7639sQ.r(false);
                if (z15 || tu2 == null || c8590vy1.h() < 0) {
                    z16 = false;
                } else {
                    c7639sQ.b0(-1347319321);
                    boolean zG5 = c7639sQ.g(tu2) | c7639sQ.e(i25) | c7639sQ.g(c8590vy1);
                    Object objQ11 = c7639sQ.Q();
                    if (zG5 || objQ11 == obj) {
                        objQ11 = new C3202bq0(i25, c8590vy1, tu2, null);
                        c7639sQ.l0(objQ11);
                    }
                    z16 = false;
                    c7639sQ.r(false);
                    A03.e(c7639sQ, (InterfaceC0555Fi0) objQ11, c8590vy1);
                }
                c7639sQ.r(z16);
                fC = gy.C(AbstractC7231qt1.o);
                c7639sQ.b0(-1078192209);
                i15 = i10;
                if ((i15 & 896) == 256) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if ((57344 & i15) == 16384) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zD = z17 | z18 | c7639sQ.d(fC);
                objQ5 = c7639sQ.Q();
                if (!zD || objQ5 == obj) {
                    za3 = za2;
                    z19 = z14;
                    objQ5 = new QV2(za3, z19, fC);
                    c7639sQ.l0(objQ5);
                } else {
                    za3 = za2;
                    z19 = z14;
                }
                qv2 = (QV2) objQ5;
                c7639sQ.r(false);
                c7192qj2 = za3.a;
                fL0 = gy.l0(c7192qj2.b) * 0.25f;
                float fA2 = gy.a();
                c7639sQ.b0(-1078187512);
                zD2 = c7639sQ.d(fA2);
                objQ6 = c7639sQ.Q();
                if (zD2 || objQ6 == obj) {
                    fA = gy.a();
                    c2353WqArr = new C2353Wq[9];
                    i17 = 0;
                    for (i16 = 9; i17 < i16; i16 = 9) {
                        if (i17 == 0) {
                            c2353Wq = null;
                        } else {
                            float f6 = i17 * 0.5f * fA;
                            c2353Wq = new C2353Wq(f6, f6);
                        }
                        c2353WqArr[i17] = c2353Wq;
                        i17++;
                    }
                    c7639sQ.l0(c2353WqArr);
                    objQ6 = c2353WqArr;
                }
                c2353WqArr2 = (C2353Wq[]) objQ6;
                c7639sQ.r(false);
                c7639sQ.b0(-1078180090);
                str5 = str3;
                boolean zG6 = c7639sQ.g(str5);
                if ((i15 & 458752) == 131072) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = zG6 | z20;
                objQ7 = c7639sQ.Q();
                if (!z21 || objQ7 == obj) {
                    z22 = z5;
                    objQ7 = new F4(str5, 1, z22);
                    c7639sQ.l0(objQ7);
                } else {
                    z22 = z5;
                }
                c7639sQ.r(false);
                interfaceC3170bi1A = AbstractC5673l42.a(c2527Yh1, (InterfaceC0139Bi0) objQ7);
                c7639sQ.b0(-1078176014);
                if (uu1 instanceof RU1) {
                    z30 = z19;
                    z31 = z22;
                    DA2.b(str5, a.a(AbstractC5673l42.a(d.d(c2527Yh1, 1.0f), C3461co0.q0), C3461co0.r0), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, qv2.a, c7639sQ, 0, 0, 65532);
                    c7639sQ.r(false);
                    bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C2662Zp0(str, uu1, za2, c2527Yh1, z30, z31, z8, i, i2, 0);
                        return;
                    }
                    return;
                }
                z23 = z22;
                z24 = z19;
                c7639sQ.r(false);
                c7639sQ.b0(-1078167268);
                if (c7639sQ.l(CQ.l) == EnumC8144uI0.P) {
                    c7639sQ.b0(-1078165277);
                    if (i7 == 4) {
                        z28 = true;
                    } else {
                        z28 = false;
                    }
                    zG3 = c7639sQ.g(qv2) | z28;
                    objQ8 = c7639sQ.Q();
                    if (!zG3 || objQ8 == obj) {
                        c0742Hd = new C0742Hd();
                        i18 = 0;
                        for (Object obj3 : list) {
                            i19 = i18 + 1;
                            if (i18 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            C3469cq0 c3469cq0 = (C3469cq0) obj3;
                            if (i18 > 0) {
                                c0742Hd.O.append(' ');
                            }
                            z29 = c3469cq0.b;
                            str6 = c3469cq0.a;
                            if (z29) {
                                iF = c0742Hd.f(new C7192qj2(AbstractC7766st1.d, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                                try {
                                    c0742Hd.c(str6);
                                    c0742Hd.e(iF);
                                } catch (Throwable th) {
                                    c0742Hd.e(iF);
                                    throw th;
                                }
                            } else {
                                c0742Hd.c(str6);
                            }
                            i18 = i19;
                        }
                        numValueOf2 = null;
                        objQ8 = c0742Hd.g();
                        c7639sQ.l0(objQ8);
                    } else {
                        numValueOf2 = null;
                    }
                    C0950Jd c0950Jd = (C0950Jd) objQ8;
                    c7639sQ.r(false);
                    if (iArr2.length != 0) {
                        numValueOf2 = Integer.valueOf(iArr2[iArr2.length - 1]);
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    i20 = iIntValue2 + 520;
                    ZA2 za4 = qv2.a;
                    InterfaceC3170bi1 interfaceC3170bi1K = d.d(c2527Yh1, 1.0f).k(interfaceC3170bi1A);
                    c7639sQ.b0(-1078155086);
                    zG4 = c7639sQ.g(c8590vy1) | c7639sQ.e(i20);
                    objQ9 = c7639sQ.Q();
                    if (zG4 || objQ9 == obj) {
                        objQ9 = new C3811e7(c8590vy1, i20, 2);
                        c7639sQ.l0(objQ9);
                    }
                    c7639sQ.r(false);
                    DA2.c(c0950Jd, a.a(interfaceC3170bi1K, (InterfaceC0139Bi0) objQ9), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, za4, c7639sQ, 0, 0, 131068);
                    c7639sQ.r(false);
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C2662Zp0(str, uu1, za2, c2527Yh1, z24, z23, z8, i, i2, 1);
                        return;
                    }
                    return;
                }
                c7639sQ.r(false);
                fB0 = gy.B0(gy.l0(c7192qj2.b) * 0.24f);
                InterfaceC3170bi1 interfaceC3170bi1K2 = d.d(c2527Yh1, 1.0f).k(interfaceC3170bi1A);
                if (z8) {
                    Ki3 ki3 = AbstractC8255ui.a;
                    c7184qiG = AbstractC8255ui.h(fB0);
                } else {
                    c7184qiG = AbstractC8255ui.g(fB0);
                }
                AbstractC3956ef0.a(interfaceC3170bi1K2, c7184qiG, null, 0, 0, null, ZF2.m(-1030019650, c7639sQ, new C2934aq0(list, qv2, c8590vy1, iArr2, fL0, c2353WqArr2)), c7639sQ, 1572864, 60);
                interfaceC3170bi2 = c2527Yh1;
                z25 = z8;
                z26 = z23;
                z27 = z24;
            } else {
                c7639sQ.V();
                z26 = z5;
                interfaceC3170bi2 = interfaceC3170bi1;
                boolean z33 = z4;
                z25 = z6;
                z27 = z33;
            }
            bo1V3 = c7639sQ.v();
            if (bo1V3 != null) {
                bo1V3.d = new C2662Zp0(str, uu1, za2, interfaceC3170bi2, z27, z26, z25, i, i2, 2);
            }
        }
        i22 = i21 | 27648;
        z4 = z;
        i3 = i2 & 32;
        if (i3 != 0) {
            i22 |= 196608;
            z5 = z2;
        } else {
            z5 = z2;
            if ((i & 458752) == 0) {
                if (c7639sQ.h(z5)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i22 |= i4;
            }
        }
        i5 = i2 & 64;
        if (i5 != 0) {
            i22 |= 1572864;
            z6 = z3;
        } else {
            z6 = z3;
            if ((i & 3670016) == 0) {
                if (c7639sQ.h(z6)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i22 |= i6;
            }
        }
        if ((i22 & 2995931) == 599186) {
            c2527Yh1 = C2527Yh1.b;
            if (i23 != 0) {
                z7 = true;
            } else {
                z7 = z4;
            }
            if (i3 != 0) {
                z5 = true;
            }
            if (i5 != 0) {
                z8 = false;
            } else {
                z8 = z6;
            }
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            gy = (GY) c7639sQ.l(CQ.f);
            c7639sQ.b0(-1078207747);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (objQ == obj) {
                if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objQ = Boolean.valueOf(z9);
                c7639sQ.l0(objQ);
            }
            boolean zBooleanValue2 = ((Boolean) objQ).booleanValue();
            c7639sQ.r(false);
            c7639sQ.b0(-1078205765);
            i7 = i22 & 14;
            if (i7 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objQ2 = c7639sQ.Q();
            if (z10) {
                objQ2 = AbstractC5550kc3.e(str);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = AbstractC5550kc3.e(str);
                c7639sQ.l0(objQ2);
            }
            list = (List) objQ2;
            c7639sQ.r(false);
            c7639sQ.b0(-1078203845);
            if (i7 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objQ3 = c7639sQ.Q();
            if (z11) {
                objQ3 = AbstractC5550kc3.f(str);
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = AbstractC5550kc3.f(str);
                c7639sQ.l0(objQ3);
            }
            str2 = (String) objQ3;
            c7639sQ.r(false);
            z12 = uu1 instanceof TU1;
            if (z12) {
                tu1 = (TU1) uu1;
            } else {
                tu1 = null;
            }
            if (tu1 != null) {
                objValueOf = Integer.valueOf(tu1.b);
            } else {
                objValueOf = null;
            }
            c7639sQ.b0(-1078200556);
            if (i7 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zG = z13 | c7639sQ.g(objValueOf);
            Object objQ12 = c7639sQ.Q();
            if (zG) {
                if (tu1 != null) {
                    i8 = tu1.b;
                } else {
                    i8 = 0;
                }
                iArr = new int[list.size()];
                size = list.size();
                if (size == 0) {
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                } else {
                    fB = AbstractC9316yf3.b((i8 * 0.86f) - 520, 0.0f);
                    fArr = new float[size];
                    i9 = 0;
                    f = 0.0f;
                    while (i9 < size) {
                        String str8 = str2;
                        str4 = ((C3469cq0) list.get(i9)).a;
                        boolean z34 = z7;
                        length = str4.length();
                        int i26 = i22;
                        i14 = 0;
                        while (i13 < length) {
                            if (Character.isLetterOrDigit(str4.charAt(i13))) {
                                i14++;
                            }
                        }
                        float fMax2 = Math.max(3.0f, i14);
                        strV0 = AbstractC5868ln2.v0(str4, '\'', '\"', ')', 8217, 8221);
                        if (strV0.length() == 0) {
                            chValueOf = null;
                        } else {
                            chValueOf = Character.valueOf(strV0.charAt(strV0.length() - 1));
                        }
                        f4 = chValueOf != null ? 4.0f : 4.0f;
                        float f7 = fMax2 + f4;
                        fArr[i9] = f7;
                        f += f7;
                        i9++;
                        i22 = i26;
                        str2 = str8;
                        z7 = z34;
                    }
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                    f2 = f - fArr[size - 1];
                    f3 = 0.0f;
                    while (i11 < size) {
                        if (f2 <= 0.0f) {
                            i12 = 0;
                        } else {
                            i12 = (int) ((fB * f3) / f2);
                        }
                        iArr[i11] = i12;
                        f3 += fArr[i11];
                    }
                }
                c7639sQ.l0(iArr);
                obj2 = iArr;
            } else {
                if (tu1 != null) {
                    i8 = tu1.b;
                } else {
                    i8 = 0;
                }
                iArr = new int[list.size()];
                size = list.size();
                if (size == 0) {
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                } else {
                    fB = AbstractC9316yf3.b((i8 * 0.86f) - 520, 0.0f);
                    fArr = new float[size];
                    i9 = 0;
                    f = 0.0f;
                    while (i9 < size) {
                        String str9 = str2;
                        str4 = ((C3469cq0) list.get(i9)).a;
                        boolean z35 = z7;
                        length = str4.length();
                        int i27 = i22;
                        i14 = 0;
                        while (i13 < length) {
                            if (Character.isLetterOrDigit(str4.charAt(i13))) {
                                i14++;
                            }
                        }
                        float fMax3 = Math.max(3.0f, i14);
                        strV0 = AbstractC5868ln2.v0(str4, '\'', '\"', ')', 8217, 8221);
                        if (strV0.length() == 0) {
                            chValueOf = null;
                        } else {
                            chValueOf = Character.valueOf(strV0.charAt(strV0.length() - 1));
                        }
                        if (chValueOf != null) {
                        }
                        float f8 = fMax3 + f4;
                        fArr[i9] = f8;
                        f += f8;
                        i9++;
                        i22 = i27;
                        str2 = str9;
                        z7 = z35;
                    }
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                    f2 = f - fArr[size - 1];
                    f3 = 0.0f;
                    while (i11 < size) {
                        if (f2 <= 0.0f) {
                            i12 = 0;
                        } else {
                            i12 = (int) ((fB * f3) / f2);
                        }
                        iArr[i11] = i12;
                        f3 += fArr[i11];
                    }
                }
                c7639sQ.l0(iArr);
                obj2 = iArr;
            }
            iArr2 = (int[]) obj2;
            c7639sQ.r(false);
            int size3 = list.size();
            c7639sQ.b0(-1206803359);
            if (z12) {
                tu2 = (TU1) uu1;
            } else {
                tu2 = null;
            }
            if (iArr2.length == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(iArr2[iArr2.length - 1]);
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            int i28 = iIntValue + 520;
            if (tu2 != null) {
                z15 = false;
            } else {
                z15 = false;
            }
            c7639sQ.b0(-1347328963);
            zG2 = c7639sQ.g(tu2) | c7639sQ.h(z15) | c7639sQ.e(i28);
            objQ4 = c7639sQ.Q();
            if (zG2) {
                if (tu2 == null) {
                    jUptimeMillis = -1;
                } else {
                    jUptimeMillis = SystemClock.uptimeMillis() - tu2.a;
                }
                if (z15) {
                    jC = -1;
                } else {
                    jC = -1;
                }
                objQ4 = S03.e(jC);
                c7639sQ.l0(objQ4);
            } else {
                if (tu2 == null) {
                    jUptimeMillis = -1;
                } else {
                    jUptimeMillis = SystemClock.uptimeMillis() - tu2.a;
                }
                if (z15) {
                    jC = -1;
                } else {
                    jC = -1;
                }
                objQ4 = S03.e(jC);
                c7639sQ.l0(objQ4);
            }
            c8590vy1 = (C8590vy1) objQ4;
            c7639sQ.r(false);
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            c7639sQ.r(z16);
            fC = gy.C(AbstractC7231qt1.o);
            c7639sQ.b0(-1078192209);
            i15 = i10;
            if ((i15 & 896) == 256) {
                z17 = true;
            } else {
                z17 = false;
            }
            if ((57344 & i15) == 16384) {
                z18 = true;
            } else {
                z18 = false;
            }
            zD = z17 | z18 | c7639sQ.d(fC);
            objQ5 = c7639sQ.Q();
            if (zD) {
                za3 = za2;
                z19 = z14;
                objQ5 = new QV2(za3, z19, fC);
                c7639sQ.l0(objQ5);
            } else {
                za3 = za2;
                z19 = z14;
                objQ5 = new QV2(za3, z19, fC);
                c7639sQ.l0(objQ5);
            }
            qv2 = (QV2) objQ5;
            c7639sQ.r(false);
            c7192qj2 = za3.a;
            fL0 = gy.l0(c7192qj2.b) * 0.25f;
            float fA3 = gy.a();
            c7639sQ.b0(-1078187512);
            zD2 = c7639sQ.d(fA3);
            objQ6 = c7639sQ.Q();
            if (zD2) {
                fA = gy.a();
                c2353WqArr = new C2353Wq[9];
                i17 = 0;
                while (i17 < i16) {
                    if (i17 == 0) {
                        c2353Wq = null;
                    } else {
                        float f9 = i17 * 0.5f * fA;
                        c2353Wq = new C2353Wq(f9, f9);
                    }
                    c2353WqArr[i17] = c2353Wq;
                    i17++;
                }
                c7639sQ.l0(c2353WqArr);
                objQ6 = c2353WqArr;
            } else {
                fA = gy.a();
                c2353WqArr = new C2353Wq[9];
                i17 = 0;
                while (i17 < i16) {
                    if (i17 == 0) {
                        c2353Wq = null;
                    } else {
                        float f10 = i17 * 0.5f * fA;
                        c2353Wq = new C2353Wq(f10, f10);
                    }
                    c2353WqArr[i17] = c2353Wq;
                    i17++;
                }
                c7639sQ.l0(c2353WqArr);
                objQ6 = c2353WqArr;
            }
            c2353WqArr2 = (C2353Wq[]) objQ6;
            c7639sQ.r(false);
            c7639sQ.b0(-1078180090);
            str5 = str3;
            boolean zG7 = c7639sQ.g(str5);
            if ((i15 & 458752) == 131072) {
                z20 = true;
            } else {
                z20 = false;
            }
            z21 = zG7 | z20;
            objQ7 = c7639sQ.Q();
            if (z21) {
                z22 = z5;
                objQ7 = new F4(str5, 1, z22);
                c7639sQ.l0(objQ7);
            } else {
                z22 = z5;
                objQ7 = new F4(str5, 1, z22);
                c7639sQ.l0(objQ7);
            }
            c7639sQ.r(false);
            interfaceC3170bi1A = AbstractC5673l42.a(c2527Yh1, (InterfaceC0139Bi0) objQ7);
            c7639sQ.b0(-1078176014);
            if (uu1 instanceof RU1) {
                z30 = z19;
                z31 = z22;
                DA2.b(str5, a.a(AbstractC5673l42.a(d.d(c2527Yh1, 1.0f), C3461co0.q0), C3461co0.r0), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, qv2.a, c7639sQ, 0, 0, 65532);
                c7639sQ.r(false);
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C2662Zp0(str, uu1, za2, c2527Yh1, z30, z31, z8, i, i2, 0);
                    return;
                }
                return;
            }
            z23 = z22;
            z24 = z19;
            c7639sQ.r(false);
            c7639sQ.b0(-1078167268);
            if (c7639sQ.l(CQ.l) == EnumC8144uI0.P) {
                c7639sQ.b0(-1078165277);
                if (i7 == 4) {
                    z28 = true;
                } else {
                    z28 = false;
                }
                zG3 = c7639sQ.g(qv2) | z28;
                objQ8 = c7639sQ.Q();
                if (zG3) {
                    c0742Hd = new C0742Hd();
                    i18 = 0;
                    while (r7.hasNext()) {
                        i19 = i18 + 1;
                        if (i18 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C3469cq0 c3469cq1 = (C3469cq0) obj3;
                        if (i18 > 0) {
                            c0742Hd.O.append(' ');
                        }
                        z29 = c3469cq1.b;
                        str6 = c3469cq1.a;
                        if (z29) {
                            iF = c0742Hd.f(new C7192qj2(AbstractC7766st1.d, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                            c0742Hd.c(str6);
                            c0742Hd.e(iF);
                        } else {
                            c0742Hd.c(str6);
                        }
                        i18 = i19;
                    }
                    numValueOf2 = null;
                    objQ8 = c0742Hd.g();
                    c7639sQ.l0(objQ8);
                } else {
                    c0742Hd = new C0742Hd();
                    i18 = 0;
                    while (r7.hasNext()) {
                        i19 = i18 + 1;
                        if (i18 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C3469cq0 c3469cq2 = (C3469cq0) obj3;
                        if (i18 > 0) {
                            c0742Hd.O.append(' ');
                        }
                        z29 = c3469cq2.b;
                        str6 = c3469cq2.a;
                        if (z29) {
                            iF = c0742Hd.f(new C7192qj2(AbstractC7766st1.d, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                            c0742Hd.c(str6);
                            c0742Hd.e(iF);
                        } else {
                            c0742Hd.c(str6);
                        }
                        i18 = i19;
                    }
                    numValueOf2 = null;
                    objQ8 = c0742Hd.g();
                    c7639sQ.l0(objQ8);
                }
                C0950Jd c0950Jd2 = (C0950Jd) objQ8;
                c7639sQ.r(false);
                if (iArr2.length != 0) {
                    numValueOf2 = Integer.valueOf(iArr2[iArr2.length - 1]);
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                i20 = iIntValue2 + 520;
                ZA2 za5 = qv2.a;
                InterfaceC3170bi1 interfaceC3170bi1K3 = d.d(c2527Yh1, 1.0f).k(interfaceC3170bi1A);
                c7639sQ.b0(-1078155086);
                zG4 = c7639sQ.g(c8590vy1) | c7639sQ.e(i20);
                objQ9 = c7639sQ.Q();
                if (zG4) {
                    objQ9 = new C3811e7(c8590vy1, i20, 2);
                    c7639sQ.l0(objQ9);
                } else {
                    objQ9 = new C3811e7(c8590vy1, i20, 2);
                    c7639sQ.l0(objQ9);
                }
                c7639sQ.r(false);
                DA2.c(c0950Jd2, a.a(interfaceC3170bi1K3, (InterfaceC0139Bi0) objQ9), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, za5, c7639sQ, 0, 0, 131068);
                c7639sQ.r(false);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C2662Zp0(str, uu1, za2, c2527Yh1, z24, z23, z8, i, i2, 1);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            fB0 = gy.B0(gy.l0(c7192qj2.b) * 0.24f);
            InterfaceC3170bi1 interfaceC3170bi1K4 = d.d(c2527Yh1, 1.0f).k(interfaceC3170bi1A);
            if (z8) {
                Ki3 ki4 = AbstractC8255ui.a;
                c7184qiG = AbstractC8255ui.h(fB0);
            } else {
                c7184qiG = AbstractC8255ui.g(fB0);
            }
            AbstractC3956ef0.a(interfaceC3170bi1K4, c7184qiG, null, 0, 0, null, ZF2.m(-1030019650, c7639sQ, new C2934aq0(list, qv2, c8590vy1, iArr2, fL0, c2353WqArr2)), c7639sQ, 1572864, 60);
            interfaceC3170bi2 = c2527Yh1;
            z25 = z8;
            z26 = z23;
            z27 = z24;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i23 != 0) {
                z7 = true;
            } else {
                z7 = z4;
            }
            if (i3 != 0) {
                z5 = true;
            }
            if (i5 != 0) {
                z8 = false;
            } else {
                z8 = z6;
            }
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            gy = (GY) c7639sQ.l(CQ.f);
            c7639sQ.b0(-1078207747);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (objQ == obj) {
                if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objQ = Boolean.valueOf(z9);
                c7639sQ.l0(objQ);
            }
            boolean zBooleanValue3 = ((Boolean) objQ).booleanValue();
            c7639sQ.r(false);
            c7639sQ.b0(-1078205765);
            i7 = i22 & 14;
            if (i7 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objQ2 = c7639sQ.Q();
            if (z10) {
                objQ2 = AbstractC5550kc3.e(str);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = AbstractC5550kc3.e(str);
                c7639sQ.l0(objQ2);
            }
            list = (List) objQ2;
            c7639sQ.r(false);
            c7639sQ.b0(-1078203845);
            if (i7 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objQ3 = c7639sQ.Q();
            if (z11) {
                objQ3 = AbstractC5550kc3.f(str);
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = AbstractC5550kc3.f(str);
                c7639sQ.l0(objQ3);
            }
            str2 = (String) objQ3;
            c7639sQ.r(false);
            z12 = uu1 instanceof TU1;
            if (z12) {
                tu1 = (TU1) uu1;
            } else {
                tu1 = null;
            }
            if (tu1 != null) {
                objValueOf = Integer.valueOf(tu1.b);
            } else {
                objValueOf = null;
            }
            c7639sQ.b0(-1078200556);
            if (i7 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zG = z13 | c7639sQ.g(objValueOf);
            Object objQ13 = c7639sQ.Q();
            if (zG) {
                if (tu1 != null) {
                    i8 = tu1.b;
                } else {
                    i8 = 0;
                }
                iArr = new int[list.size()];
                size = list.size();
                if (size == 0) {
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                } else {
                    fB = AbstractC9316yf3.b((i8 * 0.86f) - 520, 0.0f);
                    fArr = new float[size];
                    i9 = 0;
                    f = 0.0f;
                    while (i9 < size) {
                        String str10 = str2;
                        str4 = ((C3469cq0) list.get(i9)).a;
                        boolean z36 = z7;
                        length = str4.length();
                        int i29 = i22;
                        i14 = 0;
                        while (i13 < length) {
                            if (Character.isLetterOrDigit(str4.charAt(i13))) {
                                i14++;
                            }
                        }
                        float fMax4 = Math.max(3.0f, i14);
                        strV0 = AbstractC5868ln2.v0(str4, '\'', '\"', ')', 8217, 8221);
                        if (strV0.length() == 0) {
                            chValueOf = null;
                        } else {
                            chValueOf = Character.valueOf(strV0.charAt(strV0.length() - 1));
                        }
                        if (chValueOf != null) {
                        }
                        float f11 = fMax4 + f4;
                        fArr[i9] = f11;
                        f += f11;
                        i9++;
                        i22 = i29;
                        str2 = str10;
                        z7 = z36;
                    }
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                    f2 = f - fArr[size - 1];
                    f3 = 0.0f;
                    while (i11 < size) {
                        if (f2 <= 0.0f) {
                            i12 = 0;
                        } else {
                            i12 = (int) ((fB * f3) / f2);
                        }
                        iArr[i11] = i12;
                        f3 += fArr[i11];
                    }
                }
                c7639sQ.l0(iArr);
                obj2 = iArr;
            } else {
                if (tu1 != null) {
                    i8 = tu1.b;
                } else {
                    i8 = 0;
                }
                iArr = new int[list.size()];
                size = list.size();
                if (size == 0) {
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                } else {
                    fB = AbstractC9316yf3.b((i8 * 0.86f) - 520, 0.0f);
                    fArr = new float[size];
                    i9 = 0;
                    f = 0.0f;
                    while (i9 < size) {
                        String str11 = str2;
                        str4 = ((C3469cq0) list.get(i9)).a;
                        boolean z37 = z7;
                        length = str4.length();
                        int i210 = i22;
                        i14 = 0;
                        while (i13 < length) {
                            if (Character.isLetterOrDigit(str4.charAt(i13))) {
                                i14++;
                            }
                        }
                        float fMax5 = Math.max(3.0f, i14);
                        strV0 = AbstractC5868ln2.v0(str4, '\'', '\"', ')', 8217, 8221);
                        if (strV0.length() == 0) {
                            chValueOf = null;
                        } else {
                            chValueOf = Character.valueOf(strV0.charAt(strV0.length() - 1));
                        }
                        if (chValueOf != null) {
                        }
                        float f12 = fMax5 + f4;
                        fArr[i9] = f12;
                        f += f12;
                        i9++;
                        i22 = i210;
                        str2 = str11;
                        z7 = z37;
                    }
                    z14 = z7;
                    i10 = i22;
                    str3 = str2;
                    f2 = f - fArr[size - 1];
                    f3 = 0.0f;
                    while (i11 < size) {
                        if (f2 <= 0.0f) {
                            i12 = 0;
                        } else {
                            i12 = (int) ((fB * f3) / f2);
                        }
                        iArr[i11] = i12;
                        f3 += fArr[i11];
                    }
                }
                c7639sQ.l0(iArr);
                obj2 = iArr;
            }
            iArr2 = (int[]) obj2;
            c7639sQ.r(false);
            int size4 = list.size();
            c7639sQ.b0(-1206803359);
            if (z12) {
                tu2 = (TU1) uu1;
            } else {
                tu2 = null;
            }
            if (iArr2.length == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(iArr2[iArr2.length - 1]);
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            int i211 = iIntValue + 520;
            if (tu2 != null) {
                z15 = false;
            } else {
                z15 = false;
            }
            c7639sQ.b0(-1347328963);
            zG2 = c7639sQ.g(tu2) | c7639sQ.h(z15) | c7639sQ.e(i211);
            objQ4 = c7639sQ.Q();
            if (zG2) {
                if (tu2 == null) {
                    jUptimeMillis = -1;
                } else {
                    jUptimeMillis = SystemClock.uptimeMillis() - tu2.a;
                }
                if (z15) {
                    jC = -1;
                } else {
                    jC = -1;
                }
                objQ4 = S03.e(jC);
                c7639sQ.l0(objQ4);
            } else {
                if (tu2 == null) {
                    jUptimeMillis = -1;
                } else {
                    jUptimeMillis = SystemClock.uptimeMillis() - tu2.a;
                }
                if (z15) {
                    jC = -1;
                } else {
                    jC = -1;
                }
                objQ4 = S03.e(jC);
                c7639sQ.l0(objQ4);
            }
            c8590vy1 = (C8590vy1) objQ4;
            c7639sQ.r(false);
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            c7639sQ.r(z16);
            fC = gy.C(AbstractC7231qt1.o);
            c7639sQ.b0(-1078192209);
            i15 = i10;
            if ((i15 & 896) == 256) {
                z17 = true;
            } else {
                z17 = false;
            }
            if ((57344 & i15) == 16384) {
                z18 = true;
            } else {
                z18 = false;
            }
            zD = z17 | z18 | c7639sQ.d(fC);
            objQ5 = c7639sQ.Q();
            if (zD) {
                za3 = za2;
                z19 = z14;
                objQ5 = new QV2(za3, z19, fC);
                c7639sQ.l0(objQ5);
            } else {
                za3 = za2;
                z19 = z14;
                objQ5 = new QV2(za3, z19, fC);
                c7639sQ.l0(objQ5);
            }
            qv2 = (QV2) objQ5;
            c7639sQ.r(false);
            c7192qj2 = za3.a;
            fL0 = gy.l0(c7192qj2.b) * 0.25f;
            float fA4 = gy.a();
            c7639sQ.b0(-1078187512);
            zD2 = c7639sQ.d(fA4);
            objQ6 = c7639sQ.Q();
            if (zD2) {
                fA = gy.a();
                c2353WqArr = new C2353Wq[9];
                i17 = 0;
                while (i17 < i16) {
                    if (i17 == 0) {
                        c2353Wq = null;
                    } else {
                        float f13 = i17 * 0.5f * fA;
                        c2353Wq = new C2353Wq(f13, f13);
                    }
                    c2353WqArr[i17] = c2353Wq;
                    i17++;
                }
                c7639sQ.l0(c2353WqArr);
                objQ6 = c2353WqArr;
            } else {
                fA = gy.a();
                c2353WqArr = new C2353Wq[9];
                i17 = 0;
                while (i17 < i16) {
                    if (i17 == 0) {
                        c2353Wq = null;
                    } else {
                        float f14 = i17 * 0.5f * fA;
                        c2353Wq = new C2353Wq(f14, f14);
                    }
                    c2353WqArr[i17] = c2353Wq;
                    i17++;
                }
                c7639sQ.l0(c2353WqArr);
                objQ6 = c2353WqArr;
            }
            c2353WqArr2 = (C2353Wq[]) objQ6;
            c7639sQ.r(false);
            c7639sQ.b0(-1078180090);
            str5 = str3;
            boolean zG8 = c7639sQ.g(str5);
            if ((i15 & 458752) == 131072) {
                z20 = true;
            } else {
                z20 = false;
            }
            z21 = zG8 | z20;
            objQ7 = c7639sQ.Q();
            if (z21) {
                z22 = z5;
                objQ7 = new F4(str5, 1, z22);
                c7639sQ.l0(objQ7);
            } else {
                z22 = z5;
                objQ7 = new F4(str5, 1, z22);
                c7639sQ.l0(objQ7);
            }
            c7639sQ.r(false);
            interfaceC3170bi1A = AbstractC5673l42.a(c2527Yh1, (InterfaceC0139Bi0) objQ7);
            c7639sQ.b0(-1078176014);
            if (uu1 instanceof RU1) {
                z30 = z19;
                z31 = z22;
                DA2.b(str5, a.a(AbstractC5673l42.a(d.d(c2527Yh1, 1.0f), C3461co0.q0), C3461co0.r0), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, qv2.a, c7639sQ, 0, 0, 65532);
                c7639sQ.r(false);
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C2662Zp0(str, uu1, za2, c2527Yh1, z30, z31, z8, i, i2, 0);
                    return;
                }
                return;
            }
            z23 = z22;
            z24 = z19;
            c7639sQ.r(false);
            c7639sQ.b0(-1078167268);
            if (c7639sQ.l(CQ.l) == EnumC8144uI0.P) {
                c7639sQ.b0(-1078165277);
                if (i7 == 4) {
                    z28 = true;
                } else {
                    z28 = false;
                }
                zG3 = c7639sQ.g(qv2) | z28;
                objQ8 = c7639sQ.Q();
                if (zG3) {
                    c0742Hd = new C0742Hd();
                    i18 = 0;
                    while (r7.hasNext()) {
                        i19 = i18 + 1;
                        if (i18 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C3469cq0 c3469cq3 = (C3469cq0) obj3;
                        if (i18 > 0) {
                            c0742Hd.O.append(' ');
                        }
                        z29 = c3469cq3.b;
                        str6 = c3469cq3.a;
                        if (z29) {
                            iF = c0742Hd.f(new C7192qj2(AbstractC7766st1.d, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                            c0742Hd.c(str6);
                            c0742Hd.e(iF);
                        } else {
                            c0742Hd.c(str6);
                        }
                        i18 = i19;
                    }
                    numValueOf2 = null;
                    objQ8 = c0742Hd.g();
                    c7639sQ.l0(objQ8);
                } else {
                    c0742Hd = new C0742Hd();
                    i18 = 0;
                    while (r7.hasNext()) {
                        i19 = i18 + 1;
                        if (i18 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C3469cq0 c3469cq4 = (C3469cq0) obj3;
                        if (i18 > 0) {
                            c0742Hd.O.append(' ');
                        }
                        z29 = c3469cq4.b;
                        str6 = c3469cq4.a;
                        if (z29) {
                            iF = c0742Hd.f(new C7192qj2(AbstractC7766st1.d, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                            c0742Hd.c(str6);
                            c0742Hd.e(iF);
                        } else {
                            c0742Hd.c(str6);
                        }
                        i18 = i19;
                    }
                    numValueOf2 = null;
                    objQ8 = c0742Hd.g();
                    c7639sQ.l0(objQ8);
                }
                C0950Jd c0950Jd3 = (C0950Jd) objQ8;
                c7639sQ.r(false);
                if (iArr2.length != 0) {
                    numValueOf2 = Integer.valueOf(iArr2[iArr2.length - 1]);
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                i20 = iIntValue2 + 520;
                ZA2 za6 = qv2.a;
                InterfaceC3170bi1 interfaceC3170bi1K5 = d.d(c2527Yh1, 1.0f).k(interfaceC3170bi1A);
                c7639sQ.b0(-1078155086);
                zG4 = c7639sQ.g(c8590vy1) | c7639sQ.e(i20);
                objQ9 = c7639sQ.Q();
                if (zG4) {
                    objQ9 = new C3811e7(c8590vy1, i20, 2);
                    c7639sQ.l0(objQ9);
                } else {
                    objQ9 = new C3811e7(c8590vy1, i20, 2);
                    c7639sQ.l0(objQ9);
                }
                c7639sQ.r(false);
                DA2.c(c0950Jd3, a.a(interfaceC3170bi1K5, (InterfaceC0139Bi0) objQ9), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, za6, c7639sQ, 0, 0, 131068);
                c7639sQ.r(false);
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C2662Zp0(str, uu1, za2, c2527Yh1, z24, z23, z8, i, i2, 1);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            fB0 = gy.B0(gy.l0(c7192qj2.b) * 0.24f);
            InterfaceC3170bi1 interfaceC3170bi1K6 = d.d(c2527Yh1, 1.0f).k(interfaceC3170bi1A);
            if (z8) {
                Ki3 ki5 = AbstractC8255ui.a;
                c7184qiG = AbstractC8255ui.h(fB0);
            } else {
                c7184qiG = AbstractC8255ui.g(fB0);
            }
            AbstractC3956ef0.a(interfaceC3170bi1K6, c7184qiG, null, 0, 0, null, ZF2.m(-1030019650, c7639sQ, new C2934aq0(list, qv2, c8590vy1, iArr2, fL0, c2353WqArr2)), c7639sQ, 1572864, 60);
            interfaceC3170bi2 = c2527Yh1;
            z25 = z8;
            z26 = z23;
            z27 = z24;
        }
        bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C2662Zp0(str, uu1, za2, interfaceC3170bi2, z27, z26, z25, i, i2, 2);
        }
    }

    public static final void c(C2017Tk c2017Tk, C2641Zk c2641Zk, AH2 ah2, C7639sQ c7639sQ, int i) {
        C7606sH2 c7606sH2;
        C3816e8 c3816e8;
        InterfaceC6123mk1 interfaceC6123mk1;
        c7639sQ.d0(127060740);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1474965377);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(Boolean.valueOf(c2017Tk.a.getBoolean("support_enabled", false)), h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(-1474962909, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.valueOf(c2017Tk.a.getBoolean("support_unsaved_only", true)), h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-1474960434, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-1474956726, c7639sQ, false);
        if (objI3 == c6536oI) {
            c2017Tk.m();
            objI3 = Integer.valueOf(c2017Tk.a.getInt("total_today", 0));
            c7639sQ.l0(objI3);
        }
        int iIntValue = ((Number) objI3).intValue();
        c7639sQ.r(false);
        c7639sQ.b0(-1474955235);
        boolean z = (((i & 896) ^ 384) > 256 && c7639sQ.g(ah2)) || (i & 384) == 256;
        Object objQ2 = c7639sQ.Q();
        if (z || objQ2 == c6536oI) {
            C5412k6 c5412k6C = AbstractC8646w93.c(context);
            C9214yH2 c9214yH2 = ah2 instanceof C9214yH2 ? (C9214yH2) ah2 : null;
            boolean z2 = (c9214yH2 == null || (c7606sH2 = c9214yH2.a) == null || (c3816e8 = c7606sH2.a) == null) ? true : c3816e8.d;
            if ((!AbstractC8011tn2.o("")) && z2) {
                objQ2 = "";
            } else {
                objQ2 = c5412k6C.f ? AbstractC8765wc3.h(context, R.string.settings_safety_autoreply_eyes_self, new Object[0]) : AbstractC8765wc3.h(context, R.string.settings_safety_autoreply_eyes_none, new Object[0]);
            }
            c7639sQ.l0(objQ2);
        }
        String str = (String) objQ2;
        Object objI4 = AbstractC9355yo2.i(-1474950202, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h(null, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(-1474947765, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(0L, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C1497Ok(null, interfaceC6123mk5, interfaceC6123mk6, context), UG2.a);
        AbstractC2904ai3.j(AbstractC6726p03.P(), AbstractC5952m63.i(R.string.settings_safety_autoreply_support_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_autoreply_support_subtitle, c7639sQ), 0L, null, false, "autoreply.support", ZF2.m(276413093, c7639sQ, new C1601Pk(c2641Zk, str, iIntValue, interfaceC6123mk2, c2017Tk, interfaceC6123mk4, context, interfaceC6123mk3, interfaceC6123mk5, interfaceC6123mk6)), c7639sQ, 113246208, 116);
        if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
            c7639sQ.b0(-1474708446);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                interfaceC6123mk1 = interfaceC6123mk4;
                objQ3 = new r(interfaceC6123mk1, 18);
                c7639sQ.l0(objQ3);
            } else {
                interfaceC6123mk1 = interfaceC6123mk4;
            }
            c7639sQ.r(false);
            Q93.a((InterfaceC0035Ai0) objQ3, ZF2.m(-1855528367, c7639sQ, new Z6(interfaceC6123mk1, c2017Tk, context, interfaceC6123mk2, 1)), null, ZF2.m(75597267, c7639sQ, new C7808t3(interfaceC6123mk1, 2)), null, VN.g, VN.h, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1(c2017Tk, c2641Zk, ah2, i, 7);
        }
    }

    public static final String d(String str, C7639sQ c7639sQ) {
        int i;
        int i2;
        c7639sQ.b0(-426808846);
        if (str.equals("offline")) {
            i = 2008059172;
            i2 = R.string.settings_safety_autoreply_hold_offline;
        } else if (str.equals("no_model")) {
            i = 2008062437;
            i2 = R.string.settings_safety_autoreply_hold_no_model;
        } else if (str.equals("timeout")) {
            i = 2008065700;
            i2 = R.string.settings_safety_autoreply_hold_timeout;
        } else if (str.equals("failed")) {
            i = 2008068899;
            i2 = R.string.settings_safety_autoreply_hold_failed;
        } else if (str.equals("empty")) {
            i = 2008072034;
            i2 = R.string.settings_safety_autoreply_hold_empty;
        } else if (str.equals("refused")) {
            i = 2008075204;
            i2 = R.string.settings_safety_autoreply_hold_refused;
        } else {
            if (!str.equals("unsafe")) {
                if (str.equals("unreadable")) {
                    i = 2008081703;
                    i2 = R.string.settings_safety_autoreply_hold_unreadable;
                } else {
                    c7639sQ.b0(2008084168);
                    c7639sQ.r(false);
                }
                c7639sQ.r(false);
                return str;
            }
            i = 2008078403;
            i2 = R.string.settings_safety_autoreply_hold_unsafe;
        }
        str = PU1.c(c7639sQ, i, i2, c7639sQ, false);
        c7639sQ.r(false);
        return str;
    }

    public static final C5911ly1 e(Object obj, Object obj2) {
        return new C5911ly1(obj, obj2);
    }
}
