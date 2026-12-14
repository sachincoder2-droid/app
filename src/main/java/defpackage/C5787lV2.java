package defpackage;

import android.view.WindowInsets;

/* JADX INFO: renamed from: lV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5787lV2 extends C5519kV2 {
    public YA0 n;
    public YA0 o;
    public YA0 p;

    public C5787lV2(C7127qV2 c7127qV2, WindowInsets windowInsets) {
        super(c7127qV2, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.C6591oV2
    public YA0 h() {
        if (this.o == null) {
            this.o = YA0.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.C6591oV2
    public YA0 j() {
        if (this.n == null) {
            this.n = YA0.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // defpackage.C6591oV2
    public YA0 l() {
        if (this.p == null) {
            this.p = YA0.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // defpackage.AbstractC4985iV2, defpackage.C6591oV2
    public C7127qV2 m(int i, int i2, int i3, int i4) {
        return C7127qV2.c(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // defpackage.C5251jV2, defpackage.C6591oV2
    public void s(YA0 ya0) {
    }
}
