package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Mx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1341Mx implements InterfaceC1905Si, InterfaceC2148Uq2 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C1341Mx(int i, Object obj, Object obj2) {
        this.P = obj;
        this.Q = obj2;
        this.O = i;
    }

    @Override // defpackage.InterfaceC1905Si
    /* JADX INFO: renamed from: apply */
    public InterfaceFutureC7364rO0 mo2apply(Object obj) {
        int i;
        InterfaceC1446Nx0 interfaceC1446Nx0;
        C1757Qx c1757Qx = (C1757Qx) this.P;
        c1757Qx.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((List) this.Q).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C8316ux c8316ux = c1757Qx.c;
            if (!zHasNext) {
                c8316ux.p(arrayList2);
                return Z03.b(arrayList);
            }
            C6504oA c6504oA = (C6504oA) it.next();
            C6236nA c6236nA = new C6236nA(c6504oA);
            InterfaceC5909ly interfaceC5909ly = null;
            int i2 = c6504oA.c;
            if (i2 == 5) {
                C7942tY2 c7942tY2 = c8316ux.Y;
                if (!c7942tY2.d && !c7942tY2.c) {
                    try {
                        interfaceC1446Nx0 = (InterfaceC1446Nx0) c7942tY2.b.a();
                    } catch (NoSuchElementException unused) {
                        interfaceC1446Nx0 = null;
                    }
                    if (interfaceC1446Nx0 != null) {
                        C7942tY2 c7942tY3 = c8316ux.Y;
                        c7942tY3.getClass();
                        Image imageL = interfaceC1446Nx0.L();
                        ImageWriter imageWriter = c7942tY3.j;
                        if (imageWriter != null && imageL != null) {
                            try {
                                imageWriter.queueInputImage(imageL);
                                InterfaceC9389yx0 interfaceC9389yx0P = interfaceC1446Nx0.p();
                                if (interfaceC9389yx0P instanceof C6177my) {
                                    interfaceC5909ly = ((C6177my) interfaceC9389yx0P).a;
                                }
                            } catch (IllegalStateException e) {
                                e.getMessage();
                            }
                        }
                    }
                }
            }
            if (interfaceC5909ly != null) {
                c6236nA.h = interfaceC5909ly;
            } else {
                if (c1757Qx.a != 3 || c1757Qx.e) {
                    i = (i2 == -1 || i2 == 5) ? 2 : -1;
                } else {
                    i = 4;
                }
                if (i != -1) {
                    c6236nA.c = i;
                }
            }
            C1909Sj c1909Sj = c1757Qx.d;
            if (c1909Sj.b && this.O == 0 && c1909Sj.a) {
                C2911ak1 c2911ak1G = C2911ak1.g();
                c2911ak1G.p(C3500cy.N(CaptureRequest.CONTROL_AE_MODE), 3);
                c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
            }
            arrayList.add(Kf3.i(new C1445Nx(0, c1757Qx, c6236nA)));
            arrayList2.add(c6236nA.d());
        }
    }

    @Override // defpackage.InterfaceC2148Uq2
    public Object b() {
        ((GI2) this.P).d.a((C0674Gm) this.Q, this.O + 1, false);
        return null;
    }
}
