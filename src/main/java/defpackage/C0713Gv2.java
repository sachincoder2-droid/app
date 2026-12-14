package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Gv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0713Gv2 {
    public static final SecureRandom a = new SecureRandom();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    public static boolean a(Context context, Uri uri) {
        String path;
        Object nu1;
        if (!AbstractC2894ag3.b(uri.getScheme(), "file") || (path = uri.getPath()) == null) {
            return false;
        }
        try {
            nu1 = Boolean.valueOf(AbstractC8011tn2.u(new File(path).getCanonicalPath(), new File(context.getCacheDir(), "tapsend_share").getCanonicalPath() + File.separator, false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static void b(long j, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            File[] fileArrListFiles = new File(context.getCacheDir(), "tapsend_share").listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (jCurrentTimeMillis - file.lastModified() >= j) {
                        AbstractC3946ed0.h(file);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
