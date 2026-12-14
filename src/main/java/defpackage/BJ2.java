package defpackage;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class BJ2 {
    public static final long b = TimeUnit.HOURS.toSeconds(1);
    public static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static BJ2 d;
    public final C0715Gw0 a;

    public BJ2(C0715Gw0 c0715Gw0) {
        this.a = c0715Gw0;
    }

    public final boolean a(C4791hm c4791hm) {
        if (TextUtils.isEmpty(c4791hm.c)) {
            return true;
        }
        long j = c4791hm.f + c4791hm.e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.a.getClass();
        return j < timeUnit.toSeconds(System.currentTimeMillis()) + b;
    }
}
