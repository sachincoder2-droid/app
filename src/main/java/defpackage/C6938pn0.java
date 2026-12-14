package defpackage;

/* JADX INFO: renamed from: pn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6938pn0 {
    public volatile long a;
    public volatile long b;

    public final boolean a(long j, long j2) {
        if (this.a >= 0 && j > this.a) {
            long j3 = j2 - this.b;
            if (0 <= j3 && j3 < 120001) {
                return true;
            }
        }
        return false;
    }
}
