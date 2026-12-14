package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B10 {
    public final long a = 60000;
    public final Object b = new Object();
    public final C8791wi c = new C8791wi();
    public double d;
    public volatile int e;
    public volatile double f;

    public final A10 a() {
        synchronized (this.b) {
            try {
                if (this.c.isEmpty()) {
                    this.b.wait(200L);
                }
                C8791wi c8791wi = this.c;
                A10 a10 = (A10) (c8791wi.isEmpty() ? null : c8791wi.o());
                if (a10 == null) {
                    return null;
                }
                this.d -= a10.a();
                if (this.c.isEmpty()) {
                    this.d = 0.0d;
                }
                return a10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            this.c.clear();
            this.d = 0.0d;
            this.e = 0;
            this.f = 0.0d;
        }
    }
}
