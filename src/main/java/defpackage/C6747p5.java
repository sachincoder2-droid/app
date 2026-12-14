package defpackage;

/* JADX INFO: renamed from: p5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6747p5 {
    public final String a;
    public final long b;

    public C6747p5(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6747p5)) {
            return false;
        }
        C6747p5 c6747p5 = (C6747p5) obj;
        return AbstractC2894ag3.b(this.a, c6747p5.a) && this.b == c6747p5.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(text=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
