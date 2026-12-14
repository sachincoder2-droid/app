package defpackage;

import android.view.WindowInsets;

/* JADX INFO: renamed from: jV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5251jV2 extends AbstractC4985iV2 {
    public YA0 m;

    public C5251jV2(C7127qV2 c7127qV2, WindowInsets windowInsets) {
        super(c7127qV2, windowInsets);
        this.m = null;
    }

    @Override // defpackage.C6591oV2
    public C7127qV2 b() {
        return C7127qV2.c(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.C6591oV2
    public C7127qV2 c() {
        return C7127qV2.c(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.C6591oV2
    public final YA0 i() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = YA0.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.C6591oV2
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // defpackage.C6591oV2
    public void s(YA0 ya0) {
        this.m = ya0;
    }
}
