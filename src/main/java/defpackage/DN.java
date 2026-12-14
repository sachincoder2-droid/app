package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DN implements LM1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ DN(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.LM1
    public final Object get() {
        switch (this.a) {
            case 0:
                String str = (String) this.b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new C9464zD0("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e) {
                    throw new C9464zD0(AbstractC6079mb1.e("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new C9464zD0(AbstractC6079mb1.e("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new C9464zD0(AbstractC1329Mu.h("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new C9464zD0(AbstractC1329Mu.h("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) this.b;
            default:
                return new C4564gw0((C1678Qd0) this.b);
        }
    }
}
