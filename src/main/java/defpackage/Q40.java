package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Q40 {
    public final String a;
    public final int b;
    public final String c;

    public Q40(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q40)) {
            return false;
        }
        Q40 q40 = (Q40) obj;
        return AbstractC2894ag3.b(this.a, q40.a) && this.b == q40.b && AbstractC2894ag3.b(this.c, q40.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Smtp(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", setupHint=");
        return NK.h(sb, this.c, ")");
    }
}
