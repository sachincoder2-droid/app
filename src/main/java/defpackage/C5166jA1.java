package defpackage;

import android.os.Handler;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: jA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5166jA1 {
    public final long a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public C5166jA1(LS1 ls1, YJ1 yj1) {
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.b = ls1;
        this.c = yj1;
        this.a = millis;
        this.d = new Object();
        this.e = new LinkedHashMap();
    }

    public void a(C1504Ol2 c1504Ol2) {
        Runnable runnable;
        synchronized (this.d) {
            runnable = (Runnable) ((LinkedHashMap) this.e).remove(c1504Ol2);
        }
        if (runnable != null) {
            ((Handler) ((LS1) this.b).O).removeCallbacks(runnable);
        }
    }

    public void b(C1504Ol2 c1504Ol2) {
        PO1 po1 = new PO1(9, this, c1504Ol2);
        synchronized (this.d) {
        }
        LS1 ls1 = (LS1) this.b;
        ((Handler) ls1.O).postDelayed(po1, this.a);
    }

    public C5166jA1(KA1 ka1, C5498kQ1 c5498kQ1, C5434kA1 c5434kA1) {
        this.d = ka1;
        this.e = c5434kA1;
        this.b = ka1.c;
        this.a = c5498kQ1.O;
        String str = ka1.e;
        this.c = AbstractC8011tn2.o(str) ? "application/octet-stream" : str;
    }
}
