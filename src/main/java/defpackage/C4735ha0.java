package defpackage;

/* JADX INFO: renamed from: ha0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4735ha0 {
    public final String a;
    public final long b;
    public final long c;

    public C4735ha0(long j, long j2, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4735ha0)) {
            return false;
        }
        C4735ha0 c4735ha0 = (C4735ha0) obj;
        return AbstractC2894ag3.b(this.a, c4735ha0.a) && this.b == c4735ha0.b && this.c == c4735ha0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(personId=");
        sb.append(this.a);
        sb.append(", turn=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
