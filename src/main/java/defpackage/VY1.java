package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VY1 extends AbstractC5843lh3 {
    public final long a;
    public final String b;
    public final String c;

    public VY1(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VY1)) {
            return false;
        }
        VY1 vy1 = (VY1) obj;
        return this.a == vy1.a && AbstractC2894ag3.b(this.b, vy1.b) && AbstractC2894ag3.b(this.c, vy1.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("At(triggerAt=");
        sb.append(this.a);
        sb.append(", creator=");
        sb.append(this.b);
        sb.append(", creatorLabel=");
        return NK.h(sb, this.c, ")");
    }
}
