package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Bm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0157Bm2 {
    public static final ReentrantLock c = new ReentrantLock();
    public static C0157Bm2 d;
    public final ReentrantLock a = new ReentrantLock();
    public final SharedPreferences b;

    public C0157Bm2(Context context) {
        this.b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static C0157Bm2 a(Context context) {
        Je3.h(context);
        ReentrantLock reentrantLock = c;
        reentrantLock.lock();
        try {
            if (d == null) {
                d = new C0157Bm2(context.getApplicationContext());
            }
            return d;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String b(String str) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
