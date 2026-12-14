package defpackage;

/* JADX INFO: renamed from: Wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2353Wq extends NS1 {
    public final float b;
    public final float c;
    public final int d = 3;

    public C2353Wq(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2353Wq)) {
            return false;
        }
        C2353Wq c2353Wq = (C2353Wq) obj;
        return this.b == c2353Wq.b && this.c == c2353Wq.c && AbstractC6349nb3.b(this.d, c2353Wq.d) && AbstractC2894ag3.b(null, null);
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC1258Mc0.g(this.c, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.b + ", radiusY=" + this.c + ", edgeTreatment=" + ((Object) AbstractC6349nb3.d(this.d)) + ')';
    }
}
