package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Iy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0930Iy extends CameraDevice.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public C0930Iy(C4561gv1 c4561gv1) {
        this.a = 1;
        this.b = c4561gv1;
    }

    private final void c(CameraDevice cameraDevice) {
    }

    public void a() {
        ArrayList arrayListM;
        synchronized (((C4561gv1) this.b).b) {
            arrayListM = ((C4561gv1) this.b).m();
            ((LinkedHashSet) ((C4561gv1) this.b).e).clear();
            ((LinkedHashSet) ((C4561gv1) this.b).c).clear();
            ((LinkedHashSet) ((C4561gv1) this.b).d).clear();
        }
        Iterator it = arrayListM.iterator();
        while (it.hasNext()) {
            ((C2668Zq2) it.next()).m();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((C4561gv1) this.b).b) {
            linkedHashSet.addAll((LinkedHashSet) ((C4561gv1) this.b).e);
            linkedHashSet.addAll((LinkedHashSet) ((C4561gv1) this.b).c);
        }
        ((Executor) ((C4561gv1) this.b).a).execute(new Z9(linkedHashSet, 12));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                break;
            default:
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                break;
        }
    }

    public C0930Iy(ArrayList arrayList) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof C1034Jy)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }
}
