package defpackage;

/* JADX INFO: renamed from: nC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6245nC0 {
    public final float a;
    public final String b;
    public final String c;
    public final String d;

    public C6245nC0(float f, String str, String str2, String str3) {
        this.a = f;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6245nC0)) {
            return false;
        }
        C6245nC0 c6245nC0 = (C6245nC0) obj;
        return Float.compare(this.a, c6245nC0.a) == 0 && AbstractC2894ag3.b(this.b, c6245nC0.b) && AbstractC2894ag3.b(this.c, c6245nC0.c) && AbstractC2894ag3.b(this.d, c6245nC0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(score=");
        sb.append(this.a);
        sb.append(", category=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", utterance=");
        return NK.h(sb, this.d, ")");
    }
}
