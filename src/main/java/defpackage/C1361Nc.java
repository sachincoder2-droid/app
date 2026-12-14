package defpackage;

/* JADX INFO: renamed from: Nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1361Nc extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC1465Oc Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1361Nc(OL2 ol2, int i) {
        super(0);
        this.P = i;
        this.Q = ol2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.getLayoutNode().y();
                break;
            default:
                AbstractC1465Oc abstractC1465Oc = this.Q;
                if (abstractC1465Oc.S && abstractC1465Oc.isAttachedToWindow() && abstractC1465Oc.getView().getParent() == abstractC1465Oc) {
                    ((OL2) abstractC1465Oc).getSnapshotObserver().a(abstractC1465Oc, C3673dc.R, abstractC1465Oc.getUpdate());
                }
                break;
        }
        return UG2.a;
    }
}
