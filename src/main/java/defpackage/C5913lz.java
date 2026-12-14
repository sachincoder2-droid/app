package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;

/* JADX INFO: renamed from: lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5913lz {
    public final YJ1 a;
    public final ArrayMap b = new ArrayMap(4);

    public C5913lz(YJ1 yj1) {
        this.a = yj1;
    }

    public static C5913lz a(Context context, Handler handler) {
        YJ1 c6181mz;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c6181mz = new C6717oz(context, null);
        } else if (i >= 29) {
            c6181mz = new C6449nz(context, null);
        } else {
            c6181mz = i >= 28 ? new C6181mz(context, null) : new YJ1(context, new C6985pz(handler));
        }
        return new C5913lz(c6181mz);
    }

    public final C9124xy b(String str) {
        C9124xy c9124xy;
        synchronized (this.b) {
            c9124xy = (C9124xy) this.b.get(str);
            if (c9124xy == null) {
                try {
                    C9124xy c9124xy2 = new C9124xy(this.a.j(str), str);
                    this.b.put(str, c9124xy2);
                    c9124xy = c9124xy2;
                } catch (AssertionError e) {
                    throw new C4571gy(e.getMessage(), e);
                }
            }
        }
        return c9124xy;
    }
}
