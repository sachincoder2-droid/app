package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class PW2 {
    public static final PW2 b;
    public C5273jb a;

    static {
        PW2 pw2 = new PW2();
        pw2.a = null;
        b = pw2;
    }

    public static C5273jb a(Context context) {
        C5273jb c5273jb;
        PW2 pw2 = b;
        synchronized (pw2) {
            try {
                if (pw2.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    pw2.a = new C5273jb(context, 1);
                }
                c5273jb = pw2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5273jb;
    }
}
