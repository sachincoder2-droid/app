package defpackage;

/* JADX INFO: renamed from: uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8264uk {
    public final long a;
    public final int b;
    public final int c;

    public C8264uk(long j, int i, int i2) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8264uk)) {
            return false;
        }
        C8264uk c8264uk = (C8264uk) obj;
        return this.a == c8264uk.a && this.b == c8264uk.b && this.c == c8264uk.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Counters(lastReplyAt=");
        sb.append(this.a);
        sb.append(", repliesToThisChatToday=");
        sb.append(this.b);
        sb.append(", repliesTodayTotal=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
