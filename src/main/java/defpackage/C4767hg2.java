package defpackage;

/* JADX INFO: renamed from: hg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4767hg2 {
    public final int a;
    public final int b;

    public C4767hg2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4767hg2)) {
            return false;
        }
        C4767hg2 c4767hg2 = (C4767hg2) obj;
        return this.a == c4767hg2.a && this.b == c4767hg2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnakesStats(played=");
        sb.append(this.a);
        sb.append(", won=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
