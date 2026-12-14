package defpackage;

/* JADX INFO: renamed from: ne0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6361ne0 {
    public final float a;
    public final float b;

    public C6361ne0(float f, GY gy) {
        this.a = f;
        float fA = gy.a();
        float f2 = AbstractC6629oe0.a;
        this.b = fA * 386.0878f * 160.0f * 0.84f;
    }

    public final C6093me0 a(float f) {
        double dB = b(f);
        double d = AbstractC6629oe0.a;
        double d2 = d - 1.0d;
        return new C6093me0(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.a * this.b))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = AbstractC4739hb.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.a * this.b)));
    }
}
