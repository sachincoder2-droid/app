package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: d73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3548d73 {
    public static final GD0 a = new GD0(13);
    public static C6986pz0 b;

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        c7639sQ.d0(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (i4 != 0) {
                interfaceC3170bi1 = C2527Yh1.b;
            }
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = new C4534go2(C0675Gm0.Z);
                c7639sQ.l0(objQ);
            }
            b((C4534go2) objQ, interfaceC3170bi1, interfaceC0555Fi0, c7639sQ, (i3 << 3) & 1008);
        }
        InterfaceC3170bi1 interfaceC3170bi2 = interfaceC3170bi1;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(interfaceC3170bi2, interfaceC0555Fi0, i, i2, 7);
        }
    }

    public static final void b(C4534go2 c4534go2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-511989831);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(c4534go2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = c7639sQ.P;
            C7104qQ c7104qQQ = AbstractC2904ai3.q(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
            AB1 ab1N = c7639sQ.n();
            C4643hD0 c4643hD0 = C4643hD0.d0;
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
            Ve3.g(c7639sQ, c4534go2.c, c4534go2);
            Ve3.g(c7639sQ, c4534go2.d, c7104qQQ);
            Ve3.g(c7639sQ, c4534go2.e, interfaceC0555Fi0);
            InterfaceC5228jQ.g.getClass();
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            c7639sQ.r(true);
            if (c7639sQ.F()) {
                c7639sQ.b0(-26502501);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-26580342);
                boolean zI = c7639sQ.i(c4534go2);
                Object objQ = c7639sQ.Q();
                if (zI || objQ == C6300nQ.a) {
                    objQ = new C4956iO1(c4534go2, 21);
                    c7639sQ.l0(objQ);
                }
                A03.j((InterfaceC0035Ai0) objQ, c7639sQ);
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(c4534go2, interfaceC3170bi1, interfaceC0555Fi0, i, 21);
        }
    }

    public static Intent c(Context context, ComponentName componentName) {
        String strD = d(context, componentName);
        if (strD == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strD);
        return d(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String d(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }
}
