package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VQ0 {
    public final C1755Qw1 b;
    public volatile String d;
    public volatile long e;
    public volatile byte[] f;
    public volatile long g;
    public final Object a = new Object();
    public volatile List c = Q50.O;
    public final C2544Yl2 h = U63.a(new YQ0(EnumC1651Pw1.O, 1, 0.0f));

    public VQ0(boolean z) {
        this.b = new C1755Qw1(SystemClock.elapsedRealtime(), z);
    }

    public final void a() {
        C1755Qw1 c1755Qw1 = this.b;
        YQ0 yq0 = new YQ0(c1755Qw1.d, c1755Qw1.e, c1755Qw1.f);
        C2544Yl2 c2544Yl2 = this.h;
        c2544Yl2.getClass();
        c2544Yl2.j(null, yq0);
    }
}
