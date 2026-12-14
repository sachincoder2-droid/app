package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: nj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6388nj2 {
    public static volatile Context d;
    public static volatile String e;
    public static volatile C6385nj f;
    public static volatile C6269nI0 g;
    public static volatile int i;
    public static final C6388nj2 a = new C6388nj2();
    public static final int[] b = {13, 14, 15, 16, 17, 18};
    public static final int[] c = {19, 20, 21, 22};
    public static final AtomicInteger h = new AtomicInteger(0);
    public static final ExecutorService j = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(12));

    public static C6269nI0 a(Context context, InterfaceC0139Bi0 interfaceC0139Bi0) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("hasi/laugh_head.bin");
            try {
                byte[] bArr = C6269nI0.h;
                C6269nI0 c6269nI0M = Ng3.m(AbstractC9048xf3.g(inputStreamOpen));
                AbstractC8254uh3.a(inputStreamOpen, null);
                return c6269nI0M;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            String simpleName = th3.getClass().getSimpleName();
            String message = th3.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC0139Bi0.k("HASI head unavailable: " + simpleName + ": " + AbstractC5868ln2.p0(120, message));
            return null;
        }
    }

    public static Future b(final long j2, final float[] fArr) {
        AtomicInteger atomicInteger = h;
        if (atomicInteger.incrementAndGet() > 6) {
            atomicInteger.decrementAndGet();
            i++;
            return null;
        }
        try {
            return j.submit(new Callable() { // from class: kj2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    float[] fArr2 = fArr;
                    long j3 = j2;
                    C7485rq0 c7485rq0H = null;
                    try {
                        C6385nj c6385nj = C6388nj2.f;
                        if (c6385nj != null) {
                            c7485rq0H = c6385nj.h(j3, fArr2);
                        }
                    } catch (Throwable unused) {
                    }
                    C6388nj2.h.decrementAndGet();
                    return c7485rq0H;
                }
            });
        } catch (Throwable unused) {
            h.decrementAndGet();
            return null;
        }
    }
}
