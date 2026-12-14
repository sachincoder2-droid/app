package defpackage;

/* JADX INFO: renamed from: xH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8945xH1 extends AbstractC3944ec3 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;

    public C8945xH1(String str, String str2, boolean z, long j) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8945xH1)) {
            return false;
        }
        C8945xH1 c8945xH1 = (C8945xH1) obj;
        return AbstractC2894ag3.b(this.a, c8945xH1.a) && AbstractC2894ag3.b(this.b, c8945xH1.b) && this.c == c8945xH1.c && this.d == c8945xH1.d;
    }

    public final int hashCode() {
        String str = this.a;
        return Long.hashCode(this.d) + AbstractC7055qD2.i(AbstractC9355yo2.d((str == null ? 0 : str.hashCode()) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomAway(room=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", away=");
        sb.append(this.c);
        sb.append(", claimableAtMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
