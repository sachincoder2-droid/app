package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: renamed from: Ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0926Ix {
    public static final C0926Ix a = new C0926Ix();

    public void a(QI2 qi2, C6236nA c6236nA) {
        C6504oA c6504oA = (C6504oA) qi2.d(QI2.E, null);
        LQ lq = C7239qv1.Q;
        C0358Dl c0358Dl = C6504oA.i;
        HashSet hashSet = new HashSet();
        C2911ak1 c2911ak1G = C2911ak1.g();
        Range range = C8540vm.e;
        ArrayList arrayList = new ArrayList();
        C6927pk1 c6927pk1A = C6927pk1.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1G);
        ArrayList arrayList3 = new ArrayList(arrayList);
        C2464Xr2 c2464Xr2 = C2464Xr2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = c6927pk1A.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        C2464Xr2 c2464Xr3 = new C2464Xr2(arrayMap);
        int i = -1;
        new C6504oA(arrayList2, c7239qv1E, -1, range, arrayList3, false, c2464Xr3, null);
        if (c6504oA != null) {
            c6236nA.a(c6504oA.e);
            i = c6504oA.c;
            lq = c6504oA.b;
        }
        c6236nA.b = C2911ak1.i(lq);
        c6236nA.c = ((Integer) qi2.d(C3500cy.V, Integer.valueOf(i))).intValue();
        c6236nA.b(new C5968mA((CameraCaptureSession.CaptureCallback) qi2.d(C3500cy.Z, new C0822Hx())));
        c6236nA.c(new LW1(C7239qv1.e(C7575sA.d(qi2).b), 14));
    }
}
