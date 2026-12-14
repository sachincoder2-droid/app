package defpackage;

/* JADX INFO: renamed from: eM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3876eM1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ C7875tI Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3876eM1(float f, C7875tI c7875tI, int i) {
        super(1);
        this.P = f;
        this.Q = c7875tI;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Float fValueOf = Float.valueOf(this.P);
        C7875tI c7875tI = this.Q;
        TL1 tl1 = new TL1(((Number) AbstractC9316yf3.k(fValueOf, c7875tI)).floatValue(), c7875tI, this.R);
        InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
        C8352v42 c8352v42 = C7548s42.c;
        InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[1];
        c8352v42.a((C5137j42) obj, tl1);
        return UG2.a;
    }
}
