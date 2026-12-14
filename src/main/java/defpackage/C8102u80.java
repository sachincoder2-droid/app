package defpackage;

/* JADX INFO: renamed from: u80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8102u80 {
    public final long a;
    public final long b;

    public C8102u80(long j, long j2) {
        if (j2 == 0) {
            this.a = 0L;
            this.b = 1L;
        } else {
            this.a = j;
            this.b = j2;
        }
    }

    public final String toString() {
        return this.a + "/" + this.b;
    }
}
