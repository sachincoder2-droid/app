package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class NL2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ OL2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NL2(OL2 ol2, int i) {
        super(0);
        this.P = i;
        this.Q = ol2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.Q.n0.saveHierarchyState(sparseArray);
                return sparseArray;
            case 1:
                OL2 ol2 = this.Q;
                ol2.getReleaseBlock().k(ol2.n0);
                OL2.l(ol2);
                return UG2.a;
            case 2:
                OL2 ol3 = this.Q;
                ol3.getResetBlock().k(ol3.n0);
                return UG2.a;
            default:
                OL2 ol4 = this.Q;
                ol4.getUpdateBlock().k(ol4.n0);
                return UG2.a;
        }
    }
}
