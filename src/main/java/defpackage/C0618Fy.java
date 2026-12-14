package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Fy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0618Fy extends M0 {
    public void d(C7821t52 c7821t52) throws C4571gy {
        CameraDevice cameraDevice = (CameraDevice) this.a;
        cameraDevice.getClass();
        InterfaceC7553s52 interfaceC7553s52 = c7821t52.a;
        interfaceC7553s52.c().getClass();
        List listD = interfaceC7553s52.d();
        if (listD == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (interfaceC7553s52.f() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        cameraDevice.getId();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            ((C8582vw1) it.next()).a.d();
        }
        InterfaceC7553s52 interfaceC7553s53 = c7821t52.a;
        C7516ry c7516ry = new C7516ry(interfaceC7553s53.f(), interfaceC7553s53.c());
        List listD2 = interfaceC7553s53.d();
        C0826Hy c0826Hy = (C0826Hy) this.b;
        c0826Hy.getClass();
        MA0 ma0E = interfaceC7553s53.e();
        Handler handler = c0826Hy.a;
        try {
            if (ma0E != null) {
                InputConfiguration inputConfiguration = ma0E.a.a;
                inputConfiguration.getClass();
                cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, C7821t52.a(listD2), c7516ry, handler);
            } else {
                if (interfaceC7553s53.b() != 1) {
                    cameraDevice.createCaptureSessionByOutputConfigurations(C7821t52.a(listD2), c7516ry, handler);
                    return;
                }
                ArrayList arrayList = new ArrayList(listD2.size());
                Iterator it2 = listD2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((C8582vw1) it2.next()).a.e());
                }
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, c7516ry, handler);
            }
        } catch (CameraAccessException e) {
            throw new C4571gy(e);
        }
    }
}
