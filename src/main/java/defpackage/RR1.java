package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RR1 extends AbstractC5570kg3 {
    public final String a;
    public final int b;

    public RR1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RR1)) {
            return false;
        }
        RR1 rr1 = (RR1) obj;
        return AbstractC2894ag3.b(this.a, rr1.a) && this.b == rr1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(word=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
