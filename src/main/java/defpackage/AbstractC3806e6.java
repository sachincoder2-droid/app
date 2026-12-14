package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3806e6 {
    public static File a;
    public static final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final C3639dU e;

    static {
        C7747so2 c7747so2B = F63.b();
        AbstractC5651l00.b.getClass();
        e = AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, XG2.P.v0(1)));
    }

    public static void a() {
        if (d.compareAndSet(false, true)) {
            AbstractC5030if3.f(e, null, 0, new C3539d6(2, null), 3);
        }
    }

    public static void b(Context context) {
        if (a == null) {
            a = new File(context.getExternalFilesDir(null), "agent_trace.log");
        }
    }

    public static void c(String str) {
        if (a == null) {
            return;
        }
        AtomicInteger atomicInteger = c;
        if (atomicInteger.get() >= 4000) {
            return;
        }
        b.add((System.currentTimeMillis() % ((long) 1000000)) + " " + str + "\n");
        atomicInteger.incrementAndGet();
        a();
    }
}
