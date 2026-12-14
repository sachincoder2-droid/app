package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: se1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7701se1 {
    public static final C7701se1 a = new C7701se1();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static volatile C1750Qv0 c;
    public static volatile boolean d;

    public static int a(Context context, Long l) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        List listQ = AbstractC0450Ei.Q(Build.SUPPORTED_ABIS);
        long j = memoryInfo.totalMem;
        boolean zIsLowRamDevice = activityManager.isLowRamDevice();
        if (!listQ.contains("arm64-v8a")) {
            return 2;
        }
        if (zIsLowRamDevice) {
            return 4;
        }
        if (1 > j || j >= 5500000000L) {
            return (l == null || l.longValue() <= 400) ? 1 : 5;
        }
        return 3;
    }

    public static EnumC1263Md1 b(int i, Context context, boolean z, boolean z2) {
        EnumC1263Md1 enumC1263Md1;
        Context applicationContext = context.getApplicationContext();
        C1887Sd1 c1887Sd1 = C1887Sd1.o;
        if (c1887Sd1.g(applicationContext)) {
            File fileC = c1887Sd1.c(applicationContext);
            if (new File(fileC, "model.onnx").isFile() && new File(fileC, "model.onnx_data").isFile() && new File(fileC, "tokenizer.bin").isFile() && !d) {
                d = true;
                c1887Sd1.d(applicationContext, false, EZ0.d0);
            }
        }
        EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.i6.O.getValue();
        boolean z3 = (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) ? false : true;
        Object systemService = applicationContext.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        boolean zIsActiveNetworkMetered = connectivityManager != null ? connectivityManager.isActiveNetworkMetered() : true;
        int iA = a(applicationContext, null);
        boolean z4 = d(applicationContext) != null;
        boolean z5 = applicationContext.getSharedPreferences("memsearch", 0).getBoolean("fetched_slow", false);
        EnumC1263Md1 enumC1263Md2 = EnumC1263Md1.FETCH;
        if (z4) {
            enumC1263Md1 = EnumC1263Md1.HAVE_IT;
        } else if (iA != 1) {
            enumC1263Md1 = EnumC1263Md1.DEVICE;
        } else if (z5) {
            enumC1263Md1 = EnumC1263Md1.SLOW_BEFORE;
        } else if (!z) {
            enumC1263Md1 = EnumC1263Md1.FREE;
        } else if (z3) {
            enumC1263Md1 = EnumC1263Md1.IN_SESSION;
        } else {
            enumC1263Md1 = (z2 || i >= 12) ? enumC1263Md2 : EnumC1263Md1.FEW_ITEMS;
        }
        if (enumC1263Md1 == enumC1263Md2) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("MEMSEARCH fetch start items=" + i + " user=" + z2 + " metered=" + zIsActiveNetworkMetered);
            c1887Sd1.d(applicationContext, z2, new C5806la1(2, c1887Sd1, applicationContext));
        } else if (z2) {
            File file2 = AbstractC3806e6.a;
            PU1.f("MEMSEARCH fetch refused verdict=", enumC1263Md1.O);
        }
        return enumC1263Md1;
    }

    public static Long c(Context context) {
        long j = context.getSharedPreferences("memsearch", 0).getLong("warm_ms", -1L);
        Long lValueOf = Long.valueOf(j);
        if (j >= 0) {
            String string = context.getSharedPreferences("memsearch", 0).getString("warm_tag", null);
            File fileD = d(context);
            if (AbstractC2894ag3.b(string, fileD != null ? AbstractC6136mn2.f(fileD) : null)) {
                return lValueOf;
            }
        }
        return null;
    }

    public static File d(Context context) {
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getApplicationContext().getFilesDir();
        }
        File file = new File(externalFilesDir, "memsearch");
        if (AbstractC6136mn2.d(file)) {
            return file;
        }
        C1887Sd1 c1887Sd1 = C1887Sd1.o;
        if (c1887Sd1.g(context) && AbstractC6136mn2.d(c1887Sd1.c(context))) {
            return c1887Sd1.c(context);
        }
        return null;
    }
}
