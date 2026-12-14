package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: gk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4516gk0 {
    public static final C4516gk0 a = new C4516gk0();
    public static final C4273fq1 b;
    public static final C3208br2 c;
    public static volatile long d;

    static {
        C4005eq1 c4005eq1 = new C4005eq1();
        c4005eq1.e(0L, TimeUnit.MILLISECONDS);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(60L, timeUnit);
        c4005eq1.f(60L, timeUnit);
        c4005eq1.c(20L, timeUnit);
        C0734Hb c0734Hb = new C0734Hb();
        synchronized (c0734Hb) {
            c0734Hb.a = 16;
        }
        c0734Hb.f();
        c4005eq1.a = c0734Hb;
        b = new C4273fq1(c4005eq1);
        c = new C3208br2(C2618Ze0.X);
    }
}
