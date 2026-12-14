package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FA {
    public final long a;
    public long b;
    public Object c;

    public /* synthetic */ FA(Object obj, long j, long j2) {
        this.c = obj;
        this.a = j;
        this.b = j2;
    }

    public synchronized void a(String str) {
        C2056Tt2 c2056Tt2 = (C2056Tt2) this.c;
        if (AbstractC2894ag3.b(c2056Tt2 != null ? c2056Tt2.a : null, str)) {
            this.c = null;
        }
    }

    public C7499rt2 b(C2056Tt2 c2056Tt2, long j, boolean z) {
        long jC = this.a;
        if (!z) {
            jC = AbstractC9316yf3.c((c2056Tt2.d + jC) - j, 0L);
        }
        return new C7499rt2(c2056Tt2.c, AbstractC9316yf3.i((int) (jC / ((long) 1000)), 0, 255), z);
    }

    public synchronized boolean c() {
        return ((String) this.c) != null;
    }

    public synchronized void d(long j) {
        try {
            C2056Tt2 c2056Tt2 = (C2056Tt2) this.c;
            if (c2056Tt2 == null) {
                return;
            }
            int iC = AbstractC0094Ax.C(c2056Tt2.f);
            if (iC != 0) {
                if (iC == 2 && j - c2056Tt2.g >= this.b) {
                    this.c = null;
                }
            } else if (j - c2056Tt2.d >= this.a) {
                this.c = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String e(long j, boolean z, boolean z2) {
        String str = (String) this.c;
        if (str == null) {
            return null;
        }
        this.c = null;
        if (z && !z2) {
            long j2 = this.a;
            long j3 = j - this.b;
            if (0 > j3 || j3 > j2) {
                str = null;
            }
            return str;
        }
        return null;
    }

    public FA(int i) {
        switch (i) {
            case 1:
                this.a = 60000L;
                this.b = 120000L;
                break;
            default:
                this.a = 15000L;
                break;
        }
    }

    public /* synthetic */ FA(AH2 ah2, long j) {
        this(ah2, j, 0L);
    }
}
