package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class SL1 {
    public static final C5782lU1 a = new C5782lU1();
    public static final Object b = new Object();
    public static C8128uE0 c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? QL1.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static C8128uE0 b() {
        C8128uE0 c8128uE0 = new C8128uE0();
        c = c8128uE0;
        a.i(c8128uE0);
        return c;
    }

    public static void c(Context context, boolean z) {
        RL1 rl1A;
        int i;
        if (z || c == null) {
            synchronized (b) {
                if (!z) {
                    try {
                        if (c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28 && i2 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i3 = 0;
                    boolean z2 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z3 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                rl1A = RL1.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            rl1A = null;
                        }
                        if (rl1A != null && rl1A.c == jA && (i = rl1A.b) != 2) {
                            i3 = i;
                        } else if (z2) {
                            i3 = 1;
                        } else if (z3) {
                            i3 = 2;
                        }
                        if (z && z3 && i3 != 1) {
                            i3 = 2;
                        }
                        RL1 rl1 = new RL1(1, (rl1A == null || rl1A.b != 2 || i3 != 1 || length >= rl1A.d) ? i3 : 3, jA, length2);
                        if (rl1A == null || !rl1A.equals(rl1)) {
                            try {
                                rl1.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
