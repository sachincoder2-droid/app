package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Ha0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0731Ha0 {
    public static final Set a = B52.i("com.android.phone", "com.android.dialer", "com.google.android.dialer", "com.samsung.android.dialer", "com.android.emergency", "com.google.android.apps.safetyhub", "com.android.server.telecom", "com.coloros.phonemanager", "com.android.incallui");

    public static boolean a(String str, String str2, Set set) {
        return str.equals(str2) || str.equals("android") || str.equals("com.android.systemui") || set.contains(str) || AbstractC5868ln2.x(str, "inputmethod", true) || AbstractC8011tn2.l(str, ".ime", false) || AbstractC5868ln2.x(str, ".ime.", false) || a.contains(str);
    }

    public static long b(long j, long j2, EnumC0627Ga0 enumC0627Ga0) {
        if (!(j > j2)) {
            return 0L;
        }
        long j3 = enumC0627Ga0.P;
        if (j3 <= 0) {
            return 0L;
        }
        return Math.min(j, j2 + j3);
    }
}
