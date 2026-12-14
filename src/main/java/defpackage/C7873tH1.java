package defpackage;

/* JADX INFO: renamed from: tH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7873tH1 extends AbstractC3944ec3 {
    public final String a;
    public final EnumC8689wK1 b;
    public final long c;

    public C7873tH1(String str, EnumC8689wK1 enumC8689wK1, long j) {
        this.a = str;
        this.b = enumC8689wK1;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7873tH1)) {
            return false;
        }
        C7873tH1 c7873tH1 = (C7873tH1) obj;
        return AbstractC2894ag3.b(this.a, c7873tH1.a) && this.b == c7873tH1.b && this.c == c7873tH1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresenceChanged(id=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", lastSeenMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
