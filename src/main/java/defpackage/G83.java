package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.scheduled.TaskWakeActivity;
import java.io.File;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class G83 {
    public static final void a(EnumC8344v3 enumC8344v3, EnumC8612w3 enumC8612w3, CC0 cc0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7003q22 c7003q22, C8878x22 c8878x22, C8653wB1 c8653wB1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-940685431);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC8344v3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC8612w3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(cc0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= c7639sQ.i(c7003q22) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i2 |= c7639sQ.i(c8878x22) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i2 |= c7639sQ.i(c8653wB1) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int iOrdinal = enumC8344v3.ordinal();
            C6536oI c6536oI = C6300nQ.a;
            if (iOrdinal == 0) {
                c7639sQ.b0(1687004651);
                c7639sQ.b0(1687011833);
                boolean z = ((458752 & i2) == 131072) | ((i2 & 112) == 32) | ((i2 & 7168) == 2048);
                Object objQ = c7639sQ.Q();
                if (z || objQ == c6536oI) {
                    objQ = new C4595h3(c7003q22, enumC8612w3, interfaceC0139Bi0, 0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                f(enumC8612w3, interfaceC0035Ai0, (InterfaceC0035Ai0) objQ, c7639sQ, ((i2 >> 9) & 112) | ((i2 >> 3) & 14));
                c7639sQ.r(false);
            } else if (iOrdinal == 1) {
                c7639sQ.b0(1687016857);
                b(interfaceC0035Ai0, c8878x22, c7639sQ, ((i2 >> 12) & 14) | ((i2 >> 15) & 112));
                c7639sQ.r(false);
            } else if (iOrdinal == 2) {
                c7639sQ.b0(1687020825);
                c7639sQ.b0(1687023202);
                boolean z2 = (i2 & 7168) == 2048;
                Object objQ2 = c7639sQ.Q();
                if (z2 || objQ2 == c6536oI) {
                    objQ2 = new C4863i3(0, interfaceC0139Bi0);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                e(interfaceC0035Ai0, (InterfaceC0035Ai0) objQ2, c7639sQ, (i2 >> 12) & 14);
                c7639sQ.r(false);
            } else if (iOrdinal == 3) {
                c7639sQ.b0(1687025861);
                d(interfaceC0035Ai0, c8653wB1, c7639sQ, ((i2 >> 12) & 14) | ((i2 >> 18) & 112));
                c7639sQ.r(false);
            } else if (iOrdinal != 4) {
                c7639sQ.b0(758421123);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1687030077);
                c(cc0, interfaceC0035Ai0, c7639sQ, ((i2 >> 6) & 14) | ((i2 >> 9) & 112));
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5129j3(enumC8344v3, enumC8612w3, cc0, interfaceC0139Bi0, interfaceC0035Ai0, c7003q22, c8878x22, c8653wB1, i);
        }
    }

    public static final void b(InterfaceC0035Ai0 interfaceC0035Ai0, C8878x22 c8878x22, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(299071696);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c8878x22) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1896798957);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h("", h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(1896800525, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h("", h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1896802148, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = Integer.valueOf(Calendar.getInstance().get(1));
                c7639sQ.l0(objI2);
            }
            int iIntValue = ((Number) objI2).intValue();
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(-189486824, c7639sQ, new C5665l3(iIntValue, interfaceC6123mk1, interfaceC6123mk2, c8878x22, AbstractC5952m63.i(R.string.settings_core_adult_err_no_year, c7639sQ), AbstractC5952m63.i(R.string.settings_core_adult_err_bad_year, c7639sQ), AbstractC5952m63.j(R.string.settings_core_adult_err_under_age, new Object[]{"18"}, c7639sQ))), null, ZF2.m(-1836849766, c7639sQ, new C5933m3(0, interfaceC0035Ai0)), null, MN.h, ZF2.m(-12926883, c7639sQ, new C6469o3(interfaceC6123mk1, interfaceC6123mk2, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6737p3(interfaceC0035Ai0, c8878x22, i, 0);
        }
    }

    public static final void c(CC0 cc0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-793544396);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(cc0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Q93.a(interfaceC0035Ai0, ZF2.m(1241010668, c7639sQ, new C5933m3(1, interfaceC0035Ai0)), null, null, null, MN.b, ZF2.m(-1875565753, c7639sQ, new K(cc0, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i3 >> 3) & 14) | 1769520, 0, 16284);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(cc0, interfaceC0035Ai0, i, 1);
        }
    }

    public static final void d(InterfaceC0035Ai0 interfaceC0035Ai0, C8653wB1 c8653wB1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(66484824);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c8653wB1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1109672703);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(1209211664, c7639sQ, new C7272r3(c8653wB1, interfaceC6123mk1, 0)), null, ZF2.m(116576462, c7639sQ, new C5933m3(2, interfaceC0035Ai0)), null, MN.q, ZF2.m(625107307, c7639sQ, new C7808t3(interfaceC6123mk1, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(interfaceC0035Ai0, c8653wB1, i, 0);
        }
    }

    public static final void e(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-945070210);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Q93.a(interfaceC0035Ai0, ZF2.m(1235827142, c7639sQ, new C5933m3(3, interfaceC0035Ai1)), null, ZF2.m(-486175544, c7639sQ, new C5933m3(4, interfaceC0035Ai0)), null, MN.m, MN.n, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(interfaceC0035Ai0, interfaceC0035Ai1, i, 1);
        }
    }

    public static final void f(EnumC8612w3 enumC8612w3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1406848022);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC8612w3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Q93.a(interfaceC0035Ai0, ZF2.m(-622311886, c7639sQ, new C5933m3(5, interfaceC0035Ai1)), null, ZF2.m(-1328908492, c7639sQ, new C5933m3(6, interfaceC0035Ai0)), null, MN.e, ZF2.m(-241319753, c7639sQ, new K(enumC8612w3, 2)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i3 >> 3) & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) enumC8612w3, interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0035Ai1, i, 1);
        }
    }

    public static final void g(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(1026734109);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i3 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b("•  ", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 6, 0, 65530);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, i2 & 14, 0, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 0);
        }
    }

    public static boolean h(Context context) {
        Object nu1;
        try {
            C1281Mi c1281Mi = C1281Mi.a;
            nu1 = Boolean.valueOf(C1281Mi.b(context));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static final InterfaceC6123mk1 i(C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i) {
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = T03.h(Boolean.FALSE, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        boolean z = (((i & 14) ^ 6) > 4 && c7639sQ.g(c1703Qj1)) || (i & 6) == 4;
        Object objQ2 = c7639sQ.Q();
        if (z || objQ2 == c6536oI) {
            objQ2 = new C7973tf0(c1703Qj1, interfaceC6123mk1, null);
            c7639sQ.l0(objQ2);
        }
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, c1703Qj1);
        return interfaceC6123mk1;
    }

    public static void j(Context context, C7409rZ1 c7409rZ1, String str) {
        C7945tZ1 c7945tZ1L = C7945tZ1.e.l(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = c7409rZ1.j;
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : c7409rZ1.d;
        C4127fI0 c4127fI0 = new C4127fI0(jCurrentTimeMillis, 2, str);
        long j2 = c7409rZ1.a;
        c7945tZ1L.h(j2, c4127fI0);
        File file = AbstractC3806e6.a;
        EnumC7142qZ1 enumC7142qZ1 = c7409rZ1.b;
        AbstractC0094Ax.z(AbstractC0094Ax.l("TASK deferred id=", j2, " kind=", enumC7142qZ1.O), " why=", str);
        if (enumC7142qZ1 != EnumC7142qZ1.WAKEUP) {
            L83.s(context, c7409rZ1, jLongValue);
            return;
        }
        GD0 gd0 = MayaForegroundService.T5;
        if (GD0.H(j2, context, "voice")) {
            return;
        }
        L83.u(context, c7409rZ1.a, AbstractC8765wc3.h(context, R.string.system_wakeup_title, new Object[0]), AbstractC8765wc3.h(context, R.string.system_wakeup_text, L83.r(jLongValue)), false);
    }

    public static void k(Context context, C7409rZ1 c7409rZ1) {
        Map map = AbstractC5534kZ1.a;
        int i = Build.VERSION.SDK_INT;
        int iH = AbstractC5534kZ1.h(i, c7409rZ1.b, false, false, false, h(context), l(context));
        File file = AbstractC3806e6.a;
        String str = c7409rZ1.b.O;
        String lowerCase = PU1.i(iH).toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder("TASK fired id=");
        long j = c7409rZ1.a;
        sb.append(j);
        sb.append(" kind=");
        sb.append(str);
        sb.append(" mode=cold path=");
        sb.append(lowerCase);
        sb.append(" sdk=");
        sb.append(i);
        AbstractC3806e6.c(sb.toString());
        int iC = AbstractC0094Ax.C(iH);
        if (iC == 0 || iC == 1) {
            GD0 gd0 = MayaForegroundService.T5;
            if (GD0.H(j, context, "alarm")) {
                return;
            }
            j(context, c7409rZ1, "start refused");
            return;
        }
        if (iC != 2) {
            if (iC != 3) {
                return;
            }
            j(context, c7409rZ1, "mic not allowed from background");
        } else {
            if (n(j, context)) {
                return;
            }
            j(context, c7409rZ1, "front refused");
        }
    }

    public static boolean l(Context context) {
        Object nu1;
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        if (MayaAccessibilityService.V == null) {
            try {
                nu1 = Boolean.valueOf(Settings.canDrawOverlays(context));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (!((Boolean) nu1).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final void m(C2878ad2 c2878ad2, InterfaceC5041ii interfaceC5041ii, int i) {
        while (true) {
            int i2 = c2878ad2.v;
            if (i > i2 && i < c2878ad2.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            c2878ad2.G();
            int i3 = c2878ad2.v;
            if (AbstractC9264yU0.v(c2878ad2.p(i3), c2878ad2.b)) {
                interfaceC5041ii.h();
            }
            c2878ad2.i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[LOOP:0: B:18:0x0054->B:23:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[SYNTHETIC] */
    public static boolean n(long j, Context context) throws InterruptedException {
        Object nu1;
        long jElapsedRealtime;
        int i = TaskWakeActivity.P;
        Intent intentAddFlags = new Intent(context, (Class<?>) TaskWakeActivity.class).putExtra("task_id", j).putExtra("task_tap", false).addFlags(276889600);
        TaskWakeActivity.O = 0L;
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        Object nu2 = UG2.a;
        if (mayaAccessibilityService2 != null) {
            try {
                mayaAccessibilityService2.startActivity(intentAddFlags);
                nu1 = nu2;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                jElapsedRealtime = SystemClock.elapsedRealtime() + 6000;
                while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                    int i2 = TaskWakeActivity.P;
                    if (TaskWakeActivity.O == j) {
                        return true;
                    }
                    Thread.sleep(200L);
                }
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.t(j, "TASK front id=", " not shown in 6s: the start was dropped");
            } else {
                try {
                    context.startActivity(intentAddFlags);
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (!(nu2 instanceof NU1)) {
                    jElapsedRealtime = SystemClock.elapsedRealtime() + 6000;
                    while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                        int i3 = TaskWakeActivity.P;
                        if (TaskWakeActivity.O == j) {
                            return true;
                        }
                        Thread.sleep(200L);
                    }
                    File file2 = AbstractC3806e6.a;
                    AbstractC0094Ax.t(j, "TASK front id=", " not shown in 6s: the start was dropped");
                }
            }
        } else {
            context.startActivity(intentAddFlags);
            if (!(nu2 instanceof NU1)) {
                jElapsedRealtime = SystemClock.elapsedRealtime() + 6000;
                while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                    int i4 = TaskWakeActivity.P;
                    if (TaskWakeActivity.O == j) {
                        return true;
                    }
                    Thread.sleep(200L);
                }
                File file3 = AbstractC3806e6.a;
                AbstractC0094Ax.t(j, "TASK front id=", " not shown in 6s: the start was dropped");
            }
        }
        return false;
    }
}
