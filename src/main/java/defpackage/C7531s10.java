package defpackage;

/* JADX INFO: renamed from: s10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7531s10 {
    public final String a;
    public final String b;
    public final EnumC5192jH c;

    public C7531s10(String str, String str2, EnumC5192jH enumC5192jH) {
        this.a = str;
        this.b = str2;
        this.c = enumC5192jH;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7531s10)) {
            return false;
        }
        C7531s10 c7531s10 = (C7531s10) obj;
        return AbstractC2894ag3.b(this.a, c7531s10.a) && AbstractC2894ag3.b(this.b, c7531s10.b) && this.c == c7531s10.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Reading(kind=" + this.a + ", sentence=" + this.b + ", family=" + this.c + ")";
    }
}
