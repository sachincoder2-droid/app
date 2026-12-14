package defpackage;

/* JADX INFO: renamed from: lc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5815lc0 {
    public final String a;
    public final int b;
    public final boolean c;

    public C5815lc0(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5815lc0)) {
            return false;
        }
        C5815lc0 c5815lc0 = (C5815lc0) obj;
        return AbstractC2894ag3.b(this.a, c5815lc0.a) && this.b == c5815lc0.b && this.c == c5815lc0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HistoryPick(title=");
        sb.append(this.a);
        sb.append(", plays=");
        sb.append(this.b);
        sb.append(", mostPlayed=");
        return PU1.e(sb, this.c, ")");
    }
}
