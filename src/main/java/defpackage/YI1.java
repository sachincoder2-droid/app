package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YI1 {
    public long d;
    public long e;
    public boolean f;
    public int h;
    public long i;
    public long j;
    public final long a = 48000;
    public boolean b = true;
    public long c = -1;
    public long g = -1;

    public final void a(long j) {
        if (this.b) {
            long j2 = this.c;
            if (j2 >= 0 && j - j2 >= 350) {
                this.b = false;
                this.e = ((j2 + 350) * 1000) + this.d;
                this.d = 0L;
                this.c = -1L;
            }
        }
        if (this.b) {
            return;
        }
        long j3 = this.e;
        if ((j * 1000) - j3 >= 250000) {
            if (this.f) {
                long j4 = j - (j3 / 1000);
                this.h++;
                this.i += j4;
                this.j = Math.max(this.j, j4);
                this.f = false;
            }
            this.g = this.e / 1000;
            this.b = true;
            this.c = -1L;
            this.d = 0L;
        }
    }
}
