package defpackage;

import android.content.Context;
import android.view.View;
import com.getmaya.android.R;

/* JADX INFO: renamed from: s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7535s2 extends C6903pf1 {
    public final /* synthetic */ int m = 0;
    public final /* synthetic */ C8339v2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7535s2(C8339v2 c8339v2, Context context, MenuC3957ef1 menuC3957ef1, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, menuC3957ef1, context, view, true);
        this.n = c8339v2;
        this.g = 8388613;
        C6666om0 c6666om0 = c8339v2.j0;
        this.i = c6666om0;
        AbstractC6099mf1 abstractC6099mf1 = this.j;
        if (abstractC6099mf1 != null) {
            abstractC6099mf1.c(c6666om0);
        }
    }

    @Override // defpackage.C6903pf1
    public final void c() {
        switch (this.m) {
            case 0:
                this.n.g0 = null;
                super.c();
                break;
            default:
                C8339v2 c8339v2 = this.n;
                MenuC3957ef1 menuC3957ef1 = c8339v2.Q;
                if (menuC3957ef1 != null) {
                    menuC3957ef1.c(true);
                }
                c8339v2.f0 = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7535s2(C8339v2 c8339v2, Context context, SubMenuC3463co2 subMenuC3463co2, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, subMenuC3463co2, context, view, false);
        this.n = c8339v2;
        if (!subMenuC3463co2.w.d()) {
            View view2 = c8339v2.V;
            this.f = view2 == null ? c8339v2.U : view2;
        }
        C6666om0 c6666om0 = c8339v2.j0;
        this.i = c6666om0;
        AbstractC6099mf1 abstractC6099mf1 = this.j;
        if (abstractC6099mf1 != null) {
            abstractC6099mf1.c(c6666om0);
        }
    }
}
