package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: yA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9183yA {
    public C1563Pa1 e;
    public C2668Zq2 f;
    public C6750p52 g;
    public int l;
    public C4031ex m;
    public C3229bx n;
    public final LS1 r;
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();
    public final C8647wA c = new C8647wA();
    public C7239qv1 h = C7239qv1.Q;
    public C1138Ky i = C1138Ky.a();
    public final HashMap j = new HashMap();
    public List k = Collections.emptyList();
    public Map o = new HashMap();
    public final C5597kn p = new C5597kn(5);
    public final C5597kn q = new C5597kn(7);
    public final C8915xA d = new C8915xA(this);

    public C9183yA(LS1 ls1) {
        this.l = 1;
        this.l = 2;
        this.r = ls1;
    }

    public static C0718Gx a(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback c0718Gx;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC4839hy abstractC4839hy = (AbstractC4839hy) it.next();
            if (abstractC4839hy == null) {
                c0718Gx = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                if (abstractC4839hy instanceof C5968mA) {
                    arrayList2.add(((C5968mA) abstractC4839hy).a);
                } else {
                    arrayList2.add(new C0718Gx(abstractC4839hy));
                }
                c0718Gx = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new C0718Gx(arrayList2);
            }
            arrayList.add(c0718Gx);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new C0718Gx(arrayList);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8582vw1 c8582vw1 = (C8582vw1) it.next();
            if (!arrayList2.contains(c8582vw1.a.e())) {
                arrayList2.add(c8582vw1.a.e());
                arrayList3.add(c8582vw1);
            }
        }
        return arrayList3;
    }

    public static C2911ak1 h(ArrayList arrayList) {
        C2911ak1 c2911ak1G = C2911ak1.g();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LQ lq = ((C6504oA) it.next()).b;
            for (C0358Dl c0358Dl : lq.f()) {
                Object objH = null;
                Object objD = lq.d(c0358Dl, null);
                if (c2911ak1G.O.containsKey(c0358Dl)) {
                    try {
                        objH = c2911ak1G.h(c0358Dl);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (!Objects.equals(objH, objD)) {
                        String str = c0358Dl.a;
                        Objects.toString(objD);
                        Objects.toString(objH);
                    }
                } else {
                    c2911ak1G.p(c0358Dl, objD);
                }
            }
        }
        return c2911ak1G;
    }

    public final void b() {
        if (this.l == 8) {
            return;
        }
        this.l = 8;
        this.f = null;
        C3229bx c3229bx = this.n;
        if (c3229bx != null) {
            c3229bx.b(null);
            this.n = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    public final C8582vw1 c(C7468rm c7468rm, HashMap map, String str) {
        long jLongValue;
        Surface surface = (Surface) map.get(c7468rm.a);
        Re3.e(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        C8582vw1 c8582vw1 = new C8582vw1(c7468rm.d, surface);
        C9118xw1 c9118xw1 = c8582vw1.a;
        if (str != null) {
            c9118xw1.g(str);
        } else {
            c9118xw1.g(c7468rm.c);
        }
        List list = c7468rm.b;
        if (!list.isEmpty()) {
            c9118xw1.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((SX) it.next());
                Re3.e(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                c9118xw1.a(surface2);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            LS1 ls1 = this.r;
            ls1.getClass();
            Re3.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", i >= 33);
            DynamicRangeProfiles dynamicRangeProfilesC = ((InterfaceC2727a40) ls1.O).c();
            if (dynamicRangeProfilesC == null) {
                jLongValue = 1;
            } else {
                W30 w30 = c7468rm.e;
                Long lA = X30.a(w30, dynamicRangeProfilesC);
                if (lA == null) {
                    Objects.toString(w30);
                    jLongValue = 1;
                } else {
                    jLongValue = lA.longValue();
                }
            }
        } else {
            jLongValue = 1;
        }
        c9118xw1.f(jLongValue);
        return c8582vw1;
    }

    public final void e(List list) {
        InterfaceC5909ly interfaceC5909ly;
        synchronized (this.a) {
            try {
                if (this.l != 5) {
                    return;
                }
                if (list.isEmpty()) {
                    return;
                }
                try {
                    C7780sx c7780sx = new C7780sx();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        C6504oA c6504oA = (C6504oA) it.next();
                        if (!Collections.unmodifiableList(c6504oA.a).isEmpty()) {
                            Iterator it2 = Collections.unmodifiableList(c6504oA.a).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    if (c6504oA.c == 2) {
                                        z = true;
                                    }
                                    C6236nA c6236nA = new C6236nA(c6504oA);
                                    if (c6504oA.c == 5 && (interfaceC5909ly = c6504oA.h) != null) {
                                        c6236nA.h = interfaceC5909ly;
                                    }
                                    C6750p52 c6750p52 = this.g;
                                    if (c6750p52 != null) {
                                        c6236nA.c(c6750p52.f.b);
                                    }
                                    c6236nA.c(this.h);
                                    c6236nA.c(c6504oA.b);
                                    C6504oA c6504oAD = c6236nA.d();
                                    C2668Zq2 c2668Zq2 = this.f;
                                    c2668Zq2.g.getClass();
                                    CaptureRequest captureRequestD = Lf3.d(c6504oAD, ((CameraCaptureSession) ((RA0) c2668Zq2.g.O).P).getDevice(), this.j);
                                    if (captureRequestD != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (AbstractC4839hy abstractC4839hy : c6504oA.e) {
                                            if (abstractC4839hy instanceof C5968mA) {
                                                arrayList2.add(((C5968mA) abstractC4839hy).a);
                                            } else {
                                                arrayList2.add(new C0718Gx(abstractC4839hy));
                                            }
                                        }
                                        c7780sx.a(captureRequestD, arrayList2);
                                        arrayList.add(captureRequestD);
                                        break;
                                    }
                                    return;
                                }
                                SX sx = (SX) it2.next();
                                if (!this.j.containsKey(sx)) {
                                    Objects.toString(sx);
                                    break;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        if (this.p.e(arrayList, z)) {
                            C2668Zq2 c2668Zq3 = this.f;
                            Re3.e(c2668Zq3.g, "Need to call openCaptureSession before using this API.");
                            ((CameraCaptureSession) ((RA0) c2668Zq3.g.O).P).stopRepeating();
                            c7780sx.c = new C8111uA(this);
                        }
                        if (this.q.d(arrayList, z)) {
                            c7780sx.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new C0718Gx(this, 2)));
                        }
                        C2668Zq2 c2668Zq4 = this.f;
                        Re3.e(c2668Zq4.g, "Need to call openCaptureSession before using this API.");
                        ((RA0) c2668Zq4.g.O).l(arrayList, c2668Zq4.d, c7780sx);
                    }
                } catch (CameraAccessException e) {
                    e.getMessage();
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(List list) {
        synchronized (this.a) {
            try {
                switch (AbstractC0094Ax.C(this.l)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(AbstractC1329Mu.s(this.l)));
                    case 1:
                    case 2:
                    case 3:
                        this.b.addAll(list);
                        break;
                    case 4:
                        this.b.addAll(list);
                        ArrayList arrayList = this.b;
                        if (!arrayList.isEmpty()) {
                            try {
                                e(arrayList);
                                arrayList.clear();
                            } catch (Throwable th) {
                                arrayList.clear();
                                throw th;
                            }
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    default:
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g(C6750p52 c6750p52) {
        synchronized (this.a) {
            try {
                if (c6750p52 == null) {
                    return;
                }
                if (this.l != 5) {
                    return;
                }
                C6504oA c6504oA = c6750p52.f;
                if (Collections.unmodifiableList(c6504oA.a).isEmpty()) {
                    try {
                        C2668Zq2 c2668Zq2 = this.f;
                        Re3.e(c2668Zq2.g, "Need to call openCaptureSession before using this API.");
                        ((CameraCaptureSession) ((RA0) c2668Zq2.g.O).P).stopRepeating();
                    } catch (CameraAccessException e) {
                        e.getMessage();
                        Thread.dumpStack();
                    }
                    return;
                }
                try {
                    C6236nA c6236nA = new C6236nA(c6504oA);
                    C1138Ky c1138Ky = this.i;
                    c1138Ky.getClass();
                    List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c1138Ky.a));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listUnmodifiableList.iterator();
                    while (it.hasNext()) {
                        AbstractC9355yo2.m(it.next());
                        arrayList.add(null);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        AbstractC9355yo2.m(it2.next());
                        throw null;
                    }
                    C2911ak1 c2911ak1H = h(arrayList2);
                    this.h = c2911ak1H;
                    c6236nA.c(c2911ak1H);
                    C6504oA c6504oAD = c6236nA.d();
                    C2668Zq2 c2668Zq3 = this.f;
                    c2668Zq3.g.getClass();
                    CaptureRequest captureRequestD = Lf3.d(c6504oAD, ((CameraCaptureSession) ((RA0) c2668Zq3.g.O).P).getDevice(), this.j);
                    if (captureRequestD == null) {
                        return;
                    }
                    this.f.n(captureRequestD, a(c6504oA.e, this.c));
                    return;
                } catch (CameraAccessException e2) {
                    e2.getMessage();
                    Thread.dumpStack();
                    return;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceFutureC7364rO0 i(C6750p52 c6750p52, CameraDevice cameraDevice, C1563Pa1 c1563Pa1) {
        synchronized (this.a) {
            try {
                if (AbstractC0094Ax.C(this.l) != 1) {
                    return new C0831Hz0(new IllegalStateException("open() should not allow the state: ".concat(AbstractC1329Mu.s(this.l))), 1);
                }
                this.l = 3;
                ArrayList arrayList = new ArrayList(c6750p52.b());
                this.k = arrayList;
                this.e = c1563Pa1;
                C2010Ti0 c2010Ti0B = C2010Ti0.b(((C2668Zq2) c1563Pa1.P).o(arrayList));
                C8379vA c8379vA = new C8379vA(this, c6750p52, cameraDevice, 0);
                Executor executor = ((C2668Zq2) this.e.P).d;
                c2010Ti0B.getClass();
                RunnableC6784pD runnableC6784pDN = Z03.n(c2010Ti0B, c8379vA, executor);
                Z03.a(runnableC6784pDN, new C6666om0(this, 12), ((C2668Zq2) this.e.P).d);
                return Z03.h(runnableC6784pDN);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(C6750p52 c6750p52) {
        synchronized (this.a) {
            try {
                switch (AbstractC0094Ax.C(this.l)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(AbstractC1329Mu.s(this.l)));
                    case 1:
                    case 2:
                    case 3:
                        this.g = c6750p52;
                        break;
                    case 4:
                        this.g = c6750p52;
                        if (c6750p52 == null) {
                            return;
                        }
                        if (!this.j.keySet().containsAll(c6750p52.b())) {
                            return;
                        } else {
                            g(this.g);
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ArrayList k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C6504oA c6504oA = (C6504oA) it.next();
            HashSet hashSet = new HashSet();
            C2911ak1.g();
            Range range = C8540vm.e;
            ArrayList arrayList3 = new ArrayList();
            C6927pk1.a();
            hashSet.addAll(c6504oA.a);
            C2911ak1 c2911ak1I = C2911ak1.i(c6504oA.b);
            arrayList3.addAll(c6504oA.e);
            ArrayMap arrayMap = new ArrayMap();
            C2464Xr2 c2464Xr2 = c6504oA.g;
            for (String str : c2464Xr2.a.keySet()) {
                arrayMap.put(str, c2464Xr2.a.get(str));
            }
            C6927pk1 c6927pk1 = new C6927pk1(arrayMap);
            Iterator it2 = Collections.unmodifiableList(this.g.f.a).iterator();
            while (it2.hasNext()) {
                hashSet.add((SX) it2.next());
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1I);
            ArrayList arrayList5 = new ArrayList(arrayList3);
            C2464Xr2 c2464Xr3 = C2464Xr2.b;
            ArrayMap arrayMap2 = new ArrayMap();
            Map map = c6927pk1.a;
            for (String str2 : map.keySet()) {
                arrayMap2.put(str2, map.get(str2));
            }
            C2464Xr2 c2464Xr4 = new C2464Xr2(arrayMap2);
            arrayList2.add(new C6504oA(arrayList4, c7239qv1E, 1, c6504oA.d, arrayList5, c6504oA.f, c2464Xr4, null));
        }
        return arrayList2;
    }
}
