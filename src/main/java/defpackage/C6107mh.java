package defpackage;

/* JADX INFO: renamed from: mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6107mh {
    public long a;
    public long b;
    public int c;

    public boolean a(long j) {
        if (j < 0 || j > this.a) {
            return false;
        }
        this.b = j;
        return true;
    }

    public C5911ly1 b() {
        long j = this.b;
        long j2 = this.a;
        if (j >= j2) {
            return null;
        }
        return new C5911ly1(Long.valueOf(j), Integer.valueOf((int) Math.min(this.c, j2 - this.b)));
    }
}
