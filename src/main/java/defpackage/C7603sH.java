package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7603sH {
    public final HashMap a = new HashMap();
    public final Map b;

    public C7603sH(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC3077bN0 enumC3077bN0 = (EnumC3077bN0) entry.getValue();
            List arrayList = (List) this.a.get(enumC3077bN0);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(enumC3077bN0, arrayList);
            }
            arrayList.add((C7871tH) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C7871tH c7871tH = (C7871tH) list.get(size);
                c7871tH.getClass();
                try {
                    int i = c7871tH.a;
                    Method method = c7871tH.b;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, interfaceC6289nN0);
                    } else if (i == 2) {
                        method.invoke(obj, interfaceC6289nN0, enumC3077bN0);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
