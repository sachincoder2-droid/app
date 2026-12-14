package defpackage;

/* JADX INFO: renamed from: eK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3866eK extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3064bK Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3866eK(C3064bK c3064bK, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c3064bK;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        C3064bK c3064bK = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                interfaceC6123mk1.setValue(c3064bK);
                break;
            case 1:
                interfaceC6123mk1.setValue(c3064bK);
                break;
            default:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                interfaceC6123mk1.setValue(c3064bK);
                break;
        }
        return ug2;
    }
}
