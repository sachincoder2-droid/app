package defpackage;

/* JADX INFO: renamed from: ko1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5603ko1 extends AbstractC5871lo1 {
    public final String a;
    public final int b;
    public final boolean c;

    public C5603ko1(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5603ko1)) {
            return false;
        }
        C5603ko1 c5603ko1 = (C5603ko1) obj;
        return AbstractC2894ag3.b(this.a, c5603ko1.a) && this.b == c5603ko1.b && this.c == c5603ko1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(app=");
        sb.append(this.a);
        sb.append(", chars=");
        sb.append(this.b);
        sb.append(", watched=");
        return PU1.e(sb, this.c, ")");
    }
}
