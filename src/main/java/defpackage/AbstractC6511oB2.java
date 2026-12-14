package defpackage;

/* JADX INFO: renamed from: oB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6511oB2 {
    public static final ThreadLocal a = new ThreadLocal();

    public static J70 a() {
        ThreadLocal threadLocal = a;
        J70 j70 = (J70) threadLocal.get();
        if (j70 != null) {
            return j70;
        }
        C1521Oq c1521Oq = new C1521Oq(Thread.currentThread());
        threadLocal.set(c1521Oq);
        return c1521Oq;
    }
}
