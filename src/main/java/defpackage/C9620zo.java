package defpackage;

/* JADX INFO: renamed from: zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9620zo {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final String e;

    public C9620zo(int i, int i2, int i3, long j, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9620zo)) {
            return false;
        }
        C9620zo c9620zo = (C9620zo) obj;
        return this.a == c9620zo.a && this.b == c9620zo.b && this.c == c9620zo.c && this.d == c9620zo.d && AbstractC2894ag3.b(this.e, c9620zo.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + PU1.b(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Summary(memories=");
        sb.append(this.a);
        sb.append(", conversations=");
        sb.append(this.b);
        sb.append(", favorites=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", appVersion=");
        return NK.h(sb, this.e, ")");
    }
}
