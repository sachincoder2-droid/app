package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EU2 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public EU2(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EU2)) {
            return false;
        }
        EU2 eu2 = (EU2) obj;
        return this.a == eu2.a && this.b == eu2.b && this.c == eu2.c && AbstractC2894ag3.b(this.d, eu2.d);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        String str = this.d;
        return iQ + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(attempted=");
        sb.append(this.a);
        sb.append(", written=");
        sb.append(this.b);
        sb.append(", consumed=");
        sb.append(this.c);
        sb.append(", skippedReason=");
        return NK.h(sb, this.d, ")");
    }
}
