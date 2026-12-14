package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: tH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7871tH {
    public final int a;
    public final Method b;

    public C7871tH(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7871tH)) {
            return false;
        }
        C7871tH c7871tH = (C7871tH) obj;
        return this.a == c7871tH.a && this.b.getName().equals(c7871tH.b.getName());
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.a * 31);
    }
}
