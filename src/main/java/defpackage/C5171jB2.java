package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: jB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5171jB2 extends XK1 {
    public TextureView e;
    public SurfaceTexture f;
    public C4031ex g;
    public C1105Kp2 h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public C8379vA l;

    @Override // defpackage.XK1
    public final View a() {
        return this.e;
    }

    @Override // defpackage.XK1
    public final Bitmap b() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.XK1
    public final void c() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.XK1
    public final void d() {
        this.i = true;
    }

    @Override // defpackage.XK1
    public final void e(C1105Kp2 c1105Kp2, C8379vA c8379vA) {
        this.a = c1105Kp2.b;
        this.l = c8379vA;
        FrameLayout frameLayout = this.b;
        frameLayout.getClass();
        this.a.getClass();
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC4905iB2(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        C1105Kp2 c1105Kp3 = this.h;
        if (c1105Kp3 != null) {
            c1105Kp3.d();
        }
        this.h = c1105Kp2;
        Executor executorI = AbstractC4986iW.i(this.e.getContext());
        c1105Kp2.j.a(new PO1(8, this, c1105Kp2), executorI);
        h();
    }

    @Override // defpackage.XK1
    public final InterfaceFutureC7364rO0 g() {
        return Kf3.i(new C8019tp2(this, 6));
    }

    public final void h() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        Surface surface = new Surface(this.f);
        C1105Kp2 c1105Kp2 = this.h;
        C4031ex c4031exI = Kf3.i(new C1445Nx(13, this, surface));
        this.g = c4031exI;
        c4031exI.P.a(new RunnableC8852wx(this, surface, c4031exI, c1105Kp2, 8), AbstractC4986iW.i(this.e.getContext()));
        this.d = true;
        f();
    }
}
