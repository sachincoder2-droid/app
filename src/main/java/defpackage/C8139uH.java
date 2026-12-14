package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: uH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8139uH {
    public static final C8139uH c = new C8139uH();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, C7871tH c7871tH, EnumC3077bN0 enumC3077bN0, Class cls) {
        EnumC3077bN0 enumC3077bN1 = (EnumC3077bN0) map.get(c7871tH);
        if (enumC3077bN1 == null || enumC3077bN0 == enumC3077bN1) {
            if (enumC3077bN1 == null) {
                map.put(c7871tH, enumC3077bN0);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c7871tH.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC3077bN1 + ", new value " + enumC3077bN0);
    }

    public final C7603sH a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            C7603sH c7603sHA = (C7603sH) map2.get(superclass);
            if (c7603sHA == null) {
                c7603sHA = a(superclass, null);
            }
            map.putAll(c7603sHA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C7603sH c7603sHA2 = (C7603sH) map2.get(cls2);
            if (c7603sHA2 == null) {
                c7603sHA2 = a(cls2, null);
            }
            for (Map.Entry entry : c7603sHA2.b.entrySet()) {
                b(map, (C7871tH) entry.getKey(), (EnumC3077bN0) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            InterfaceC2675Zs1 interfaceC2675Zs1 = (InterfaceC2675Zs1) method.getAnnotation(InterfaceC2675Zs1.class);
            if (interfaceC2675Zs1 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!InterfaceC6289nN0.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                EnumC3077bN0 enumC3077bN0Value = interfaceC2675Zs1.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC3077bN0.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC3077bN0Value != EnumC3077bN0.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C7871tH(i, method), enumC3077bN0Value, cls);
                z = true;
            }
        }
        C7603sH c7603sH = new C7603sH(map);
        map2.put(cls, c7603sH);
        this.b.put(cls, Boolean.valueOf(z));
        return c7603sH;
    }
}
