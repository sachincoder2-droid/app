package defpackage;

/* JADX INFO: renamed from: cS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3365cS1 extends AbstractC5506kS1 {
    public final long a;
    public final int b;
    public final int c;
    public final String d;

    public C3365cS1(int i, int i2, long j, String str) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3365cS1)) {
            return false;
        }
        C3365cS1 c3365cS1 = (C3365cS1) obj;
        return this.a == c3365cS1.a && this.b == c3365cS1.b && this.c == c3365cS1.c && AbstractC2894ag3.b(this.d, c3365cS1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LimitWeekly(resetsAtMs=");
        sb.append(this.a);
        sb.append(", used=");
        sb.append(this.b);
        sb.append(", limit=");
        sb.append(this.c);
        sb.append(", moreUrl=");
        return NK.h(sb, this.d, ")");
    }
}
