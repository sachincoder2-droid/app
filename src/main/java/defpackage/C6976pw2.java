package defpackage;

/* JADX INFO: renamed from: pw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6976pw2 {
    public final int a;
    public final int b;
    public final C7244qw2 c;

    public C6976pw2(int i, int i2, C7244qw2 c7244qw2) {
        this.a = i;
        this.b = i2;
        this.c = c7244qw2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6976pw2)) {
            return false;
        }
        C6976pw2 c6976pw2 = (C6976pw2) obj;
        return this.a == c6976pw2.a && this.b == c6976pw2.b && AbstractC2894ag3.b(this.c, c6976pw2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Span(start=" + this.a + ", end=" + this.b + ", style=" + this.c + ")";
    }
}
