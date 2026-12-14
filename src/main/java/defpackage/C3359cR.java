package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: cR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3359cR extends C3627dR {
    public final C4448gV1 e;
    public final C4448gV1 f;
    public final float[] g;

    public C3359cR(C4448gV1 c4448gV1, C4448gV1 c4448gV2, int i) {
        float[] fArrL;
        super(c4448gV2, c4448gV1, c4448gV2, null);
        this.e = c4448gV1;
        this.f = c4448gV2;
        C7926tU2 c7926tU2 = c4448gV2.d;
        C7926tU2 c7926tU3 = c4448gV1.d;
        boolean zD = Rh3.d(c7926tU3, c7926tU2);
        float[] fArrL2 = c4448gV1.i;
        float[] fArr = c4448gV2.j;
        if (zD) {
            fArrL = Rh3.l(fArr, fArrL2);
        } else {
            float[] fArrA = c7926tU3.a();
            C7926tU2 c7926tU4 = c4448gV2.d;
            float[] fArrA2 = c7926tU4.a();
            C7926tU2 c7926tU5 = AbstractC4321g13.b;
            boolean zD2 = Rh3.d(c7926tU3, c7926tU5);
            float[] fArr2 = AbstractC4321g13.e;
            float[] fArr3 = (float[]) LW1.S.P;
            fArrL2 = zD2 ? fArrL2 : Rh3.l(Rh3.b(fArr3, fArrA, Arrays.copyOf(fArr2, 3)), fArrL2);
            fArrL = Rh3.l(Rh3.d(c7926tU4, c7926tU5) ? fArr : Rh3.k(Rh3.l(Rh3.b(fArr3, fArrA2, Arrays.copyOf(fArr2, 3)), c4448gV2.i)), i == 3 ? Rh3.m(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrL2) : fArrL2);
        }
        this.g = fArrL;
    }

    @Override // defpackage.C3627dR
    public final long a(long j) {
        float fH = C8427vM.h(j);
        float fG = C8427vM.g(j);
        float fE = C8427vM.e(j);
        float fD = C8427vM.d(j);
        C4448gV1 c4448gV1 = this.e;
        float fD2 = (float) c4448gV1.p.d(fH);
        C3377cV1 c3377cV1 = c4448gV1.p;
        float fD3 = (float) c3377cV1.d(fG);
        float fD4 = (float) c3377cV1.d(fE);
        float[] fArr = this.g;
        float f = (fArr[6] * fD4) + (fArr[3] * fD3) + (fArr[0] * fD2);
        float f2 = (fArr[7] * fD4) + (fArr[4] * fD3) + (fArr[1] * fD2);
        float f3 = (fArr[8] * fD4) + (fArr[5] * fD3) + (fArr[2] * fD2);
        C4448gV1 c4448gV2 = this.f;
        float fD5 = (float) c4448gV2.m.d(f);
        double d = f2;
        C3377cV1 c3377cV2 = c4448gV2.m;
        return Qh3.a(fD5, (float) c3377cV2.d(d), (float) c3377cV2.d(f3), fD, c4448gV2);
    }
}
