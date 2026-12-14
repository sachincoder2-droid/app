package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: renamed from: Ll1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1192Ll1 implements InterfaceC6289nN0, InterfaceC4413gM2, InterfaceC2350Wp0, YX1 {
    public final Context O;
    public AbstractC2439Xl1 P;
    public final Bundle Q;
    public EnumC3344cN0 R;
    public final C1711Ql1 S;
    public final String T;
    public final Bundle U;
    public final C6825pN0 V = new C6825pN0(this);
    public final C7416rb W = new C7416rb(this);
    public boolean X;
    public EnumC3344cN0 Y;
    public final ZX1 Z;

    public C1192Ll1(Context context, AbstractC2439Xl1 abstractC2439Xl1, Bundle bundle, EnumC3344cN0 enumC3344cN0, C1711Ql1 c1711Ql1, String str, Bundle bundle2) {
        this.O = context;
        this.P = abstractC2439Xl1;
        this.Q = bundle;
        this.R = enumC3344cN0;
        this.S = c1711Ql1;
        this.T = str;
        this.U = bundle2;
        C3208br2 c3208br2 = new C3208br2(new QA0(this, 17));
        this.Y = EnumC3344cN0.P;
        this.Z = (ZX1) c3208br2.getValue();
    }

    @Override // defpackage.YX1
    public final U70 b() {
        return (U70) this.W.R;
    }

    @Override // defpackage.InterfaceC2350Wp0
    public final InterfaceC3610dM2 c() {
        return this.Z;
    }

    @Override // defpackage.InterfaceC2350Wp0
    public final P63 d() {
        C1184Lj1 c1184Lj1 = new C1184Lj1();
        Context context = this.O;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            c1184Lj1.C(C3342cM2.d, application);
        }
        c1184Lj1.C(AbstractC6756p63.a, this);
        c1184Lj1.C(AbstractC6756p63.b, this);
        Bundle bundleG = g();
        if (bundleG != null) {
            c1184Lj1.C(AbstractC6756p63.c, bundleG);
        }
        return c1184Lj1;
    }

    @Override // defpackage.InterfaceC4413gM2
    public final C4145fM2 e() {
        if (!this.X) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.V.d == EnumC3344cN0.O) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        C1711Ql1 c1711Ql1 = this.S;
        if (c1711Ql1 == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        }
        LinkedHashMap linkedHashMap = c1711Ql1.b;
        String str = this.T;
        C4145fM2 c4145fM2 = (C4145fM2) linkedHashMap.get(str);
        if (c4145fM2 != null) {
            return c4145fM2;
        }
        C4145fM2 c4145fM3 = new C4145fM2();
        linkedHashMap.put(str, c4145fM3);
        return c4145fM3;
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj == null || !(obj instanceof C1192Ll1)) {
            return false;
        }
        C1192Ll1 c1192Ll1 = (C1192Ll1) obj;
        if (!AbstractC2894ag3.b(this.T, c1192Ll1.T) || !AbstractC2894ag3.b(this.P, c1192Ll1.P) || !AbstractC2894ag3.b(this.V, c1192Ll1.V) || !AbstractC2894ag3.b((U70) this.W.R, (U70) c1192Ll1.W.R)) {
            return false;
        }
        Bundle bundle = this.Q;
        Bundle bundle2 = c1192Ll1.Q;
        if (!AbstractC2894ag3.b(bundle, bundle2)) {
            if (bundle == null || (setKeySet = bundle.keySet()) == null) {
                return false;
            }
            Set<String> set = setKeySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    if (!AbstractC2894ag3.b(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC6289nN0
    public final C6825pN0 f() {
        return this.V;
    }

    public final Bundle g() {
        Bundle bundle = this.Q;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    public final void h(EnumC3344cN0 enumC3344cN0) {
        this.Y = enumC3344cN0;
        i();
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.P.hashCode() + (this.T.hashCode() * 31);
        Bundle bundle = this.Q;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return ((U70) this.W.R).hashCode() + ((this.V.hashCode() + (iHashCode * 31)) * 31);
    }

    public final void i() {
        if (!this.X) {
            C7416rb c7416rb = this.W;
            c7416rb.v();
            this.X = true;
            if (this.S != null) {
                AbstractC6756p63.c(this);
            }
            c7416rb.w(this.U);
        }
        int iOrdinal = this.R.ordinal();
        int iOrdinal2 = this.Y.ordinal();
        C6825pN0 c6825pN0 = this.V;
        if (iOrdinal < iOrdinal2) {
            c6825pN0.g(this.R);
        } else {
            c6825pN0.g(this.Y);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1192Ll1.class.getSimpleName());
        sb.append("(" + this.T + ')');
        sb.append(" destination=");
        sb.append(this.P);
        return sb.toString();
    }
}
