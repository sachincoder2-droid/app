package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PG2 {
    public final int a = 100000;
    public RA0 b;
    public RA0 c;
    public int d;
    public Long e;
    public boolean f;

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    public final void a(C6775pA2 c6775pA2) {
        RA0 ra0;
        C6775pA2 c6775pA3;
        this.f = false;
        RA0 ra1 = this.b;
        if (c6775pA2.equals(ra1 != null ? (C6775pA2) ra1.Q : null)) {
            return;
        }
        C0950Jd c0950Jd = c6775pA2.a;
        String str = c0950Jd.O;
        RA0 ra2 = this.b;
        if (AbstractC2894ag3.b(str, (ra2 == null || (c6775pA3 = (C6775pA2) ra2.Q) == null) ? null : c6775pA3.a.O)) {
            RA0 ra3 = this.b;
            if (ra3 == null) {
                return;
            }
            ra3.Q = c6775pA2;
            return;
        }
        this.b = new RA0(this.b, c6775pA2, false, 19);
        this.c = null;
        int length = c0950Jd.O.length() + this.d;
        this.d = length;
        if (length > this.a) {
            RA0 ra4 = this.b;
            if ((ra4 != null ? (RA0) ra4.P : null) == null) {
                return;
            }
            while (true) {
                if (ra4 == null) {
                    ra0 = null;
                } else {
                    RA0 ra5 = (RA0) ra4.P;
                    if (ra5 != null) {
                        ra0 = (RA0) ra5.P;
                    } else {
                        ra0 = null;
                    }
                }
                if (ra0 == null) {
                    break;
                } else {
                    ra4 = (RA0) ra4.P;
                }
            }
            if (ra4 == null) {
                return;
            }
            ra4.P = null;
        }
    }
}
