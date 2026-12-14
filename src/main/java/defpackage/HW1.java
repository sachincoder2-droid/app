package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HW1 {
    public final String a;
    public final int b;
    public final boolean c;

    public HW1(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HW1)) {
            return false;
        }
        HW1 hw1 = (HW1) obj;
        return AbstractC2894ag3.b(this.a, hw1.a) && this.b == hw1.b && this.c == hw1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Told(text=");
        sb.append(this.a);
        sb.append(", moves=");
        sb.append(this.b);
        sb.append(", note=");
        return PU1.e(sb, this.c, ")");
    }
}
