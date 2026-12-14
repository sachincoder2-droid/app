package defpackage;

/* JADX INFO: renamed from: gy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4574gy2 {
    public final int a;
    public final String b;
    public final boolean c;

    public C4574gy2(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4574gy2)) {
            return false;
        }
        C4574gy2 c4574gy2 = (C4574gy2) obj;
        return this.a == c4574gy2.a && AbstractC2894ag3.b(this.b, c4574gy2.b) && this.c == c4574gy2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Port(number=");
        sb.append(this.a);
        sb.append(", host=");
        sb.append(this.b);
        sb.append(", assumed=");
        return PU1.e(sb, this.c, ")");
    }
}
