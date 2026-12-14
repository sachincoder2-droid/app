package defpackage;

/* JADX INFO: renamed from: Jx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1033Jx2 {
    public final boolean a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Boolean e;
    public final boolean f;

    public /* synthetic */ C1033Jx2() {
        this(false, "", "", null, null, false);
    }

    public final boolean a() {
        return AbstractC8011tn2.u(this.b, "googleplay", true) || AbstractC2894ag3.b(this.c, "com.android.vending");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1033Jx2)) {
            return false;
        }
        C1033Jx2 c1033Jx2 = (C1033Jx2) obj;
        return this.a == c1033Jx2.a && AbstractC2894ag3.b(this.b, c1033Jx2.b) && AbstractC2894ag3.b(this.c, c1033Jx2.c) && AbstractC2894ag3.b(this.d, c1033Jx2.d) && AbstractC2894ag3.b(this.e, c1033Jx2.e) && this.f == c1033Jx2.f;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        Boolean bool = this.d;
        int iHashCode = (iD + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Facts(installed=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", installer=");
        sb.append(this.c);
        sb.append(", permissionDefined=");
        sb.append(this.d);
        sb.append(", serviceDeclared=");
        sb.append(this.e);
        sb.append(", granted=");
        return PU1.e(sb, this.f, ")");
    }

    public C1033Jx2(boolean z, String str, String str2, Boolean bool, Boolean bool2, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = bool;
        this.e = bool2;
        this.f = z2;
    }
}
