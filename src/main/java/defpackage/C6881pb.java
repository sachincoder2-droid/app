package defpackage;

import android.graphics.Matrix;
import android.media.Image;

/* JADX INFO: renamed from: pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6881pb implements InterfaceC1446Nx0 {
    public final Image O;
    public final LW1[] P;
    public final C1709Ql Q;

    public C6881pb(Image image) {
        this.O = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.P = new LW1[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.P[i] = new LW1(planes[i], 4);
            }
        } else {
            this.P = new LW1[0];
        }
        this.Q = new C1709Ql(C2464Xr2.b, image.getTimestamp(), 0, new Matrix());
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final Image L() {
        return this.O;
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final int a() {
        return this.O.getHeight();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final int b() {
        return this.O.getWidth();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.O.close();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final int h() {
        return this.O.getFormat();
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final LW1[] k() {
        return this.P;
    }

    @Override // defpackage.InterfaceC1446Nx0
    public final InterfaceC9389yx0 p() {
        return this.Q;
    }
}
