package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class D52 extends AbstractC5572kh0 {
    public final Object R;
    public final InterfaceC9389yx0 S;
    public final int T;
    public final int U;

    public D52(InterfaceC1446Nx0 interfaceC1446Nx0, Size size, InterfaceC9389yx0 interfaceC9389yx0) {
        super(interfaceC1446Nx0);
        this.R = new Object();
        if (size == null) {
            this.T = this.P.b();
            this.U = this.P.a();
        } else {
            this.T = size.getWidth();
            this.U = size.getHeight();
        }
        this.S = interfaceC9389yx0;
    }

    @Override // defpackage.AbstractC5572kh0, defpackage.InterfaceC1446Nx0
    public final int a() {
        return this.U;
    }

    @Override // defpackage.AbstractC5572kh0, defpackage.InterfaceC1446Nx0
    public final int b() {
        return this.T;
    }

    public final void d(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.T, this.U)) {
                rect2.setEmpty();
            }
        }
        synchronized (this.R) {
        }
    }

    @Override // defpackage.AbstractC5572kh0, defpackage.InterfaceC1446Nx0
    public final InterfaceC9389yx0 p() {
        return this.S;
    }
}
