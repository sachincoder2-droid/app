package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TW2 extends Og3 {
    public final long b;
    public final String c;

    public TW2(long j, String str) {
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TW2)) {
            return false;
        }
        TW2 tw2 = (TW2) obj;
        return this.b == tw2.b && AbstractC2894ag3.b(this.c, tw2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Merge(targetId=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
