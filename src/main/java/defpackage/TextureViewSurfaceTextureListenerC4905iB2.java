package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.Objects;

/* JADX INFO: renamed from: iB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC4905iB2 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C5171jB2 O;

    public TextureViewSurfaceTextureListenerC4905iB2(C5171jB2 c5171jB2) {
        this.O = c5171jB2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C5171jB2 c5171jB2 = this.O;
        c5171jB2.f = surfaceTexture;
        if (c5171jB2.g == null) {
            c5171jB2.h();
            return;
        }
        c5171jB2.h.getClass();
        Objects.toString(c5171jB2.h);
        c5171jB2.h.k.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C5171jB2 c5171jB2 = this.O;
        c5171jB2.f = null;
        C4031ex c4031ex = c5171jB2.g;
        if (c4031ex == null) {
            return true;
        }
        Z03.a(c4031ex, new RA0(18, this, surfaceTexture), AbstractC4986iW.i(c5171jB2.e.getContext()));
        c5171jB2.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C3229bx c3229bx = (C3229bx) this.O.k.getAndSet(null);
        if (c3229bx != null) {
            c3229bx.b(null);
        }
    }
}
