package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.telephony.TelephonyManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: cg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3429cg3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static final C6986pz0 a() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Campaign", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        long j = C8427vM.b;
        C0453Ei2 c0453Ei2 = new C0453Ei2(j);
        C0724Gy1 c0724Gy1G = AbstractC3708dj.g(18.0f, 12.0f, 18.0f, 12.0f);
        c0724Gy1G.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1G.f(2.0f);
        c0724Gy1G.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1G.m(0.0f);
        c0724Gy1G.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c0724Gy1G.f(-2.0f);
        c0724Gy1G.c(18.45f, 11.0f, 18.0f, 11.45f, 18.0f, 12.0f);
        c0724Gy1G.b();
        C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei3 = new C0453Ei2(j);
        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(16.59f, 16.82f);
        c0724Gy1C.d(-0.33f, 0.44f, -0.24f, 1.05f, 0.2f, 1.37f);
        c0724Gy1C.d(0.53f, 0.39f, 1.09f, 0.81f, 1.62f, 1.21f);
        c0724Gy1C.d(0.44f, 0.33f, 1.06f, 0.24f, 1.38f, -0.2f);
        c0724Gy1C.d(0.0f, -0.01f, 0.01f, -0.01f, 0.01f, -0.02f);
        c0724Gy1C.d(0.33f, -0.44f, 0.24f, -1.06f, -0.2f, -1.38f);
        c0724Gy1C.d(-0.53f, -0.4f, -1.09f, -0.82f, -1.61f, -1.21f);
        c0724Gy1C.d(-0.44f, -0.33f, -1.06f, -0.23f, -1.39f, 0.21f);
        c0724Gy1C.c(16.6f, 16.81f, 16.59f, 16.82f, 16.59f, 16.82f);
        c0724Gy1C.b();
        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei4 = new C0453Ei2(j);
        C0724Gy1 c0724Gy1C2 = AbstractC1329Mu.c(19.81f, 4.81f);
        c0724Gy1C2.d(0.0f, -0.01f, -0.01f, -0.01f, -0.01f, -0.02f);
        c0724Gy1C2.d(-0.33f, -0.44f, -0.95f, -0.53f, -1.38f, -0.2f);
        c0724Gy1C2.d(-0.53f, 0.4f, -1.1f, 0.82f, -1.62f, 1.22f);
        c0724Gy1C2.d(-0.44f, 0.33f, -0.52f, 0.95f, -0.19f, 1.38f);
        c0724Gy1C2.d(0.0f, 0.01f, 0.01f, 0.01f, 0.01f, 0.02f);
        c0724Gy1C2.d(0.33f, 0.44f, 0.94f, 0.53f, 1.38f, 0.2f);
        c0724Gy1C2.d(0.53f, -0.39f, 1.09f, -0.82f, 1.62f, -1.22f);
        c0724Gy1C2.c(20.05f, 5.87f, 20.13f, 5.25f, 19.81f, 4.81f);
        c0724Gy1C2.b();
        C6450nz0.a(c6450nz0, c0724Gy1C2.O, "", c0453Ei4, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei5 = new C0453Ei2(j);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(8.0f, 9.0f);
        c0724Gy1.e(4.0f);
        c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0724Gy1.m(2.0f);
        c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1.f(1.0f);
        c0724Gy1.m(3.0f);
        c0724Gy1.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1.f(0.0f);
        c0724Gy1.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1.m(-3.0f);
        c0724Gy1.f(1.0f);
        c0724Gy1.h(5.0f, 3.0f);
        c0724Gy1.l(6.0f);
        c0724Gy1.g(8.0f, 9.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei5, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei6 = new C0453Ei2(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C1555Oy1(15.5f, 12.0f));
        arrayList.add(new C2075Ty1(0.0f, -1.33f, -0.58f, -2.53f, -1.5f, -3.35f));
        arrayList.add(new C2971az1(6.69f));
        arrayList.add(new C1243Ly1(14.92f, 14.53f, 15.5f, 13.33f, 15.5f, 12.0f));
        arrayList.add(C1140Ky1.c);
        C6450nz0.a(c6450nz0, arrayList, "", c0453Ei6, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    public static boolean b(Context context) {
        int mode;
        boolean z;
        boolean z2;
        Context applicationContext = context.getApplicationContext();
        try {
            Object systemService = applicationContext.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            mode = audioManager != null ? audioManager.getMode() : 0;
        } catch (Exception unused) {
        }
        if (AbstractC4986iW.d(applicationContext, "android.permission.READ_PHONE_STATE") == 0) {
            try {
                Object systemService2 = applicationContext.getSystemService("phone");
                TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
                if (telephonyManager != null) {
                    z = telephonyManager.getCallState() == 0;
                    z2 = true;
                } else {
                    z2 = false;
                    z = true;
                }
            } catch (Exception unused2) {
            }
        } else {
            z2 = false;
            z = true;
        }
        if (!z2 || z) {
            return mode == 1 || mode == 2 || mode == 3 || mode == 4;
        }
        return true;
    }
}
