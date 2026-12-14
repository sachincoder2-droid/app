package defpackage;

/* JADX INFO: renamed from: ei0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3971ei0 {
    public final String a;
    public final String b;
    public final EnumC8689wK1 c;
    public final long d;

    public C3971ei0(String str, String str2, EnumC8689wK1 enumC8689wK1, long j) {
        this.a = str;
        this.b = str2;
        this.c = enumC8689wK1;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3971ei0)) {
            return false;
        }
        C3971ei0 c3971ei0 = (C3971ei0) obj;
        return AbstractC2894ag3.b(this.a, c3971ei0.a) && AbstractC2894ag3.b(this.b, c3971ei0.b) && this.c == c3971ei0.c && this.d == c3971ei0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Friend(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", lastSeenMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }

    public /* synthetic */ C3971ei0(String str, String str2) {
        this(str, str2, EnumC8689wK1.UNKNOWN, 0L);
    }
}
