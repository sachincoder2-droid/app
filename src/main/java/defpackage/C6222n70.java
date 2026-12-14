package defpackage;

/* JADX INFO: renamed from: n70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6222n70 {
    public final /* synthetic */ int a;
    public final long b;
    public long c;

    public C6222n70(long j, long j2) {
        this.a = 1;
        this.b = j;
        this.c = j2;
    }

    public boolean a(long j) {
        long j2 = this.c;
        if (j2 != Long.MIN_VALUE && j - j2 < this.b) {
            return false;
        }
        this.c = j;
        return true;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b + "/" + this.c;
            default:
                return super.toString();
        }
    }

    public C6222n70(long j) {
        this.a = 2;
        this.b = j;
        this.c = Long.MIN_VALUE;
    }

    public C6222n70(int i, long j, long j2) {
        this.a = 0;
        this.b = j;
        this.c = j2;
    }
}
