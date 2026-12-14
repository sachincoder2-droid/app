package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Qx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1757Qx {
    public static final long i;
    public static final long j;
    public final int a;
    public final Executor b;
    public final C8316ux c;
    public final C1909Sj d;
    public final boolean e;
    public long f = i;
    public final ArrayList g = new ArrayList();
    public final C1549Ox h = new C1549Ox(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        i = timeUnit.toNanos(1L);
        j = timeUnit.toNanos(5L);
    }

    public C1757Qx(int i2, Executor executor, C8316ux c8316ux, boolean z, C1909Sj c1909Sj) {
        this.a = i2;
        this.b = executor;
        this.c = c8316ux;
        this.e = z;
        this.d = c1909Sj;
    }
}
