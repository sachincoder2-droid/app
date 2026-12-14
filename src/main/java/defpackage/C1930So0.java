package defpackage;

/* JADX INFO: renamed from: So0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1930So0 {
    public final float a;
    public final float b;

    public C1930So0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1930So0)) {
            return false;
        }
        C1930So0 c1930So0 = (C1930So0) obj;
        return Float.compare(this.a, c1930So0.a) == 0 && Float.compare(this.b, c1930So0.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Slam(scale=" + this.a + ", alpha=" + this.b + ")";
    }
}
