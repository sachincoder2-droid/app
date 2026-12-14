package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: uy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8320uy extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C8320uy(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                break;
            case 1:
                C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                c2668Zq2.j(cameraCaptureSession);
                c2668Zq2.a(c2668Zq2);
                break;
            default:
                super.onActive(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC8235ue.b((CameraCaptureSession.StateCallback) it.next(), cameraCaptureSession);
                }
                break;
            case 1:
                C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                c2668Zq2.j(cameraCaptureSession);
                c2668Zq2.b(c2668Zq2);
                break;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                break;
            case 1:
                C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                c2668Zq2.j(cameraCaptureSession);
                c2668Zq2.c(c2668Zq2);
                break;
            default:
                super.onClosed(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        C3229bx c3229bx;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((C2668Zq2) this.b).j(cameraCaptureSession);
                    C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                    c2668Zq2.d(c2668Zq2);
                    synchronized (((C2668Zq2) this.b).a) {
                        Re3.e(((C2668Zq2) this.b).i, "OpenCaptureSession completer should not null");
                        C2668Zq2 c2668Zq3 = (C2668Zq2) this.b;
                        c3229bx = c2668Zq3.i;
                        c2668Zq3.i = null;
                        break;
                    }
                    return;
                } finally {
                    synchronized (((C2668Zq2) this.b).a) {
                        Re3.e(((C2668Zq2) this.b).i, "OpenCaptureSession completer should not null");
                        C2668Zq2 c2668Zq4 = (C2668Zq2) this.b;
                        c3229bx = c2668Zq4.i;
                        c2668Zq4.i = null;
                        c3229bx.c(new IllegalStateException("onConfigureFailed"));
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        C3229bx c3229bx;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((C2668Zq2) this.b).j(cameraCaptureSession);
                    C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                    c2668Zq2.e(c2668Zq2);
                    synchronized (((C2668Zq2) this.b).a) {
                        Re3.e(((C2668Zq2) this.b).i, "OpenCaptureSession completer should not null");
                        C2668Zq2 c2668Zq3 = (C2668Zq2) this.b;
                        c3229bx = c2668Zq3.i;
                        c2668Zq3.i = null;
                        break;
                    }
                    return;
                } finally {
                    synchronized (((C2668Zq2) this.b).a) {
                        Re3.e(((C2668Zq2) this.b).i, "OpenCaptureSession completer should not null");
                        C2668Zq2 c2668Zq4 = (C2668Zq2) this.b;
                        c3229bx = c2668Zq4.i;
                        c2668Zq4.i = null;
                        c3229bx.b(null);
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    ((C7942tY2) this.b).j = ImageWriter.newInstance(inputSurface, 1);
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                break;
            case 1:
                C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                c2668Zq2.j(cameraCaptureSession);
                c2668Zq2.f(c2668Zq2);
                break;
            default:
                super.onReady(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC7699se.a((CameraCaptureSession.StateCallback) it.next(), cameraCaptureSession, surface);
                }
                break;
            case 1:
                C2668Zq2 c2668Zq2 = (C2668Zq2) this.b;
                c2668Zq2.j(cameraCaptureSession);
                c2668Zq2.h(c2668Zq2, surface);
                break;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                break;
        }
    }

    public C8320uy(List list) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof C8588vy)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }
}
