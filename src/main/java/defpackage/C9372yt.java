package defpackage;

/* JADX INFO: renamed from: yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9372yt {
    public long e;
    public long f;
    public boolean h;
    public int l;
    public boolean m;
    public int n;
    public final long a = 3000;
    public final long b = 500;
    public final long c = 1000;
    public int d = 1;
    public boolean g = true;
    public long i = -1;
    public long j = -1;
    public final long[] k = new long[3];
    public long o = -1;

    public final synchronized void a() {
        this.d = 1;
        this.i = -1L;
        this.j = -1L;
        this.l = 0;
        this.m = false;
    }

    public final synchronized int b() {
        return this.d;
    }

    public final synchronized void c(long j, boolean z) {
        try {
            if (this.d == 1) {
                return;
            }
            this.f = j;
            this.g = z;
            if (z) {
                this.h = true;
            } else {
                this.n++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(long j, Integer num) {
        try {
            if (this.d == 3 && this.j < 0) {
                boolean z = num != null && AbstractC0286Ct.b.contains(num);
                if (this.m && !z) {
                    int i = this.l;
                    long[] jArr = this.k;
                    if (i == jArr.length) {
                        int length = jArr.length;
                        for (int i2 = 1; i2 < length; i2++) {
                            long[] jArr2 = this.k;
                            jArr2[i2 - 1] = jArr2[i2];
                        }
                        this.l--;
                    }
                    long[] jArr3 = this.k;
                    int i3 = this.l;
                    this.l = i3 + 1;
                    jArr3[i3] = j;
                }
                this.m = z;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
