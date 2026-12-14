package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: pl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6931pl1 {
    public static final Set u = B52.i("off", "band", "bandh", "disable", "disabled", "name_off", "naam band");
    public static final Set v = B52.i("name", "naam", "name_only", "name only", "name-only", "naam wala");
    public volatile boolean b;
    public volatile long c;
    public boolean d;
    public boolean e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public boolean m;
    public boolean n;
    public long o;
    public long p;
    public int s;
    public int t;
    public final long a = 8000;
    public long q = -1;
    public final long[] r = new long[16];

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public final synchronized boolean a(long j) {
        boolean z;
        if (b(j)) {
            z = true;
        } else {
            long j2 = this.l;
            if (j2 <= 0 || j2 >= i()) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public final boolean b(long j) {
        return this.e || j < i();
    }

    public final boolean c(long j) {
        if (!this.e) {
            long j2 = this.g;
            if (j2 <= 0 || j > j2) {
                return false;
            }
        }
        return true;
    }

    public final void d(long j, boolean z) {
        this.k = false;
        if (!z) {
            this.i = false;
            this.h = j + 2000;
        } else {
            this.i = true;
            this.j = false;
            this.h = Math.max(this.h, j + this.a);
        }
    }

    public final void e(long j) {
        boolean z = this.i || this.k;
        this.i = false;
        this.k = false;
        this.h = z ? j + 2000 : Math.min(this.h, j + 2000);
    }

    public final synchronized EnumC6663ol1 f(long j) {
        EnumC6663ol1 enumC6663ol1;
        try {
            if (!this.b) {
                enumC6663ol1 = EnumC6663ol1.O;
            } else if (this.c > j) {
                enumC6663ol1 = EnumC6663ol1.P;
            } else {
                enumC6663ol1 = a(j) ? EnumC6663ol1.Q : EnumC6663ol1.R;
            }
        } catch (Throwable th) {
            throw th;
        }
        return enumC6663ol1;
    }

    public final synchronized void g(boolean z) {
        try {
            if (this.b == z) {
                return;
            }
            this.b = z;
            if (!z) {
                this.c = 0L;
                this.d = false;
            }
            this.h = 0L;
            this.i = false;
            this.j = false;
            this.k = false;
            this.q = -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean h(long j, long j2) {
        int i = this.s;
        for (int i2 = 0; i2 < i; i2++) {
            long j3 = this.r[i2];
            if (j <= j3 && j3 <= j2) {
                return true;
            }
        }
        return false;
    }

    public final long i() {
        long j = this.h;
        long j2 = 0;
        if (this.i || this.k) {
            long j3 = this.f;
            if (j3 > 0) {
                j2 = j3 + this.a;
            }
        }
        return Math.max(j, j2);
    }
}
