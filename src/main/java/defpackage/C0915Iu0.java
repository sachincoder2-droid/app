package defpackage;

/* JADX INFO: renamed from: Iu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0915Iu0 {
    public final String a;
    public final float b;
    public final int c;
    public final boolean d;
    public final int e;

    public /* synthetic */ C0915Iu0(String str, float f, int i, int i2) {
        this(str, f, (i2 & 4) != 0 ? 0 : i, false, null, 0);
    }

    public static C0915Iu0 a(C0915Iu0 c0915Iu0, String str, boolean z, AbstractC8363v63 abstractC8363v63, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = c0915Iu0.a;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            z = c0915Iu0.d;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            abstractC8363v63 = null;
            c0915Iu0.getClass();
        }
        AbstractC8363v63 abstractC8363v64 = abstractC8363v63;
        if ((i2 & 32) != 0) {
            i = c0915Iu0.e;
        }
        return new C0915Iu0(str2, c0915Iu0.b, c0915Iu0.c, z2, abstractC8363v64, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0915Iu0)) {
            return false;
        }
        C0915Iu0 c0915Iu0 = (C0915Iu0) obj;
        if (!AbstractC2894ag3.b(this.a, c0915Iu0.a) || Float.compare(this.b, c0915Iu0.b) != 0 || this.c != c0915Iu0.c || this.d != c0915Iu0.d) {
            return false;
        }
        c0915Iu0.getClass();
        return AbstractC2894ag3.b(null, null) && this.e == c0915Iu0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((AbstractC7055qD2.i(AbstractC0707Gu0.q(this.c, AbstractC1258Mc0.g(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d) + 0) * 31);
    }

    public final String toString() {
        return "Decoded(text=" + this.a + ", conf=" + this.b + ", respelled=" + this.c + ", bangla=" + this.d + ", detail=" + ((Object) null) + ", repaired=" + this.e + ")";
    }

    public C0915Iu0(String str, float f, int i, boolean z, AbstractC8363v63 abstractC8363v63, int i2) {
        this.a = str;
        this.b = f;
        this.c = i;
        this.d = z;
        this.e = i2;
    }
}
