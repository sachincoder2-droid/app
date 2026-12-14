package defpackage;

/* JADX INFO: renamed from: Iq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0901Iq2 {
    public final long a = 60000;
    public long b = -1;
    public int c;
    public int d;
    public long e;
    public Object f;
    public long g;

    public final void a(long j) {
        if (this.f != null) {
            this.e = Math.max(this.e, j - this.g);
        }
        this.f = null;
    }

    public final String b(long j) {
        long jMax = Math.max(this.e, this.f != null ? j - this.g : 0L);
        int i = this.c;
        int i2 = this.d;
        long j2 = ((j - this.b) + ((long) 500)) / ((long) 1000);
        StringBuilder sbK = AbstractC1329Mu.k(i, i2, "switches=", " fails=", " stuck_ms=");
        sbK.append(jMax);
        sbK.append(" s=");
        sbK.append(j2);
        return sbK.toString();
    }
}
