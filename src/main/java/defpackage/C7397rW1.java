package defpackage;

/* JADX INFO: renamed from: rW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7397rW1 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final C4513gj1 f;
    public final String g;

    public C7397rW1(int i, C4513gj1 c4513gj1, String str, String str2, String str3, String str4, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = c4513gj1;
        this.g = str4;
    }

    public static C7397rW1 a(C7397rW1 c7397rW1, String str, String str2, int i) {
        int i2 = c7397rW1.a;
        if ((i & 2) != 0) {
            str = c7397rW1.b;
        }
        String str3 = str;
        String str4 = c7397rW1.c;
        String str5 = c7397rW1.d;
        boolean z = c7397rW1.e;
        C4513gj1 c4513gj1 = c7397rW1.f;
        if ((i & 64) != 0) {
            str2 = c7397rW1.g;
        }
        c7397rW1.getClass();
        return new C7397rW1(i2, c4513gj1, str3, str4, str5, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7397rW1)) {
            return false;
        }
        C7397rW1 c7397rW1 = (C7397rW1) obj;
        return this.a == c7397rW1.a && AbstractC2894ag3.b(this.b, c7397rW1.b) && AbstractC2894ag3.b(this.c, c7397rW1.c) && AbstractC2894ag3.b(this.d, c7397rW1.d) && this.e == c7397rW1.e && AbstractC2894ag3.b(this.f, c7397rW1.f) && AbstractC2894ag3.b(this.g, c7397rW1.g);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e);
        C4513gj1 c4513gj1 = this.f;
        int iHashCode = (i + (c4513gj1 == null ? 0 : c4513gj1.hashCode())) * 31;
        String str = this.g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomMove(seq=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", moveJson=");
        sb.append(this.c);
        sb.append(", hash=");
        sb.append(this.d);
        sb.append(", byMaya=");
        sb.append(this.e);
        sb.append(", end=");
        sb.append(this.f);
        sb.append(", turn=");
        return NK.h(sb, this.g, ")");
    }
}
