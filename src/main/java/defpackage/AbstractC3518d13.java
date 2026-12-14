package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: d13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3518d13 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;
    public static Boolean e;

    public static final void a(int i, C7639sQ c7639sQ) {
        String strJ;
        long j;
        c7639sQ.d0(-214784509);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(1773887503);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(1773889284, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.valueOf(C1887Sd1.o.i.get()), h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1773891668, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1773893519, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1773895247, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(1773896907, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C1471Od1(null, interfaceC6123mk1, context), Integer.valueOf(((Number) interfaceC6123mk6.getValue()).intValue()));
            Boolean bool = (Boolean) interfaceC6123mk2.getValue();
            bool.getClass();
            A03.e(c7639sQ, new C1679Qd1(null, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk5, interfaceC6123mk4, interfaceC6123mk6, context), bool);
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue() && !((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C6233n91(i, 1);
                    return;
                }
                return;
            }
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                c7639sQ.b0(-842683931);
                Integer num = (Integer) interfaceC6123mk3.getValue();
                c7639sQ.b0(1773932164);
                strJ = num == null ? null : AbstractC5952m63.j(R.string.settings_voice_guardian_downloading_pct, new Object[]{String.valueOf(num.intValue())}, c7639sQ);
                c7639sQ.r(false);
                if (strJ == null) {
                    strJ = AbstractC5952m63.i(R.string.settings_voice_guardian_downloading, c7639sQ);
                }
                c7639sQ.r(false);
            } else if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                strJ = PU1.c(c7639sQ, 1773938214, R.string.shell_avatar_download_failed_net, c7639sQ, false);
            } else {
                c7639sQ.b0(1773940769);
                strJ = AbstractC5952m63.j(R.string.settings_core_adv_wp_not_downloaded_size, new Object[]{"Smart Memory Search", "183"}, c7639sQ);
                c7639sQ.r(false);
            }
            String str = strJ;
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                C4506gi.a.a();
                j = C4506gi.c().k;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().q;
            }
            DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                c7639sQ.b0(-1440168850);
                String strI = AbstractC5952m63.i(R.string.settings_voice_common_cancel, c7639sQ);
                c7639sQ.b0(-323546698);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new O91(interfaceC6123mk5, 1);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                IH.a(strI, (InterfaceC0035Ai0) objQ3, null, false, null, false, false, c7639sQ, 3120, 116);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1439827292);
                IH.a(AbstractC5952m63.i(((Boolean) interfaceC6123mk4.getValue()).booleanValue() ? R.string.settings_voice_common_retry : R.string.settings_voice_guardian_download, c7639sQ), new C6727p1((C3639dU) wu, interfaceC6123mk4, interfaceC6123mk3, context, interfaceC6123mk2, interfaceC6123mk6), null, true, AbstractC6726p03.C(), false, false, c7639sQ, 3072, 100);
                c7639sQ.r(false);
            }
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 8));
            c7639sQ.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C6233n91(i, 2);
        }
    }

    public static boolean b(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        List<String> list = C3973ei2.k;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str2 : list) {
            if (AbstractC8011tn2.n(string, str2) || (string.length() > str2.length() && string.regionMatches(true, 0, str2, 0, str2.length()) && !Character.isLetterOrDigit(string.charAt(str2.length())))) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (b == null) {
            b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        b.booleanValue();
        if (c == null) {
            c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return c.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    public static C3973ei2 d(EnumC2778aF1 enumC2778aF1, int i) {
        if (i == 3) {
            C8977xP1 c8977xP1 = C8977xP1.h;
            return Zf3.e(enumC2778aF1).a;
        }
        for (C3973ei2 c3973ei2 : C3973ei2.j) {
            if (c3973ei2.a == enumC2778aF1 && c3973ei2.b == i) {
                return c3973ei2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
