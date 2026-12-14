package defpackage;

import android.os.Build;

/* JADX INFO: renamed from: e80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3817e80 implements BN1 {
    public static boolean c() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean d() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }
}
