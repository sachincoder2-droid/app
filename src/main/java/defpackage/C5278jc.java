package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5278jc extends AbstractC4452gW1 implements InterfaceC2846aW1 {
    public ZV1 l0;
    public C3114bW1 m0;

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        ZV1 zv1 = this.l0;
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

    @Override // defpackage.AbstractC4452gW1
    public final void Q0(BK1 bk1, long j, float f) {
        ZV1 zv1A = this.l0;
        if (zv1A == null) {
            zv1A = AbstractC5522kW1.a(AbstractC5522kW1.b((View) AbstractC3974ei3.a(this, AndroidCompositionLocals_androidKt.f)));
            this.l0 = zv1A;
        }
        C3114bW1 c3114bW1A = zv1A.a(this);
        c3114bW1A.b(bk1, this.c0, j, AbstractC7404rY0.l(f), this.e0.a(), ((OV1) this.f0.a()).d, new C8864x(this, 6));
        this.m0 = c3114bW1A;
        B53.a(this);
    }

    @Override // defpackage.AbstractC4452gW1
    public final void R0(InterfaceC2990b30 interfaceC2990b30) {
        InterfaceC3024bA interfaceC3024bAT = interfaceC2990b30.H().t();
        C3114bW1 c3114bW1 = this.m0;
        if (c3114bW1 != null) {
            c3114bW1.e(((OV1) this.f0.a()).d, this.i0, this.e0.a());
            Canvas canvas = R9.a;
            c3114bW1.draw(((Q9) interfaceC3024bAT).a);
        }
    }

    @Override // defpackage.AbstractC4452gW1
    public final void T0(BK1 bk1) {
        C3114bW1 c3114bW1 = this.m0;
        if (c3114bW1 != null) {
            c3114bW1.d();
        }
    }

    @Override // defpackage.InterfaceC2846aW1
    public final void p0() {
        this.m0 = null;
        B53.a(this);
    }
}
