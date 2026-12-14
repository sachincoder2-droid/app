package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PR0 extends AbstractC1386Ni0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int W;
    public final /* synthetic */ float X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PR0(float f, int i) {
        super(2, PU0.class, "at", "invoke$at(IFFF)J", 0);
        this.W = i;
        this.X = f;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        int i = 0;
        float f = fFloatValue;
        float f2 = fFloatValue2;
        while (i < this.W) {
            float f3 = 15.0f - f;
            i++;
            f = f2;
            f2 = f3;
        }
        float f4 = this.X;
        return new C1935Sp1(R73.a(f2 * f4, f * f4));
    }
}
