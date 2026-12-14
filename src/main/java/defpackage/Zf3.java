package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Zf3 {
    public static volatile boolean a;

    public static String a(C5913lz c5913lz, Integer num, List list) {
        if (num == null || !list.contains("0") || !list.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) c5913lz.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) c5913lz.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }

    public static boolean b(Context context) {
        Object nu1;
        Object nu2;
        try {
            nu1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).getBoolean("device_locked", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        if (!zBooleanValue) {
            return false;
        }
        try {
            nu2 = Integer.valueOf(context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).getInt("classifier_version", 1));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = 1;
        }
        int iIntValue = ((Number) nu2).intValue();
        if (!zBooleanValue || iIntValue >= 3) {
            return true;
        }
        try {
            context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).edit().putBoolean("device_locked", false).putInt("classifier_version", 3).commit();
        } catch (Throwable unused) {
        }
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("[intimacy] stale minor lock cleared (classifier v" + iIntValue + " < v3)");
        } catch (Throwable unused2) {
        }
        return false;
    }

    public static boolean c() {
        WatchmanActivity watchmanActivity = WatchmanActivity.q0;
        return watchmanActivity != null && watchmanActivity.o0;
    }

    public static boolean d(Context context) {
        return a || b(context);
    }

    public static C8977xP1 e(EnumC2778aF1 enumC2778aF1) {
        int iOrdinal = enumC2778aF1.ordinal();
        if (iOrdinal == 0) {
            return C8977xP1.h;
        }
        if (iOrdinal == 1) {
            return C8977xP1.i;
        }
        throw new C6288nN();
    }

    public static List f(String str) {
        if (str.equals("facebook")) {
            return Collections.singletonList(EnumC2778aF1.S);
        }
        return str.equals("both") ? AbstractC6820pM.i(EnumC2778aF1.R, EnumC2778aF1.S) : Collections.singletonList(EnumC2778aF1.R);
    }
}
