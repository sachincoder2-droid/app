package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: nV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6323nV2 extends C5787lV2 {
    public static final C7127qV2 q = C7127qV2.c(null, WindowInsets.CONSUMED);

    public C6323nV2(C7127qV2 c7127qV2, WindowInsets windowInsets) {
        super(c7127qV2, windowInsets);
    }

    @Override // defpackage.AbstractC4985iV2, defpackage.C6591oV2
    public final void d(View view) {
    }

    @Override // defpackage.AbstractC4985iV2, defpackage.C6591oV2
    public YA0 f(int i) {
        return YA0.c(this.c.getInsets(AbstractC6859pV2.a(i)));
    }

    @Override // defpackage.AbstractC4985iV2, defpackage.C6591oV2
    public YA0 g(int i) {
        return YA0.c(this.c.getInsetsIgnoringVisibility(AbstractC6859pV2.a(i)));
    }

    @Override // defpackage.AbstractC4985iV2, defpackage.C6591oV2
    public boolean p(int i) {
        return this.c.isVisible(AbstractC6859pV2.a(i));
    }
}
