package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: Kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1050Kc implements InterfaceC2611Zc1 {
    public final /* synthetic */ AbstractC1465Oc a;
    public final /* synthetic */ HI0 b;

    public C1050Kc(OL2 ol2, HI0 hi0) {
        this.a = ol2;
        this.b = hi0;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int a(JC0 jc0, List list, int i) {
        AbstractC1465Oc abstractC1465Oc = this.a;
        abstractC1465Oc.measure(AbstractC1465Oc.k(abstractC1465Oc, 0, i, abstractC1465Oc.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return abstractC1465Oc.getMeasuredHeight();
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        AbstractC1465Oc abstractC1465Oc = this.a;
        abstractC1465Oc.measure(iMakeMeasureSpec, AbstractC1465Oc.k(abstractC1465Oc, 0, i, abstractC1465Oc.getLayoutParams().height));
        return abstractC1465Oc.getMeasuredWidth();
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        AbstractC1465Oc abstractC1465Oc = this.a;
        int childCount = abstractC1465Oc.getChildCount();
        R50 r50 = R50.O;
        if (childCount == 0) {
            return interfaceC3145bd1.q(C5772lS.k(j), C5772lS.j(j), r50, C3673dc.S);
        }
        if (C5772lS.k(j) != 0) {
            abstractC1465Oc.getChildAt(0).setMinimumWidth(C5772lS.k(j));
        }
        if (C5772lS.j(j) != 0) {
            abstractC1465Oc.getChildAt(0).setMinimumHeight(C5772lS.j(j));
        }
        abstractC1465Oc.measure(AbstractC1465Oc.k(abstractC1465Oc, C5772lS.k(j), C5772lS.i(j), abstractC1465Oc.getLayoutParams().width), AbstractC1465Oc.k(abstractC1465Oc, C5772lS.j(j), C5772lS.h(j), abstractC1465Oc.getLayoutParams().height));
        return interfaceC3145bd1.q(abstractC1465Oc.getMeasuredWidth(), abstractC1465Oc.getMeasuredHeight(), r50, new C0842Ic(abstractC1465Oc, this.b, 1));
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int g(JC0 jc0, List list, int i) {
        AbstractC1465Oc abstractC1465Oc = this.a;
        abstractC1465Oc.measure(AbstractC1465Oc.k(abstractC1465Oc, 0, i, abstractC1465Oc.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return abstractC1465Oc.getMeasuredHeight();
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int i(JC0 jc0, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        AbstractC1465Oc abstractC1465Oc = this.a;
        abstractC1465Oc.measure(iMakeMeasureSpec, AbstractC1465Oc.k(abstractC1465Oc, 0, i, abstractC1465Oc.getLayoutParams().height));
        return abstractC1465Oc.getMeasuredWidth();
    }
}
