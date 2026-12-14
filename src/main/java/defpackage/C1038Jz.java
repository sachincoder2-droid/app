package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import androidx.camera.camera2.Camera2Config$DefaultProvider;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1038Jz {
    public static final Object l = new Object();
    public static final SparseArray m = new SparseArray();
    public final C7131qW2 a = new C7131qW2(4);
    public final Object b = new Object();
    public final C1142Kz c;
    public final Executor d;
    public final Handler e;
    public IN f;
    public NY g;
    public C4035ey h;
    public Context i;
    public final C4031ex j;
    public int k;

    public C1038Jz(Context context) {
        Camera2Config$DefaultProvider camera2Config$DefaultProvider;
        Object objH;
        Object objH2;
        C4031ex c4031exI;
        boolean z = true;
        this.k = 1;
        AbstractC7864tF0.f(context);
        try {
            Context contextE = AbstractC7864tF0.e(context);
            Bundle bundle = contextE.getPackageManager().getServiceInfo(new ComponentName(contextE, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            camera2Config$DefaultProvider = string == null ? null : (Camera2Config$DefaultProvider) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
        }
        if (camera2Config$DefaultProvider == null) {
            throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
        }
        C1142Kz cameraXConfig = camera2Config$DefaultProvider.getCameraXConfig();
        this.c = cameraXConfig;
        C0358Dl c0358Dl = C1142Kz.S;
        C7239qv1 c7239qv1 = cameraXConfig.O;
        c7239qv1.getClass();
        try {
            objH = c7239qv1.h(c0358Dl);
        } catch (IllegalArgumentException unused2) {
            objH = null;
        }
        Executor executor = (Executor) objH;
        C1142Kz c1142Kz = this.c;
        C0358Dl c0358Dl2 = C1142Kz.T;
        C7239qv1 c7239qv2 = c1142Kz.O;
        c7239qv2.getClass();
        try {
            objH2 = c7239qv2.h(c0358Dl2);
        } catch (IllegalArgumentException unused3) {
            objH2 = null;
        }
        Handler handler = (Handler) objH2;
        this.d = executor == null ? new ExecutorC1345My() : executor;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            handlerThread.start();
            this.e = Ub3.d(handlerThread.getLooper());
        } else {
            this.e = handler;
        }
        Integer num = (Integer) this.c.d(C1142Kz.U, null);
        synchronized (l) {
            try {
                if (num != null) {
                    Re3.d(num.intValue(), 3, 6, "minLogLevel");
                    SparseArray sparseArray = m;
                    sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? ((Integer) sparseArray.get(num.intValue())).intValue() + 1 : 1));
                    if (sparseArray.size() == 0 || sparseArray.get(3) != null) {
                        AbstractC5045ii3.a = 3;
                    } else if (sparseArray.get(4) != null) {
                        AbstractC5045ii3.a = 4;
                    } else if (sparseArray.get(5) != null) {
                        AbstractC5045ii3.a = 5;
                    } else if (sparseArray.get(6) != null) {
                        AbstractC5045ii3.a = 6;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.b) {
            if (this.k != 1) {
                z = false;
            }
            Re3.f("CameraX.initInternal() should only be called once per instance", z);
            this.k = 2;
            c4031exI = Kf3.i(new C1445Nx(1, this, context));
        }
        this.j = c4031exI;
    }

    public final void a() {
        synchronized (this.b) {
            this.k = 4;
        }
    }
}
