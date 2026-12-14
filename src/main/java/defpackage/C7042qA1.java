package defpackage;

/* JADX INFO: renamed from: qA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7042qA1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ NR1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7042qA1(WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, NR1 nr1, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = nr1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Ma3.h(this.Q, this.R, this.S, this.T, "status");
                break;
            case 1:
                Ma3.h(this.Q, this.R, this.S, this.T, "maya_wake");
                break;
            case 2:
                Ma3.h(this.Q, this.R, this.S, this.T, "lock");
                break;
            case 3:
                Ma3.h(this.Q, this.R, this.S, this.T, "volume_down");
                break;
            case 4:
                Ma3.h(this.Q, this.R, this.S, this.T, "volume_up");
                break;
            case 5:
                Ma3.h(this.Q, this.R, this.S, this.T, "pc_sleep");
                break;
            case 6:
                Ma3.h(this.Q, this.R, this.S, this.T, "shutdown");
                break;
            default:
                Ma3.h(this.Q, this.R, this.S, this.T, "cancel_shutdown");
                break;
        }
        return UG2.a;
    }
}
