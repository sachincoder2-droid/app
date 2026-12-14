package defpackage;

import android.view.WindowInsets;

/* JADX INFO: renamed from: fV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4181fV2 extends AbstractC4717hV2 {
    public final WindowInsets.Builder c;

    public C4181fV2() {
        this.c = C12.d();
    }

    @Override // defpackage.AbstractC4717hV2
    public C7127qV2 b() {
        a();
        C7127qV2 c7127qV2C = C7127qV2.c(null, this.c.build());
        c7127qV2C.a.q(this.b);
        return c7127qV2C;
    }

    @Override // defpackage.AbstractC4717hV2
    public void d(YA0 ya0) {
        this.c.setMandatorySystemGestureInsets(ya0.d());
    }

    @Override // defpackage.AbstractC4717hV2
    public void e(YA0 ya0) {
        this.c.setStableInsets(ya0.d());
    }

    @Override // defpackage.AbstractC4717hV2
    public void f(YA0 ya0) {
        this.c.setSystemGestureInsets(ya0.d());
    }

    @Override // defpackage.AbstractC4717hV2
    public void g(YA0 ya0) {
        this.c.setSystemWindowInsets(ya0.d());
    }

    @Override // defpackage.AbstractC4717hV2
    public void h(YA0 ya0) {
        this.c.setTappableElementInsets(ya0.d());
    }

    public C4181fV2(C7127qV2 c7127qV2) {
        WindowInsets.Builder builderD;
        super(c7127qV2);
        WindowInsets windowInsetsB = c7127qV2.b();
        if (windowInsetsB != null) {
            builderD = C12.e(windowInsetsB);
        } else {
            builderD = C12.d();
        }
        this.c = builderD;
    }
}
