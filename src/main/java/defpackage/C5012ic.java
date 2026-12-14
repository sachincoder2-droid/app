package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5012ic extends AbstractC3381cW1 implements InterfaceC7917tS1, InterfaceC2846aW1 {
    public final boolean Q;
    public final float R;
    public final InterfaceC2232Vl2 S;
    public final InterfaceC2232Vl2 T;
    public final ViewGroup U;
    public ZV1 V;
    public final C9126xy1 W;
    public final C9126xy1 X;
    public long Y;
    public int Z;
    public final C8864x a0;

    public C5012ic(boolean z, float f, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, ViewGroup viewGroup) {
        super(interfaceC6123mk2, z);
        this.Q = z;
        this.R = f;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = viewGroup;
        H53 h53 = H53.Y;
        this.W = T03.h(null, h53);
        this.X = T03.h(Boolean.TRUE, h53);
        this.Y = 0L;
        this.Z = -1;
        this.a0 = new C8864x(this, 5);
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void b() {
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void c() {
        ZV1 zv1 = this.V;
        if (zv1 != null) {
            p0();
            RA0 ra0 = zv1.R;
            C3114bW1 c3114bW1 = (C3114bW1) ((LinkedHashMap) ra0.P).get(this);
            if (c3114bW1 != null) {
                c3114bW1.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) ra0.P;
                C3114bW1 c3114bW2 = (C3114bW1) linkedHashMap.get(this);
                if (c3114bW2 != null) {
                }
                linkedHashMap.remove(this);
                zv1.Q.add(c3114bW1);
            }
        }
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void d() {
        ZV1 zv1 = this.V;
        if (zv1 != null) {
            p0();
            RA0 ra0 = zv1.R;
            C3114bW1 c3114bW1 = (C3114bW1) ((LinkedHashMap) ra0.P).get(this);
            if (c3114bW1 != null) {
                c3114bW1.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) ra0.P;
                C3114bW1 c3114bW2 = (C3114bW1) linkedHashMap.get(this);
                if (c3114bW2 != null) {
                }
                linkedHashMap.remove(this);
                zv1.Q.add(c3114bW1);
            }
        }
    }

    @Override // defpackage.InterfaceC2702Zz0
    public final void g(JI0 ji0) {
        int iV;
        float fC;
        this.Y = ji0.O.d();
        float f = this.R;
        if (Float.isNaN(f)) {
            iV = AbstractC7404rY0.l(XV1.a(ji0, this.Q, ji0.O.d()));
        } else {
            iV = ji0.O.V(f);
        }
        this.Z = iV;
        long j = ((C8427vM) this.S.getValue()).a;
        float f2 = ((OV1) this.T.getValue()).d;
        ji0.b();
        if (Float.isNaN(f)) {
            fC = XV1.a(ji0, this.O, ji0.O.d());
        } else {
            fC = ji0.C(f);
        }
        this.P.j(ji0, fC, j);
        InterfaceC3024bA interfaceC3024bAT = ji0.O.P.t();
        ((Boolean) this.X.getValue()).booleanValue();
        C3114bW1 c3114bW1 = (C3114bW1) this.W.getValue();
        if (c3114bW1 != null) {
            c3114bW1.e(f2, ji0.O.d(), j);
            Canvas canvas = R9.a;
            c3114bW1.draw(((Q9) interfaceC3024bAT).a);
        }
    }

    @Override // defpackage.InterfaceC2846aW1
    public final void p0() {
        this.W.setValue(null);
    }
}
