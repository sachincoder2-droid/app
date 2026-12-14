package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G52 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C2505Yc P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G52(C2505Yc c2505Yc, boolean z, long j, float f) {
        super(1);
        this.P = c2505Yc;
        this.Q = z;
        this.R = j;
        this.S = f;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        JI0 ji0 = (JI0) obj;
        ji0.b();
        float fFloatValue = ((Number) this.P.d()).floatValue();
        if (fFloatValue > 0.0f && this.Q) {
            long jB = C8427vM.b(fFloatValue * 0.24f, this.R);
            float f = this.S;
            InterfaceC2990b30.d0(ji0, jB, 0L, 0L, AbstractC6923pj1.a(f, f), null, 246);
        }
        return UG2.a;
    }
}
