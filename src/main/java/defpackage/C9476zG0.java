package defpackage;

/* JADX INFO: renamed from: zG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9476zG0 {
    public static final C9476zG0 g = new C9476zG0(0, null, 0, 0, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;
    public final Boolean e;
    public final C9516zQ0 f;

    public C9476zG0(int i, Boolean bool, int i2, int i3, int i4) {
        i = (i4 & 1) != 0 ? -1 : i;
        bool = (i4 & 2) != 0 ? null : bool;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
        this.e = null;
        this.f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9476zG0)) {
            return false;
        }
        C9476zG0 c9476zG0 = (C9476zG0) obj;
        if (!C9208yG0.a(this.a, c9476zG0.a) || !AbstractC2894ag3.b(this.b, c9476zG0.b) || !AG0.a(this.c, c9476zG0.c) || !C8325uz0.a(this.d, c9476zG0.d)) {
            return false;
        }
        c9476zG0.getClass();
        return AbstractC2894ag3.b(null, null) && AbstractC2894ag3.b(this.e, c9476zG0.e) && AbstractC2894ag3.b(this.f, c9476zG0.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.e;
        int iHashCode2 = (iQ + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        C9516zQ0 c9516zQ0 = this.f;
        return iHashCode2 + (c9516zQ0 != null ? c9516zQ0.O.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C9208yG0.b(this.a)) + ", autoCorrectEnabled=" + this.b + ", keyboardType=" + ((Object) AG0.b(this.c)) + ", imeAction=" + ((Object) C8325uz0.b(this.d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.e + ", hintLocales=" + this.f + ')';
    }
}
