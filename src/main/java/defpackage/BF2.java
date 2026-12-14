package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BF2 {
    public long a;
    public boolean b;

    public final boolean a(long j, boolean z) {
        long j2 = this.a;
        if (j2 == -2305843009213693952L) {
            return false;
        }
        if (!this.b && !z && j < j2) {
            return false;
        }
        this.a = -2305843009213693952L;
        this.b = false;
        return true;
    }
}
