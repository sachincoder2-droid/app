package defpackage;

/* JADX INFO: renamed from: vh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8520vh1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ DialogC8788wh1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8520vh1(DialogC8788wh1 dialogC8788wh1, int i) {
        super(1);
        this.P = i;
        this.Q = dialogC8788wh1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                DialogC8788wh1 dialogC8788wh1 = this.Q;
                if (dialogC8788wh1.S.a) {
                    dialogC8788wh1.R.a();
                }
                return UG2.a;
            default:
                DialogC8788wh1 dialogC8788wh2 = this.Q;
                dialogC8788wh2.show();
                return new P2(dialogC8788wh2, 12);
        }
    }
}
