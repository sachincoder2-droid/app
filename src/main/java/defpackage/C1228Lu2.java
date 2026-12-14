package defpackage;

import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Lu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1228Lu2 {
    public final List a;
    public final boolean c;
    public volatile List d;
    public volatile C0991Jn0 e;
    public volatile C4282fs2 f;
    public volatile SD0 g;
    public volatile SD0 h;
    public volatile long i;
    public volatile boolean k;
    public final AtomicInteger l;
    public final String b = null;
    public volatile long j = SystemClock.elapsedRealtime();
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();

    public C1228Lu2(List list, boolean z, boolean z2) {
        this.a = list;
        this.c = z;
        this.l = new AtomicInteger(!z2 ? 1 : 0);
    }

    public final List a() {
        return this.d;
    }

    public final long b() {
        return this.i;
    }

    public final void c() {
        this.f = null;
    }
}
