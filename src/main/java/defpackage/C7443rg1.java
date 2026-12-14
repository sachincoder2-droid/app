package defpackage;

/* JADX INFO: renamed from: rg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7443rg1 {
    public final int a;
    public final int b;
    public final String c;
    public final Boolean d;

    public C7443rg1(int i, int i2, String str, Boolean bool) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7443rg1)) {
            return false;
        }
        C7443rg1 c7443rg1 = (C7443rg1) obj;
        return this.a == c7443rg1.a && this.b == c7443rg1.b && AbstractC2894ag3.b(this.c, c7443rg1.c) && AbstractC2894ag3.b(this.d, c7443rg1.d);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iQ + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.d;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Rec(source=" + this.a + ", session=" + this.b + ", ours=" + this.c + ", silenced=" + this.d + ")";
    }
}
