package defpackage;

/* JADX INFO: renamed from: f00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4045f00 {
    public final C1630Pr0 a;
    public final String b;
    public final int c;
    public final boolean d;

    public C4045f00(C1630Pr0 c1630Pr0, String str, int i, boolean z) {
        this.a = c1630Pr0;
        this.b = str;
        this.c = i;
        this.d = z;
    }

    public static C4045f00 a(C4045f00 c4045f00, boolean z) {
        return new C4045f00(c4045f00.a, c4045f00.b, c4045f00.c, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4045f00)) {
            return false;
        }
        C4045f00 c4045f00 = (C4045f00) obj;
        return AbstractC2894ag3.b(this.a, c4045f00.a) && AbstractC2894ag3.b(this.b, c4045f00.b) && this.c == c4045f00.c && this.d == c4045f00.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        return "DiscoveredDevice(info=" + this.a + ", ip=" + this.b + ", port=" + this.c + ", saved=" + this.d + ")";
    }
}
