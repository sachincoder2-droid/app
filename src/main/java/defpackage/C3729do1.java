package defpackage;

/* JADX INFO: renamed from: do1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3729do1 {
    public final String a;
    public final int b;

    public C3729do1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3729do1)) {
            return false;
        }
        C3729do1 c3729do1 = (C3729do1) obj;
        return AbstractC2894ag3.b(this.a, c3729do1.a) && this.b == c3729do1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(text=");
        sb.append(this.a);
        sb.append(", words=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
