package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VP2 {
    public final boolean a;
    public final InterfaceFutureC7364rO0 c;
    public C3229bx d;
    public boolean e;
    public final Object b = new Object();
    public final C0718Gx f = new C0718Gx(this, 3);

    public VP2(KA ka) {
        boolean zC = ka.c(AA.class);
        this.a = zC;
        if (zC) {
            this.c = Kf3.i(new C8019tp2(this, 11));
        } else {
            this.c = C0831Hz0.Q;
        }
    }

    public static C2010Ti0 a(CameraDevice cameraDevice, C7821t52 c7821t52, List list, ArrayList arrayList, C8019tp2 c8019tp2) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C2668Zq2) it.next()).k());
        }
        C2010Ti0 c2010Ti0B = C2010Ti0.b(Z03.l(arrayList2));
        C2564Yq2 c2564Yq2 = new C2564Yq2(c8019tp2, cameraDevice, c7821t52, list);
        ExecutorC3510d00 executorC3510d00B = AbstractC3162bg3.b();
        c2010Ti0B.getClass();
        return Z03.n(c2010Ti0B, c2564Yq2, executorC3510d00B);
    }
}
