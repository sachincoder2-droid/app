package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Re3 {
    public static volatile boolean a;
    public static volatile BroadcastReceiver b;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(183058837);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1775142789);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(Ke3.b(context), H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(AbstractC9058xh3.d(Dg3.h(androidx.compose.foundation.a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6)), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 18, 16);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC2904ai3.j(AbstractC6726p03.g0(), AbstractC5952m63.i(R.string.settings_core_hub_battery_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_hub_battery_sub, c7639sQ), 0L, null, false, "battery.saver", ZF2.m(12287242, c7639sQ, new M4(1, interfaceC6123mk1, context)), c7639sQ, 113246208, 116);
            float f = 12;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            AbstractC2904ai3.j(Ze3.b(), AbstractC5952m63.i(R.string.settings_core_battery_keep_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_battery_keep_sub, c7639sQ), 0L, null, false, "battery.keep", ZF2.m(2005736129, c7639sQ, new M4(2, interfaceC6123mk1, context)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            AbstractC2904ai3.j(AbstractC9058xh3.a(), AbstractC5952m63.i(R.string.settings_core_battery_changes_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_battery_changes_sub, c7639sQ), 0L, null, false, "battery.changes", YN.a, c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 24));
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 12);
        }
    }

    public static void b(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void c(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void d(int i, int i2, int i3, String str) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void f(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static C3752du0 g(String str, String str2, Integer num, Boolean bool) {
        EnumC3218bu0 enumC3218bu0;
        EnumC3218bu0 enumC3218bu1;
        EnumC3218bu0 enumC3218bu2 = EnumC3218bu0.RED;
        EnumC3218bu0[] enumC3218bu0ArrValues = EnumC3218bu0.values();
        int length = enumC3218bu0ArrValues.length;
        int i = 0;
        while (true) {
            enumC3218bu0 = null;
            if (i >= length) {
                enumC3218bu1 = null;
                break;
            }
            enumC3218bu1 = enumC3218bu0ArrValues[i];
            if (AbstractC2894ag3.b(enumC3218bu1.O, str)) {
                break;
            }
            i++;
        }
        if (enumC3218bu1 != null) {
            enumC3218bu2 = enumC3218bu1;
        }
        EnumC3218bu0 enumC3218bu3 = EnumC3218bu0.ORANGE;
        for (EnumC3218bu0 enumC3218bu4 : EnumC3218bu0.values()) {
            if (AbstractC2894ag3.b(enumC3218bu4.O, str2)) {
                enumC3218bu0 = enumC3218bu4;
                break;
            }
        }
        if (enumC3218bu0 != null) {
            enumC3218bu3 = enumC3218bu0;
        }
        return new C3752du0(enumC3218bu2, enumC3218bu3, AbstractC9316yf3.i(num.intValue(), 50, 150), bool.booleanValue());
    }
}
