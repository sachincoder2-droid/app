package defpackage;

/* JADX INFO: renamed from: Os, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1529Os implements InterfaceC1425Ns {
    public final RF2 b = Ea3.h(125, 0, new CV(0.25f, 0.1f, 0.25f, 1.0f), 2);

    @Override // defpackage.InterfaceC1425Ns
    public final float a(float f, float f2, float f3) {
        float fAbs = Math.abs((f2 + f) - f);
        float f4 = (0.3f * f3) - (0.0f * fAbs);
        float f5 = f3 - f4;
        if ((fAbs <= f3) && f5 < fAbs) {
            f4 = f3 - fAbs;
        }
        return f - f4;
    }

    @Override // defpackage.InterfaceC1425Ns
    public final InterfaceC9302yd b() {
        return this.b;
    }
}
