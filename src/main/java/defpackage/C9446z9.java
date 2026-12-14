package defpackage;

/* JADX INFO: renamed from: z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9446z9 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C9274yW2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9446z9(C9274yW2 c9274yW2, int i) {
        super(0);
        this.P = i;
        this.Q = c9274yW2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object objB;
        switch (this.P) {
            case 0:
                return this.Q.f();
            case 1:
                C9274yW2 c9274yW2 = this.Q;
                return new C5911ly1(c9274yW2.f(), c9274yW2.m());
            case 2:
                C9274yW2 c9274yW3 = this.Q;
                Object value = ((C9126xy1) c9274yW3.l).getValue();
                if (value != null) {
                    return value;
                }
                float fH = ((C8054ty1) c9274yW3.j).h();
                boolean zIsNaN = Float.isNaN(fH);
                C9126xy1 c9126xy1 = (C9126xy1) c9274yW3.g;
                if (zIsNaN) {
                    return c9126xy1.getValue();
                }
                Object value2 = c9126xy1.getValue();
                IU0 iu0F = c9274yW3.f();
                float fD = iu0F.d(value2);
                if (fD != fH && !Float.isNaN(fD) && (fD >= fH ? (objB = iu0F.b(fH, false)) != null : (objB = iu0F.b(fH, true)) != null)) {
                    value2 = objB;
                }
                return value2;
            case 3:
                C9274yW2 c9274yW4 = this.Q;
                float fD2 = c9274yW4.f().d(((C9126xy1) c9274yW4.g).getValue());
                float fD3 = c9274yW4.f().d(((RY) c9274yW4.i).getValue()) - fD2;
                float fAbs = Math.abs(fD3);
                float f = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    float fS = (c9274yW4.s() - fD2) / fD3;
                    if (fS < 1.0E-6f) {
                        f = 0.0f;
                    } else if (fS <= 0.999999f) {
                        f = fS;
                    }
                }
                return Float.valueOf(f);
            default:
                C9274yW2 c9274yW5 = this.Q;
                Object value3 = ((C9126xy1) c9274yW5.l).getValue();
                if (value3 != null) {
                    return value3;
                }
                float fH2 = ((C8054ty1) c9274yW5.j).h();
                boolean zIsNaN2 = Float.isNaN(fH2);
                C9126xy1 c9126xy2 = (C9126xy1) c9274yW5.g;
                return !zIsNaN2 ? c9274yW5.c(fH2, 0.0f, c9126xy2.getValue()) : c9126xy2.getValue();
        }
    }
}
