package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8915xA extends AbstractC2356Wq2 {
    public final /* synthetic */ int a;
    public final Object b;

    public C8915xA(C9183yA c9183yA) {
        this.a = 0;
        this.b = c9183yA;
    }

    private final void i(C2668Zq2 c2668Zq2) {
    }

    @Override // defpackage.AbstractC2356Wq2
    public void a(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onActive((CameraCaptureSession) ((RA0) c2668Zq2.q().O).P);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).a(c2668Zq2);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public void b(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 1:
                AbstractC8235ue.b((CameraCaptureSession.StateCallback) this.b, (CameraCaptureSession) ((RA0) c2668Zq2.q().O).P);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).b(c2668Zq2);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public void c(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onClosed((CameraCaptureSession) ((RA0) c2668Zq2.q().O).P);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).c(c2668Zq2);
                }
                break;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void d(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 0:
                synchronized (((C9183yA) this.b).a) {
                    try {
                        switch (AbstractC0094Ax.C(((C9183yA) this.b).l)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(AbstractC1329Mu.s(((C9183yA) this.b).l)));
                            case 3:
                            case 5:
                            case 6:
                                ((C9183yA) this.b).b();
                                break;
                        }
                        int i = ((C9183yA) this.b).l;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) ((RA0) c2668Zq2.q().O).P);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).d(c2668Zq2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void e(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 0:
                synchronized (((C9183yA) this.b).a) {
                    try {
                        switch (AbstractC0094Ax.C(((C9183yA) this.b).l)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(AbstractC1329Mu.s(((C9183yA) this.b).l)));
                            case 3:
                                C9183yA c9183yA = (C9183yA) this.b;
                                c9183yA.l = 5;
                                c9183yA.f = c2668Zq2;
                                if (c9183yA.g != null) {
                                    C1138Ky c1138Ky = c9183yA.i;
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
                                    if (!arrayList2.isEmpty()) {
                                        C9183yA c9183yA2 = (C9183yA) this.b;
                                        c9183yA2.e(c9183yA2.k(arrayList2));
                                    }
                                }
                                C9183yA c9183yA3 = (C9183yA) this.b;
                                c9183yA3.g(c9183yA3.g);
                                C9183yA c9183yA4 = (C9183yA) this.b;
                                ArrayList arrayList3 = c9183yA4.b;
                                if (!arrayList3.isEmpty()) {
                                    try {
                                        c9183yA4.e(arrayList3);
                                        arrayList3.clear();
                                    } catch (Throwable th) {
                                        arrayList3.clear();
                                        throw th;
                                    }
                                }
                                int i = ((C9183yA) this.b).l;
                                break;
                            case 5:
                                ((C9183yA) this.b).f = c2668Zq2;
                                int i2 = ((C9183yA) this.b).l;
                                break;
                            case 6:
                                c2668Zq2.i();
                                int i3 = ((C9183yA) this.b).l;
                                break;
                            default:
                                int i4 = ((C9183yA) this.b).l;
                                break;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) ((RA0) c2668Zq2.q().O).P);
                return;
            default:
                Iterator it3 = ((ArrayList) this.b).iterator();
                while (it3.hasNext()) {
                    ((AbstractC2356Wq2) it3.next()).e(c2668Zq2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void f(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 0:
                synchronized (((C9183yA) this.b).a) {
                    try {
                        if (AbstractC0094Ax.C(((C9183yA) this.b).l) == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: ".concat(AbstractC1329Mu.s(((C9183yA) this.b).l)));
                        }
                        int i = ((C9183yA) this.b).l;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) ((RA0) c2668Zq2.q().O).P);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).f(c2668Zq2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void g(C2668Zq2 c2668Zq2) {
        switch (this.a) {
            case 0:
                synchronized (((C9183yA) this.b).a) {
                    try {
                        C9183yA c9183yA = (C9183yA) this.b;
                        if (c9183yA.l == 1) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(AbstractC1329Mu.s(((C9183yA) this.b).l)));
                        }
                        c9183yA.b();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).g(c2668Zq2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public void h(C2668Zq2 c2668Zq2, Surface surface) {
        switch (this.a) {
            case 1:
                AbstractC7699se.a((CameraCaptureSession.StateCallback) this.b, (CameraCaptureSession) ((RA0) c2668Zq2.q().O).P, surface);
                break;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC2356Wq2) it.next()).h(c2668Zq2, surface);
                }
                break;
        }
    }

    public C8915xA(int i, List list) {
        Object c8320uy;
        this.a = i;
        switch (i) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(list);
                break;
            default:
                if (list.isEmpty()) {
                    c8320uy = new C8588vy();
                } else if (list.size() == 1) {
                    c8320uy = (CameraCaptureSession.StateCallback) list.get(0);
                } else {
                    c8320uy = new C8320uy(list);
                }
                this.b = c8320uy;
                break;
        }
    }
}
