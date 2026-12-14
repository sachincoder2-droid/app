package defpackage;

/* JADX INFO: renamed from: Ro0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1826Ro0 {
    public final float a;
    public final float b;

    public C1826Ro0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1826Ro0)) {
            return false;
        }
        C1826Ro0 c1826Ro0 = (C1826Ro0) obj;
        return Float.compare(this.a, c1826Ro0.a) == 0 && Float.compare(this.b, c1826Ro0.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pulse(grow=" + this.a + ", alpha=" + this.b + ")";
    }
}
