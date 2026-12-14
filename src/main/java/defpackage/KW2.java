package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class KW2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ LW2 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KW2(LW2 lw2, InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        super(2);
        this.P = i;
        this.Q = lw2;
        this.R = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AndroidCompositionLocals_androidKt.a(this.Q.O, this.R, c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    LW2 lw2 = this.Q;
                    Object tag = lw2.O.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof TE0) || (tag instanceof YE0)) ? (Set) tag : null;
                    C6608oa c6608oa = lw2.O;
                    if (set == null) {
                        Object parent = c6608oa.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof TE0) && !(tag2 instanceof YE0))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(c7639sQ2.c);
                        c7639sQ2.p = true;
                        c7639sQ2.B = true;
                        c7639sQ2.c.e();
                        c7639sQ2.G.e();
                        C2878ad2 c2878ad2 = c7639sQ2.H;
                        C2508Yc2 c2508Yc2 = c2878ad2.a;
                        c2878ad2.e = c2508Yc2.W;
                        c2878ad2.f = c2508Yc2.X;
                    }
                    boolean zI = c7639sQ2.i(lw2);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (zI || objQ == c6536oI) {
                        objQ = new IW2(lw2, null);
                        c7639sQ2.l0(objQ);
                    }
                    A03.e(c7639sQ2, (InterfaceC0555Fi0) objQ, c6608oa);
                    boolean zI2 = c7639sQ2.i(lw2);
                    Object objQ2 = c7639sQ2.Q();
                    if (zI2 || objQ2 == c6536oI) {
                        objQ2 = new JW2(lw2, null);
                        c7639sQ2.l0(objQ2);
                    }
                    A03.e(c7639sQ2, (InterfaceC0555Fi0) objQ2, c6608oa);
                    AbstractC4242fi3.a(AbstractC4367gB0.a.a(set), ZF2.m(-1193460702, c7639sQ2, new KW2(lw2, this.R, 0)), c7639sQ2, 56);
                }
                break;
        }
        return UG2.a;
    }
}
