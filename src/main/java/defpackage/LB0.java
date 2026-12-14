package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LB0 extends OB0 {
    public final boolean a;
    public final boolean b;

    public LB0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LB0)) {
            return false;
        }
        LB0 lb0 = (LB0) obj;
        return this.a == lb0.a && this.b == lb0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pressed(downloading=" + this.a + ", storeSaysOpen=" + this.b + ")";
    }
}
