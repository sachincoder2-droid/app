package defpackage;

/* JADX INFO: renamed from: gM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4412gM1 {
    public final EnumC4144fM1 a;
    public final long b;
    public final long c;

    public C4412gM1(EnumC4144fM1 enumC4144fM1, long j, long j2) {
        this.a = enumC4144fM1;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4412gM1)) {
            return false;
        }
        C4412gM1 c4412gM1 = (C4412gM1) obj;
        return this.a == c4412gM1.a && this.b == c4412gM1.b && this.c == c4412gM1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(phase=");
        sb.append(this.a);
        sb.append(", askedAt=");
        sb.append(this.b);
        sb.append(", changedAt=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
