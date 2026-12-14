package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class OW2 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    public static final LW2 a(L l, AbstractC8175uQ abstractC8175uQ, JN jn) {
        C6608oa c6608oa;
        C8979xQ c8979xQ;
        LW2 lw2;
        if (AbstractC8809wm0.a.compareAndSet(false, true)) {
            C2053Tt c2053TtA = Og3.a(1, 0, 6);
            AbstractC5030if3.f(AbstractC8746wY2.d((PU) C0114Bc.Z.getValue()), null, 0, new C8541vm0(c2053TtA, null), 3);
            I i = new I(c2053TtA, 28);
            synchronized (AbstractC0757Hg2.b) {
                AbstractC0757Hg2.h = AbstractC6552oM.d0(i, AbstractC0757Hg2.h);
            }
            AbstractC0757Hg2.a();
        }
        if (l.getChildCount() > 0) {
            View childAt = l.getChildAt(0);
            if (childAt instanceof C6608oa) {
                c6608oa = (C6608oa) childAt;
            }
            if (c6608oa == null) {
                c6608oa = new C6608oa(l.getContext(), abstractC8175uQ.h());
                l.addView(c6608oa.getView(), a);
            }
            c8979xQ = new C8979xQ(abstractC8175uQ, new C8406vG2(c6608oa.getRoot()));
            Object tag = c6608oa.getView().getTag(R.id.wrapped_composition_tag);
            lw2 = tag instanceof LW2 ? (LW2) tag : null;
            if (lw2 == null) {
                lw2 = new LW2(c6608oa, c8979xQ);
                c6608oa.getView().setTag(R.id.wrapped_composition_tag, lw2);
            }
            lw2.b(jn);
            if (!AbstractC2894ag3.b(c6608oa.getCoroutineContext(), abstractC8175uQ.h())) {
                c6608oa.setCoroutineContext(abstractC8175uQ.h());
            }
            return lw2;
        }
        l.removeAllViews();
        c6608oa = null;
        if (c6608oa == null) {
            c6608oa = new C6608oa(l.getContext(), abstractC8175uQ.h());
            l.addView(c6608oa.getView(), a);
        }
        c8979xQ = new C8979xQ(abstractC8175uQ, new C8406vG2(c6608oa.getRoot()));
        Object tag2 = c6608oa.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof LW2) {
        }
        if (lw2 == null) {
            lw2 = new LW2(c6608oa, c8979xQ);
            c6608oa.getView().setTag(R.id.wrapped_composition_tag, lw2);
        }
        lw2.b(jn);
        if (!AbstractC2894ag3.b(c6608oa.getCoroutineContext(), abstractC8175uQ.h())) {
            c6608oa.setCoroutineContext(abstractC8175uQ.h());
        }
        return lw2;
    }
}
