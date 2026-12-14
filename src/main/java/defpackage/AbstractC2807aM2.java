package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: aM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2807aM2 {
    public final C3075bM2 a = new C3075bM2();

    public final void a(SX1 sx1) {
        AutoCloseable autoCloseable;
        C3075bM2 c3075bM2 = this.a;
        if (c3075bM2 != null) {
            if (c3075bM2.d) {
                C3075bM2.a(sx1);
                return;
            }
            synchronized (c3075bM2.a) {
                autoCloseable = (AutoCloseable) c3075bM2.b.put("androidx.lifecycle.savedstate.vm.tag", sx1);
            }
            C3075bM2.a(autoCloseable);
        }
    }

    public final void b() {
        C3075bM2 c3075bM2 = this.a;
        if (c3075bM2 != null && !c3075bM2.d) {
            c3075bM2.d = true;
            synchronized (c3075bM2.a) {
                try {
                    Iterator it = c3075bM2.b.values().iterator();
                    while (it.hasNext()) {
                        C3075bM2.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c3075bM2.c.iterator();
                    while (it2.hasNext()) {
                        C3075bM2.a((AutoCloseable) it2.next());
                    }
                    c3075bM2.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c();
    }

    public void c() {
    }
}
