package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.view.TextureView;

/* JADX INFO: renamed from: Yi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractTextureViewSurfaceTextureListenerC2530Yi0 extends TextureView implements TextureView.SurfaceTextureListener {
    public GLSurfaceView.Renderer O;
    public C2426Xi0 P;
    public int Q;

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        GLSurfaceView.Renderer renderer = this.O;
        if (renderer == null) {
            return;
        }
        C2426Xi0 c2426Xi0 = this.P;
        if (c2426Xi0 == null) {
            c2426Xi0 = new C2426Xi0(renderer, new C8864x(this, 26));
            this.P = c2426Xi0;
            c2426Xi0.start();
        } else {
            if (!c2426Xi0.isAlive()) {
                c2426Xi0 = null;
            }
            if (c2426Xi0 == null) {
                c2426Xi0 = new C2426Xi0(renderer, new C8864x(this, 26));
                this.P = c2426Xi0;
                c2426Xi0.start();
            }
        }
        synchronized (c2426Xi0.R) {
            c2426Xi0.S = surfaceTexture;
            c2426Xi0.T = i;
            c2426Xi0.U = i2;
            c2426Xi0.V = true;
            c2426Xi0.R.notifyAll();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C2426Xi0 c2426Xi0 = this.P;
        if (c2426Xi0 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() + 600;
            synchronized (c2426Xi0.R) {
                c2426Xi0.W = true;
                c2426Xi0.R.notifyAll();
                while (c2426Xi0.Y && c2426Xi0.Z) {
                    long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                    if (jCurrentTimeMillis2 > 0) {
                        try {
                            c2426Xi0.R.wait(jCurrentTimeMillis2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C2426Xi0 c2426Xi0 = this.P;
        if (c2426Xi0 != null) {
            synchronized (c2426Xi0.R) {
                c2426Xi0.T = i;
                c2426Xi0.U = i2;
                c2426Xi0.V = true;
                c2426Xi0.R.notifyAll();
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void setActiveFrameRate(boolean z) {
        C2426Xi0 c2426Xi0 = this.P;
        if (c2426Xi0 == null) {
            return;
        }
        c2426Xi0.Q = z ? 16 : 33;
    }

    public final void setRenderer(GLSurfaceView.Renderer renderer) {
        this.O = renderer;
    }
}
