package defpackage;

/* JADX INFO: renamed from: f01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4046f01 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4964iQ1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ C5398k30 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4046f01(C4964iQ1 c4964iQ1, float f, WU wu, C5398k30 c5398k30) {
        super(2);
        this.P = c4964iQ1;
        this.Q = f;
        this.R = wu;
        this.S = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        C4964iQ1 c4964iQ1 = this.P;
        float f = c4964iQ1.O + fFloatValue;
        c4964iQ1.O = f;
        if (f > this.Q) {
            c9489zJ1.a();
            c4964iQ1.O = Float.NEGATIVE_INFINITY;
            AbstractC5030if3.f(this.R, null, 0, new C3778e01(this.S, null), 3);
        }
        return UG2.a;
    }
}
