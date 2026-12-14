package defpackage;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class A73 {
    public static final C7958tc0 a;
    public static final C7958tc0[] b;
    public static C6986pz0 c;

    static {
        C7958tc0 c7958tc0 = new C7958tc0(7L, "moduleinstall");
        a = c7958tc0;
        b = new C7958tc0[]{c7958tc0};
    }

    public static final void a(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        c7639sQ.d0(-1487534006);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi1) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = i;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            c7639sQ.b0(-453919390);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C0835Ia0.b.m(applicationContext);
                c7639sQ.l0(objQ);
            }
            C0835Ia0 c0835Ia0 = (C0835Ia0) objQ;
            Object objI = AbstractC9355yo2.i(-453917635, c7639sQ, false);
            if (objI == c6536oI) {
                objI = R03.d(0);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            c7639sQ.r(false);
            int iH = c8322uy1.h();
            AbstractC2904ai3.j(AbstractC6726p03.y0(), AbstractC5952m63.i(R.string.settings_safety_ffeat_tg_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_ffeat_tg_subtitle, c7639sQ), 0L, null, false, "face_lock.touch_guard_face", ZF2.m(899674219, c7639sQ, new Z90(iH, c0835Ia0, interfaceC0139Bi1, c8322uy1, 0)), c7639sQ, 113246208, 116);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 16;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            i3 = i;
            AbstractC2904ai3.j(Gh3.a(), AbstractC5952m63.i(R.string.settings_safety_ffeat_vg_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_ffeat_vg_subtitle, c7639sQ), 0L, null, false, "face_lock.guard_mode", ZF2.m(-1101117612, c7639sQ, new Z90(iH, c0835Ia0, interfaceC0139Bi1, c8322uy1, 1)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c7639sQ.b0(-453843412);
            boolean zE = c7639sQ.e(iH);
            Object objQ2 = c7639sQ.Q();
            if (zE || objQ2 == c6536oI) {
                objQ2 = Boolean.valueOf(Settings.canDrawOverlays(applicationContext));
                c7639sQ.l0(objQ2);
            }
            boolean zBooleanValue = ((Boolean) objQ2).booleanValue();
            c7639sQ.r(false);
            AbstractC2904ai3.j(AbstractC6726p03.v0(), AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_subtitle, c7639sQ), 0L, null, false, "face_lock.morning_hello", ZF2.m(880044467, c7639sQ, new C3129ba0(iH, c0835Ia0, zBooleanValue, c8322uy1, context)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            AbstractC2904ai3.j(AbstractC6726p03.l(), AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_subtitle, c7639sQ), 0L, null, false, "face_lock.watchman", ZF2.m(-1433760750, c7639sQ, new UB(iH, c0835Ia0, context, c8322uy1, applicationContext)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            b(interfaceC0139Bi0, c7639sQ, i4 & 14);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(interfaceC0139Bi0, interfaceC0139Bi1, i3, 19);
        }
    }

    public static final void b(InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        c7639sQ.d0(990618600);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            i3 = i;
        } else {
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C5582kj0.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(AbstractC6078mb0.f, c7639sQ);
            c7639sQ.b0(1810674881);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                int i4 = Build.VERSION.SDK_INT;
                boolean z = true;
                if (i4 < 34 ? i4 < 33 ? AbstractC4986iW.d(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 && AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                objQ = AbstractC1329Mu.b(z, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(1810677358, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Q50.O, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1810680232, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI2;
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(new I2(5), new J3(12, interfaceC6123mk1, applicationContext), c7639sQ, 8);
            String string = ((InterfaceC4780hj0) interfaceC6123mk1F.getValue()) instanceof C4512gj0 ? "running" : ((InterfaceC4780hj0) interfaceC6123mk1F.getValue()).toString();
            Boolean bool = (Boolean) interfaceC6123mk1.getValue();
            bool.getClass();
            A03.g(string, bool, (InterfaceC5008ib0) interfaceC6123mk1F2.getValue(), new C3664da0(null, interfaceC6123mk2, interfaceC6123mk1, c8322uy1, applicationContext), c7639sQ);
            i3 = i;
            AbstractC2904ai3.j(AbstractC6726p03.K(), AbstractC5952m63.i(R.string.settings_safety_ffeat_gallery_title, c7639sQ), null, "\"Mantosh ki photos dikhao\"", 0L, null, false, "face_lock.gallery", ZF2.m(-1186730487, c7639sQ, new C7530s1(interfaceC6123mk1, bu0G, interfaceC6123mk1F, c8322uy1, interfaceC6123mk2, applicationContext, interfaceC0139Bi0)), c7639sQ, 113249280, 116);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BG(i3, 1, interfaceC0139Bi0);
        }
    }

    public static final void c(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(i);
    }

    public static final String d(SecureRandom secureRandom, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(secureRandom.nextInt(62)));
        }
        return sb.toString();
    }
}
