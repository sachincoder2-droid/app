package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class PQ {
    public static final C4273fq1 a;
    public static volatile AbstractC5045ii3 b;

    static {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(60L, timeUnit);
        c4005eq1.e(90L, timeUnit);
        c4005eq1.f(120L, timeUnit);
        a = new C4273fq1(c4005eq1);
    }
}
