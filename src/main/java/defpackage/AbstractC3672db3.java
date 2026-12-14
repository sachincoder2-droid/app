package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* JADX INFO: renamed from: db3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3672db3 {
    public static C6986pz0 a;

    public static final void a(EnumC4104fC1 enumC4104fC1, EnumC5004ia1 enumC5004ia1, EnumC6382ni1 enumC6382ni1, float f, InterfaceC3170bi1 interfaceC3170bi1, boolean z, String str, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-635829202);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC4104fC1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(enumC5004ia1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(enumC6382ni1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.d(f) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.h(z) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= c7639sQ.g(str) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i2 |= c7639sQ.i(jn) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if ((i3 & 191739611) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(new C0470En(f, enumC6382ni1, enumC5004ia1), c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(WM0.w.v(context).p, c7639sQ);
            Set set = CC2.a;
            boolean z2 = !CC2.a((GB2) interfaceC6123mk1F.getValue(), EnumC3872eL1.Q);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(C1590Ph0.g, c7639sQ);
            A03.f(Boolean.valueOf(z2), enumC4104fC1, new WB1(z2, context, enumC4104fC1, null), c7639sQ);
            c7639sQ.b0(-335440126);
            if (z) {
                C2544Yl2 c2544Yl2 = AbstractC7472rn.a;
                Boolean bool = Boolean.TRUE;
                C2544Yl2 c2544Yl3 = AbstractC7472rn.a;
                c2544Yl3.getClass();
                c2544Yl3.j(null, bool);
                jn.j(c7639sQ, Integer.valueOf((i3 >> 24) & 14));
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new XB1(enumC4104fC1, enumC5004ia1, enumC6382ni1, f, interfaceC3170bi1, z, str, interfaceC0035Ai0, jn, i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            c7639sQ.b0(-335436889);
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1N = T03.n(null, new Object[]{context, str, enumC4104fC1, Boolean.valueOf(z2), Integer.valueOf(((Number) interfaceC6123mk1F2.getValue()).intValue())}, new C3034bC1(context, str, enumC4104fC1, z2, interfaceC6123mk1F, null), c7639sQ);
            c7639sQ.b0(-335274364);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1N.getValue();
            if (c5911ly1 == null) {
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new XB1(enumC4104fC1, enumC5004ia1, enumC6382ni1, f, interfaceC3170bi1, z, str, interfaceC0035Ai0, jn, i, 1);
                    return;
                }
                return;
            }
            C3724dn c3724dn = (C3724dn) c5911ly1.O;
            Set set2 = (Set) c5911ly1.P;
            Boolean bool2 = (Boolean) interfaceC6123mk1.getValue();
            bool2.getClass();
            A03.f(bool2, c3724dn.a, new ZB1(c3724dn, null, interfaceC6123mk1, context), c7639sQ);
            c7639sQ.b0(-335212972);
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue() && !AbstractC0366Dn.b.contains(c3724dn.a) && AbstractC7740sn.e(set2)) {
                b(c3724dn, set2, interfaceC6123mk1O, interfaceC3170bi1, interfaceC0035Ai0, new TW0(c3724dn, set2, interfaceC6123mk1, 16), c7639sQ, ((i3 >> 3) & 7168) | 72 | ((i3 >> 9) & 57344));
                c7639sQ.r(false);
                BO1 bo1V3 = c7639sQ.v();
                if (bo1V3 != null) {
                    bo1V3.d = new XB1(enumC4104fC1, enumC5004ia1, enumC6382ni1, f, interfaceC3170bi1, z, str, interfaceC0035Ai0, jn, i, 2);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            C2544Yl2 c2544Yl4 = AbstractC7472rn.a;
            Boolean bool3 = Boolean.TRUE;
            C2544Yl2 c2544Yl5 = AbstractC7472rn.a;
            c2544Yl5.getClass();
            c2544Yl5.j(null, bool3);
            jn.j(c7639sQ, Integer.valueOf((i3 >> 24) & 14));
        }
        BO1 bo1V4 = c7639sQ.v();
        if (bo1V4 != null) {
            bo1V4.d = new XB1(enumC4104fC1, enumC5004ia1, enumC6382ni1, f, interfaceC3170bi1, z, str, interfaceC0035Ai0, jn, i, 3);
        }
    }

    public static final void b(C3724dn c3724dn, Set set, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, TW0 tw0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1105030066);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1240817922);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (objQ == obj) {
            objQ = new UK2(context);
            c7639sQ.l0(objQ);
        }
        UK2 uk2 = (UK2) objQ;
        c7639sQ.r(false);
        Object obj2 = c3724dn.a;
        c7639sQ.b0(-1240815993);
        boolean zG = c7639sQ.g(obj2) | c7639sQ.g(set);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == obj) {
            objQ2 = new C5732lI(set, 0L, 0L, C3836eC1.Q, "home", 30);
            c7639sQ.l0(objQ2);
        }
        C5732lI c5732lI = (C5732lI) objQ2;
        Object objI = AbstractC9355yo2.i(-1240804797, c7639sQ, false);
        if (objI == obj) {
            C4527gn c4527gn = (C4527gn) MayaForegroundService.P6.O.getValue();
            long[] jArr = {c4527gn != null ? c4527gn.a : 0L};
            c7639sQ.l0(jArr);
            objI = jArr;
        }
        long[] jArr2 = (long[]) objI;
        Object objI2 = AbstractC9355yo2.i(-1240801865, c7639sQ, false);
        if (objI2 == obj) {
            objI2 = new C0088Av1();
            c7639sQ.l0(objI2);
        }
        C0088Av1 c0088Av1 = (C0088Av1) objI2;
        c7639sQ.r(false);
        A03.a(uk2, new C7081qK0(uk2, tw0, c5732lI, 22), c7639sQ);
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
        c7639sQ.b0(-1240751798);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == obj) {
            objQ3 = T03.h(Boolean.valueOf(interfaceC6289nN0.f().d.a(EnumC3344cN0.R)), H53.Y);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ3;
        c7639sQ.r(false);
        A03.a(interfaceC6289nN0, new C7081qK0(interfaceC6289nN0, uk2, interfaceC6123mk2, 23), c7639sQ);
        c7639sQ.b0(-1240731626);
        Object objQ4 = c7639sQ.Q();
        if (objQ4 == obj) {
            objQ4 = new C9636zs();
            c7639sQ.l0(objQ4);
        }
        c7639sQ.r(false);
        A03.f(uk2, c5732lI, new C3569dC1(interfaceC6123mk1, (C9636zs) objQ4, uk2, c0088Av1, c5732lI, tw0, context, c3724dn, interfaceC6123mk2, jArr2, null), c7639sQ);
        C8006tm1 c8006tm1 = new C8006tm1(uk2, 7);
        c7639sQ.b0(-1240663840);
        Object objQ5 = c7639sQ.Q();
        if (objQ5 == obj) {
            objQ5 = AbstractC1329Mu.a(c7639sQ);
        }
        c7639sQ.r(false);
        a.a(c8006tm1, androidx.compose.foundation.a.d(interfaceC3170bi1, (C1703Qj1) objQ5, null, false, null, null, new C5806la1(19, c5732lI, interfaceC0035Ai0), 28), null, c7639sQ, 0);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(c3724dn, set, interfaceC6123mk1, interfaceC3170bi1, interfaceC0035Ai0, tw0, i, 9);
        }
    }

    public static void c(Activity activity, String str) {
        Context applicationContext = activity.getApplicationContext();
        boolean zD = C1381Nh.O.d();
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 33) {
            try {
                Set set = AbstractC5036ih.a;
                activity.setRecentsScreenshotEnabled(!(zD && i >= 33));
            } catch (Throwable unused) {
            }
        }
        Set set2 = AbstractC5036ih.a;
        boolean z2 = C5303jh.b.m(applicationContext).a.getBoolean("shots_blocked", true);
        if (zD && (i < 33 || (z2 && AbstractC6552oM.B(AbstractC5036ih.a, str)))) {
            z = true;
        }
        try {
            if (z) {
                activity.getWindow().addFlags(8192);
            } else {
                activity.getWindow().clearFlags(8192);
            }
        } catch (Throwable unused2) {
        }
    }

    public static void d() {
        Re3.f("Not in application's main thread", g());
    }

    public static void e(Context context, C0892Io1 c0892Io1, String str) {
        Object nu1;
        try {
            nu1 = h(context, str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = EnumC4769hh.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        Object obj2 = (EnumC4769hh) nu1;
        if (obj2 == obj) {
            return;
        }
        c0892Io1.w = 0;
        C0892Io1 c0892Io2 = new C0892Io1(context, str);
        c0892Io2.B.icon = R.drawable.ic_stat_maya;
        c0892Io2.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.settings_safety_applock_note_title, new Object[0]));
        c0892Io2.f = C0892Io1.c(AbstractC8765wc3.h(context, R.string.settings_safety_applock_note_body, new Object[0]));
        c0892Io1.x = c0892Io2.b();
        if (obj2 == EnumC4769hh.Q) {
            c0892Io1.e(null);
            c0892Io1.i = null;
            c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.settings_safety_applock_note_title, new Object[0]));
            c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(context, R.string.settings_safety_applock_note_body, new Object[0]));
            c0892Io1.o = null;
            c0892Io1.B.tickerText = C0892Io1.c(null);
        }
    }

    public static void f(C0164Bo1 c0164Bo1) {
        Object nu1;
        Set set = AbstractC5036ih.a;
        int i = Build.VERSION.SDK_INT;
        try {
            nu1 = Boolean.valueOf(C1381Nh.O.d());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue() || i < 31) {
            return;
        }
        c0164Bo1.j = true;
    }

    public static boolean g() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static EnumC4769hh h(Context context, String str) {
        char c;
        if (AbstractC6552oM.B(AbstractC5036ih.b, str)) {
            c = 1;
        } else {
            c = AbstractC6552oM.B(AbstractC5036ih.c, str) ? (char) 2 : (char) 3;
        }
        EnumC4769hh enumC4769hh = EnumC4769hh.O;
        if (c != 3) {
            return enumC4769hh;
        }
        C1381Nh c1381Nh = C1381Nh.O;
        boolean zD = c1381Nh.d();
        boolean z = zD && c1381Nh.j();
        boolean z2 = C5303jh.b.m(context).a.getBoolean("hide_content", true);
        if (zD && c == 3) {
            return (z && z2) ? EnumC4769hh.Q : EnumC4769hh.P;
        }
        return enumC4769hh;
    }
}
