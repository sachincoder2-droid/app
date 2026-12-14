package defpackage;

/* JADX INFO: renamed from: sI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7609sI1 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public C7609sI1(int i, int i2, int i3, int i4, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7609sI1)) {
            return false;
        }
        C7609sI1 c7609sI1 = (C7609sI1) obj;
        return AbstractC2894ag3.b(this.a, c7609sI1.a) && this.b == c7609sI1.b && this.c == c7609sI1.c && this.d == c7609sI1.d && this.e == c7609sI1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Button(label=");
        sb.append(this.a);
        sb.append(", left=");
        sb.append(this.b);
        sb.append(", top=");
        sb.append(this.c);
        sb.append(", right=");
        sb.append(this.d);
        sb.append(", bottom=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
