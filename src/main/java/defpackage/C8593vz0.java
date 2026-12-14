package defpackage;

/* JADX INFO: renamed from: vz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8593vz0 {
    public static final C8593vz0 g = new C8593vz0(false, 0, true, 1, 1, C9516zQ0.Q);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final C9516zQ0 f;

    public C8593vz0(boolean z, int i, boolean z2, int i2, int i3, C9516zQ0 c9516zQ0) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = c9516zQ0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8593vz0)) {
            return false;
        }
        C8593vz0 c8593vz0 = (C8593vz0) obj;
        if (this.a != c8593vz0.a || !C9208yG0.a(this.b, c8593vz0.b) || this.c != c8593vz0.c || !AG0.a(this.d, c8593vz0.d) || !C8325uz0.a(this.e, c8593vz0.e)) {
            return false;
        }
        c8593vz0.getClass();
        return AbstractC2894ag3.b(null, null) && AbstractC2894ag3.b(this.f, c8593vz0.f);
    }

    public final int hashCode() {
        return this.f.O.hashCode() + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) C9208yG0.b(this.b)) + ", autoCorrect=" + this.c + ", keyboardType=" + ((Object) AG0.b(this.d)) + ", imeAction=" + ((Object) C8325uz0.b(this.e)) + ", platformImeOptions=null, hintLocales=" + this.f + ')';
    }
}
