package defpackage;

/* JADX INFO: renamed from: uW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8201uW1 {
    public final String a;
    public final String b;
    public final String c;

    public C8201uW1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8201uW1)) {
            return false;
        }
        C8201uW1 c8201uW1 = (C8201uW1) obj;
        return AbstractC2894ag3.b(this.a, c8201uW1.a) && AbstractC2894ag3.b(this.b, c8201uW1.b) && AbstractC2894ag3.b(this.c, c8201uW1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomPlayer(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", seat=");
        return NK.h(sb, this.c, ")");
    }
}
