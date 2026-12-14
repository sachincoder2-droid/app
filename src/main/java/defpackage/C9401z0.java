package defpackage;

/* JADX INFO: renamed from: z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9401z0 {
    public static final C9401z0 d = new C9401z0(EnumC1798Rh0.O, "", false);
    public final EnumC1798Rh0 a;
    public final String b;
    public final boolean c;

    public C9401z0(EnumC1798Rh0 enumC1798Rh0, String str, boolean z) {
        this.a = enumC1798Rh0;
        this.b = str;
        this.c = z;
    }

    public final EnumC1798Rh0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9401z0)) {
            return false;
        }
        C9401z0 c9401z0 = (C9401z0) obj;
        return this.a == c9401z0.a && AbstractC2894ag3.b(this.b, c9401z0.b) && this.c == c9401z0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessBlockNotice(kind=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", licensedWhenRaised=");
        return PU1.e(sb, this.c, ")");
    }
}
