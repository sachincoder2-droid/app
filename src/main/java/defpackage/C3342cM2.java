package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: cM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3342cM2 extends C3877eM2 {
    public static C3342cM2 c;
    public static final GD0 d = new GD0(16);
    public final Application b;

    public C3342cM2(Application application) {
        this.b = application;
    }

    public static AbstractC2807aM2 d(Class cls, Application application) {
        if (!AbstractC1673Qc.class.isAssignableFrom(cls)) {
            return AbstractC9321yg3.a(cls);
        }
        try {
            return (AbstractC2807aM2) cls.getConstructor(Application.class).newInstance(application);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    @Override // defpackage.C3877eM2, defpackage.InterfaceC3610dM2
    public final AbstractC2807aM2 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.C3877eM2, defpackage.InterfaceC3610dM2
    public final AbstractC2807aM2 b(Class cls, C1184Lj1 c1184Lj1) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) ((LinkedHashMap) c1184Lj1.O).get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC1673Qc.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return AbstractC9321yg3.a(cls);
    }
}
