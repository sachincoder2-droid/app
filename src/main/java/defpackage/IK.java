package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IK {
    public final String a;
    public final EnumC8415vJ b;

    public IK(EnumC8415vJ enumC8415vJ, String str) {
        this.a = str;
        this.b = enumC8415vJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IK)) {
            return false;
        }
        IK ik = (IK) obj;
        return AbstractC2894ag3.b(this.a, ik.a) && this.b == ik.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Wrapped(text=" + this.a + ", kind=" + this.b + ")";
    }
}
