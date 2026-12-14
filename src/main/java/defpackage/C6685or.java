package defpackage;

/* JADX INFO: renamed from: or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6685or {
    public final float a;
    public final AbstractC8032tt b;

    public C6685or(float f, C0453Ei2 c0453Ei2) {
        this.a = f;
        this.b = c0453Ei2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6685or)) {
            return false;
        }
        C6685or c6685or = (C6685or) obj;
        return K10.a(this.a, c6685or.a) && AbstractC2894ag3.b(this.b, c6685or.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) K10.b(this.a)) + ", brush=" + this.b + ')';
    }
}
