package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: Oj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1494Oj0 {
    public static final C1494Oj0 a = new C1494Oj0();
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2989b3(5));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static volatile File e;
    public static volatile boolean f;
    public static volatile boolean g;

    public final void a(Context context) {
        if (f) {
            return;
        }
        try {
            File file = new File(context.getFilesDir(), "gemini_budget.json");
            e = file;
            C3440cj c3440cjB = X53.b(file, new C8840wu(1, 3));
            g = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str != null) {
                C1390Nj0.d.d(new JSONObject(str), System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        f = true;
    }
}
