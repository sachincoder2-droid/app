package defpackage;

/* JADX INFO: renamed from: Bb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0111Bb0 {
    public final boolean a;
    public final String b;
    public final String c;

    public C0111Bb0(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0111Bb0)) {
            return false;
        }
        C0111Bb0 c0111Bb0 = (C0111Bb0) obj;
        return this.a == c0111Bb0.a && AbstractC2894ag3.b(this.b, c0111Bb0.b) && AbstractC2894ag3.b(this.c, c0111Bb0.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(success=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
