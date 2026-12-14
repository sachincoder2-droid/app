package defpackage;

/* JADX INFO: renamed from: dR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3627dR {
    public final CM a;
    public final CM b;
    public final CM c;
    public final float[] d;

    public C3627dR(CM cm, CM cm2, CM cm3, float[] fArr) {
        this.a = cm;
        this.b = cm2;
        this.c = cm3;
        this.d = fArr;
    }

    public long a(long j) {
        float fH = C8427vM.h(j);
        float fG = C8427vM.g(j);
        float fE = C8427vM.e(j);
        float fD = C8427vM.d(j);
        CM cm = this.b;
        long jD = cm.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = cm.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3627dR(CM cm, CM cm2, int i) {
        long j = cm.b;
        long j2 = AbstractC9231yM.a;
        CM cmA = AbstractC9231yM.a(j, j2) ? Rh3.a(cm) : cm;
        CM cmA2 = AbstractC9231yM.a(cm2.b, j2) ? Rh3.a(cm2) : cm2;
        float[] fArr = null;
        if (i == 3) {
            boolean zA = AbstractC9231yM.a(cm.b, j2);
            boolean zA2 = AbstractC9231yM.a(cm2.b, j2);
            if ((!zA || !zA2) && (zA || zA2)) {
                cm = zA ? cm : cm2;
                float[] fArrA = AbstractC4321g13.e;
                C7926tU2 c7926tU2 = ((C4448gV1) cm).d;
                float[] fArrA2 = zA ? c7926tU2.a() : fArrA;
                fArrA = zA2 ? c7926tU2.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(cm2, cmA, cmA2, fArr);
    }
}
