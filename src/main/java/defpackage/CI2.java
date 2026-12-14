package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CI2 {
    public boolean d;
    public long f;
    public boolean g;
    public long h;
    public long i;
    public boolean k;
    public int n;
    public final long a = 2000;
    public final long b = 1100;
    public final int c = 500;
    public boolean e = true;
    public boolean j = true;
    public float l = 0.005f;
    public final C8791wi m = new C8791wi();

    public final void a(C5491kO2 c5491kO2) {
        this.k = false;
        C8791wi c8791wi = this.m;
        if (c8791wi.isEmpty()) {
            return;
        }
        while (!c8791wi.isEmpty()) {
            c5491kO2.k(c8791wi.o());
        }
        this.n = 0;
    }

    public final void b() {
        this.m.clear();
        this.n = 0;
        this.g = false;
        this.h = 0L;
        this.i = 0L;
        this.j = true;
        this.k = false;
        this.e = true;
        this.f = 0L;
        this.l = 0.005f;
    }
}
