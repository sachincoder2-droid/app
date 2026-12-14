package defpackage;

/* JADX INFO: renamed from: Xo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2452Xo2 extends U63 {
    public final EnumC0893Io2 c;
    public final String d;
    public final String e;
    public final EnumC2433Xk f;

    public C2452Xo2(EnumC0893Io2 enumC0893Io2, String str, String str2, EnumC2433Xk enumC2433Xk) {
        this.c = enumC0893Io2;
        this.d = str;
        this.e = str2;
        this.f = enumC2433Xk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2452Xo2)) {
            return false;
        }
        C2452Xo2 c2452Xo2 = (C2452Xo2) obj;
        return this.c == c2452Xo2.c && AbstractC2894ag3.b(this.d, c2452Xo2.d) && AbstractC2894ag3.b(this.e, c2452Xo2.e) && this.f == c2452Xo2.f;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(this.c.hashCode() * 31, this.d, 31), this.e, 31);
        EnumC2433Xk enumC2433Xk = this.f;
        return iD + (enumC2433Xk == null ? 0 : enumC2433Xk.hashCode());
    }

    public final String toString() {
        return "Hold(why=" + this.c + ", line=" + this.d + ", sign=" + this.e + ", asked=" + this.f + ")";
    }
}
