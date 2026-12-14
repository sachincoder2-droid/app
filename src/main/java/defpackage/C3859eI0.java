package defpackage;

/* JADX INFO: renamed from: eI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3859eI0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final long e;

    public C3859eI0(String str, String str2, boolean z, String str3, long j) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3859eI0)) {
            return false;
        }
        C3859eI0 c3859eI0 = (C3859eI0) obj;
        return AbstractC2894ag3.b(this.a, c3859eI0.a) && AbstractC2894ag3.b(this.b, c3859eI0.b) && this.c == c3859eI0.c && AbstractC2894ag3.b(this.d, c3859eI0.d) && this.e == c3859eI0.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(tool=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", ok=");
        sb.append(this.c);
        sb.append(", message=");
        sb.append(this.d);
        sb.append(", sentAt=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
