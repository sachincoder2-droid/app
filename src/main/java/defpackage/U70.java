package defpackage;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class U70 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final Object d;
    public Object e;
    public Object f;

    public U70(I i) {
        this.d = i;
        this.e = new HashMap();
    }

    public Bundle a(String str) {
        if (!this.b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = (Bundle) this.e;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = (Bundle) this.e;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.e;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.e = null;
        }
        return bundle2;
    }

    public void b(C3229bx c3229bx, boolean z) {
        if (!this.a) {
            if (c3229bx != null) {
                c3229bx.c(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        boolean z2 = this.b;
        C1807Rj1 c1807Rj1 = (C1807Rj1) this.e;
        if (!z2) {
            if (AbstractC3672db3.g()) {
                c1807Rj1.h(0);
            } else {
                c1807Rj1.i(0);
            }
            if (c3229bx != null) {
                c3229bx.c(new C0098Ay("Camera is not active."));
                return;
            }
            return;
        }
        this.c = z;
        ((C8316ux) this.d).d(z);
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        if (AbstractC3672db3.g()) {
            c1807Rj1.h(numValueOf);
        } else {
            c1807Rj1.i(numValueOf);
        }
        C3229bx c3229bx2 = (C3229bx) this.f;
        if (c3229bx2 != null) {
            c3229bx2.c(new C0098Ay("There is a new enableTorch being set"));
        }
        this.f = c3229bx;
    }

    public XX1 c() {
        String str;
        XX1 xx1;
        Iterator it = ((DX1) this.d).iterator();
        do {
            C9545zX1 c9545zX1 = (C9545zX1) it;
            if (!c9545zX1.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c9545zX1.next();
            str = (String) entry.getKey();
            xx1 = (XX1) entry.getValue();
        } while (!AbstractC2894ag3.b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return xx1;
    }

    public void d(C6825pN0 c6825pN0) {
        if (!(!this.a)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        c6825pN0.a(new C9138y1(this, 4));
        this.a = true;
    }

    public void e(String str, XX1 xx1) {
        Object obj;
        DX1 dx1 = (DX1) this.d;
        AX1 ax1D = dx1.d(str);
        if (ax1D != null) {
            obj = ax1D.P;
        } else {
            AX1 ax1 = new AX1(str, xx1);
            dx1.R++;
            AX1 ax2 = dx1.P;
            if (ax2 == null) {
                dx1.O = ax1;
                dx1.P = ax1;
            } else {
                ax2.Q = ax1;
                ax1.R = ax2;
                dx1.P = ax1;
            }
            obj = null;
        }
        if (((XX1) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public void f() {
        if (!this.c) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        C5762lP1 c5762lP1 = (C5762lP1) this.f;
        if (c5762lP1 == null) {
            c5762lP1 = new C5762lP1(this);
        }
        this.f = c5762lP1;
        try {
            C3608dM0.class.getDeclaredConstructor(null);
            C5762lP1 c5762lP2 = (C5762lP1) this.f;
            if (c5762lP2 != null) {
                c5762lP2.a.add(C3608dM0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + C3608dM0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public U70() {
        this.d = new DX1();
        this.c = true;
    }

    public U70(C8316ux c8316ux, C9124xy c9124xy) {
        this.d = c8316ux;
        this.a = AbstractC6230n83.f(new O2(c9124xy, 5));
        this.e = new C1807Rj1(0);
        c8316ux.a(new C5637kx(this, 1));
    }
}
