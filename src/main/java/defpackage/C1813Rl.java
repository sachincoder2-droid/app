package defpackage;

/* JADX INFO: renamed from: Rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1813Rl {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C1813Rl(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1813Rl)) {
            return false;
        }
        C1813Rl c1813Rl = (C1813Rl) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(c1813Rl.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(c1813Rl.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(c1813Rl.c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(c1813Rl.d);
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003) ^ Float.floatToIntBits(this.d);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.a + ", maxZoomRatio=" + this.b + ", minZoomRatio=" + this.c + ", linearZoom=" + this.d + "}";
    }
}
