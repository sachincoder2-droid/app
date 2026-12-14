package defpackage;

/* JADX INFO: renamed from: kc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5547kc0 {
    public final String a;
    public final long b;

    public C5547kc0(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5547kc0)) {
            return false;
        }
        C5547kc0 c5547kc0 = (C5547kc0) obj;
        return AbstractC2894ag3.b(this.a, c5547kc0.a) && this.b == c5547kc0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fact(text=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
