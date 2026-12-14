package defpackage;

import android.os.Build;
import android.view.ViewGroup;
import com.getmaya.android.R;

/* JADX INFO: renamed from: nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6345nb implements InterfaceC0987Jm0 {
    public static boolean d = true;
    public final ViewGroup a;
    public final Object b = new Object();
    public VL2 c;

    public C6345nb(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @Override // defpackage.InterfaceC0987Jm0
    public final void a(C1091Km0 c1091Km0) {
        synchronized (this.b) {
            if (!c1091Km0.q) {
                c1091Km0.q = true;
                c1091Km0.b();
            }
        }
    }

    @Override // defpackage.InterfaceC0987Jm0
    public final C1091Km0 b() {
        InterfaceC1195Lm0 c1922Sm0;
        C1091Km0 c1091Km0;
        synchronized (this.b) {
            try {
                ViewGroup viewGroup = this.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    AbstractC6077mb.a(viewGroup);
                }
                if (i >= 29) {
                    c1922Sm0 = new C1714Qm0();
                } else if (d) {
                    try {
                        c1922Sm0 = new C1506Om0(this.a, new C5164jA(), new C4898iA());
                    } catch (Throwable unused) {
                        d = false;
                        c1922Sm0 = new C1922Sm0(c(this.a));
                    }
                } else {
                    c1922Sm0 = new C1922Sm0(c(this.a));
                }
                c1091Km0 = new C1091Km0(c1922Sm0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1091Km0;
    }

    public final X20 c(ViewGroup viewGroup) {
        VL2 vl2 = this.c;
        if (vl2 != null) {
            return vl2;
        }
        VL2 vl3 = new VL2(viewGroup.getContext());
        vl3.setClipChildren(false);
        vl3.setClipToPadding(false);
        vl3.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        viewGroup.addView(vl3);
        this.c = vl3;
        return vl3;
    }
}
