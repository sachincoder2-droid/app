package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FX implements T02 {
    public final /* synthetic */ GX a;

    public FX(GX gx) {
        this.a = gx;
    }

    @Override // defpackage.T02
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        GX gx = this.a;
        float fFloatValue = ((Number) gx.a.k(Float.valueOf(f))).floatValue();
        gx.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        gx.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
