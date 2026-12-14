package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Op2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1520Op2 extends XK1 {
    public SurfaceView e;
    public final SurfaceHolderCallbackC1416Np2 f;

    public C1520Op2(FrameLayout frameLayout, C6809pJ0 c6809pJ0) {
        super(frameLayout, c6809pJ0);
        this.f = new SurfaceHolderCallbackC1416Np2(this);
    }

    @Override // defpackage.XK1
    public final View a() {
        return this.e;
    }

    @Override // defpackage.XK1
    public final Bitmap b() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        AbstractC1312Mp2.a(this.e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: Lp2
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                semaphore.release();
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        } finally {
            handlerThread.quitSafely();
        }
        return bitmapCreateBitmap;
    }

    @Override // defpackage.XK1
    public final void c() {
    }

    @Override // defpackage.XK1
    public final void d() {
    }

    @Override // defpackage.XK1
    public final void e(C1105Kp2 c1105Kp2, C8379vA c8379vA) {
        SurfaceView surfaceView = this.e;
        boolean zEquals = Objects.equals(this.a, c1105Kp2.b);
        if (surfaceView == null || !zEquals) {
            this.a = c1105Kp2.b;
            FrameLayout frameLayout = this.b;
            frameLayout.getClass();
            this.a.getClass();
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.e);
            this.e.getHolder().addCallback(this.f);
        }
        Executor executorI = AbstractC4986iW.i(this.e.getContext());
        c1105Kp2.j.a(new RunnableC1963Sw1(c8379vA, 12), executorI);
        this.e.post(new RunnableC3524d3(this, c1105Kp2, c8379vA, 20));
    }

    @Override // defpackage.XK1
    public final InterfaceFutureC7364rO0 g() {
        return C0831Hz0.Q;
    }
}
