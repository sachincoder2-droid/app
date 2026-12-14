package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ZX1 implements InterfaceC3610dM2 {
    public final Application a;
    public final C3342cM2 b;
    public final Bundle c;
    public final C6825pN0 d;
    public final U70 e;

    public ZX1(Application application, YX1 yx1, Bundle bundle) {
        C3342cM2 c3342cM2;
        this.e = yx1.b();
        this.d = yx1.f();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (C3342cM2.c == null) {
                C3342cM2.c = new C3342cM2(application);
            }
            c3342cM2 = C3342cM2.c;
        } else {
            c3342cM2 = new C3342cM2(null);
        }
        this.b = c3342cM2;
    }

    @Override // defpackage.InterfaceC3610dM2
    public final AbstractC2807aM2 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // defpackage.InterfaceC3610dM2
    public final AbstractC2807aM2 b(Class cls, C1184Lj1 c1184Lj1) {
        C8770wd3 c8770wd3 = C8770wd3.k0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1184Lj1.O;
        String str = (String) linkedHashMap.get(c8770wd3);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(AbstractC6756p63.a) == null || linkedHashMap.get(AbstractC6756p63.b) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C3342cM2.d);
        boolean zIsAssignableFrom = AbstractC1673Qc.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? AbstractC2854aY1.a(cls, AbstractC2854aY1.b) : AbstractC2854aY1.a(cls, AbstractC2854aY1.a);
        if (constructorA == null) {
            return this.b.b(cls, c1184Lj1);
        }
        return (!zIsAssignableFrom || application == null) ? AbstractC2854aY1.b(cls, constructorA, AbstractC6756p63.b(c1184Lj1)) : AbstractC2854aY1.b(cls, constructorA, application, AbstractC6756p63.b(c1184Lj1));
    }

    public final AbstractC2807aM2 d(Class cls, String str) {
        C6825pN0 c6825pN0 = this.d;
        if (c6825pN0 == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC1673Qc.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? AbstractC2854aY1.a(cls, AbstractC2854aY1.b) : AbstractC2854aY1.a(cls, AbstractC2854aY1.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            if (C3877eM2.a == null) {
                C3877eM2.a = new C3877eM2();
            }
            return C3877eM2.a.a(cls);
        }
        U70 u70 = this.e;
        Bundle bundle = this.c;
        Bundle bundleA = u70.a(str);
        Class[] clsArr = RX1.f;
        RX1 rx1B = AbstractC4505gh3.b(bundleA, bundle);
        SX1 sx1 = new SX1(str, rx1B);
        sx1.c(u70, c6825pN0);
        AbstractC7450rh3.d(u70, c6825pN0);
        AbstractC2807aM2 abstractC2807aM2B = (!zIsAssignableFrom || application == null) ? AbstractC2854aY1.b(cls, constructorA, rx1B) : AbstractC2854aY1.b(cls, constructorA, application, rx1B);
        abstractC2807aM2B.a(sx1);
        return abstractC2807aM2B;
    }

    public final void e(AbstractC2807aM2 abstractC2807aM2) {
        C6825pN0 c6825pN0 = this.d;
        if (c6825pN0 != null) {
            AbstractC7450rh3.a(abstractC2807aM2, this.e, c6825pN0);
        }
    }
}
