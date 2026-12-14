package defpackage;

/* JADX INFO: renamed from: hT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4707hT0 {
    public final C8720wS0 a;
    public final int b;
    public final String c;
    public final boolean d;

    public C4707hT0(C8720wS0 c8720wS0, int i, String str, boolean z) {
        this.a = c8720wS0;
        this.b = i;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4707hT0)) {
            return false;
        }
        C4707hT0 c4707hT0 = (C4707hT0) obj;
        return AbstractC2894ag3.b(this.a, c4707hT0.a) && this.b == c4707hT0.b && AbstractC2894ag3.b(this.c, c4707hT0.c) && this.d == c4707hT0.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "LudoRoomPlayed(played=" + this.a + ", seq=" + this.b + ", seat=" + this.c + ", byMaya=" + this.d + ")";
    }
}
