package defpackage;

/* JADX INFO: renamed from: ek1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3981ek1 {
    public final /* synthetic */ int a = 0;
    public float b;
    public float c;
    public float d;
    public float e;

    public /* synthetic */ C3981ek1() {
    }

    public float a() {
        return this.e;
    }

    public float b() {
        return this.c;
    }

    public float c() {
        return this.d;
    }

    public float d() {
        return this.b;
    }

    public void e(float f, float f2, float f3, float f4) {
        this.b = Math.max(f, this.b);
        this.c = Math.max(f2, this.c);
        this.d = Math.min(f3, this.d);
        this.e = Math.min(f4, this.e);
    }

    public boolean f() {
        return this.b >= this.d || this.c >= this.e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public void g() {
        float f = 1.0f;
        float f2 = this.c;
        float f3 = this.d;
        if (1.0f > f2 || 1.0f < f3) {
            throw new IllegalArgumentException("Requested zoomRatio 1.0 is not within valid range [" + f3 + " , " + f2 + "]");
        }
        this.b = 1.0f;
        if (f2 == f3) {
            f = 0.0f;
        } else if (1.0f != f2) {
            if (1.0f == f3) {
                f = 0.0f;
            } else {
                float f4 = 1.0f / f3;
                f = (1.0f - f4) / ((1.0f / f2) - f4);
            }
        }
        this.e = f;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "MutableRect(" + Ca3.d(this.b) + ", " + Ca3.d(this.c) + ", " + Ca3.d(this.d) + ", " + Ca3.d(this.e) + ')';
            default:
                return super.toString();
        }
    }

    public C3981ek1(float f, float f2) {
        this.c = f;
        this.d = f2;
    }
}
