package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: wN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC8699wN implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long O = SystemClock.uptimeMillis() + ((long) ModuleDescriptor.MODULE_VERSION);
    public Runnable P;
    public boolean Q;
    public final /* synthetic */ AbstractActivityC9503zN R;

    public ViewTreeObserverOnDrawListenerC8699wN(AbstractActivityC9503zN abstractActivityC9503zN) {
        this.R = abstractActivityC9503zN;
    }

    public final void a(View view) {
        if (this.Q) {
            return;
        }
        this.Q = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.P = runnable;
        View decorView = this.R.getWindow().getDecorView();
        if (!this.Q) {
            decorView.postOnAnimation(new Z9(this, 13));
        } else if (AbstractC2894ag3.b(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.P;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.O) {
                this.Q = false;
                this.R.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.P = null;
        C9596zi0 c9596zi0 = (C9596zi0) this.R.U.getValue();
        synchronized (c9596zi0.a) {
            z = c9596zi0.b;
        }
        if (z) {
            this.Q = false;
            this.R.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.R.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
