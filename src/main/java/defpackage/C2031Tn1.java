package defpackage;

/* JADX INFO: renamed from: Tn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2031Tn1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2031Tn1(boolean z, String str, boolean z2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = z;
        this.Q = str;
        this.R = z2;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        if (!this.P) {
            this.S.setValue(Boolean.TRUE);
        } else if (!AbstractC2894ag3.b(this.Q, "soul") && this.R) {
            if (((Boolean) this.T.getValue()).booleanValue()) {
                this.V.setValue(Boolean.TRUE);
            } else {
                this.U.setValue(Boolean.TRUE);
            }
        }
        return UG2.a;
    }
}
