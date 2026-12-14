package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: j42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5137j42 implements Iterable, TE0 {
    public final LinkedHashMap O = new LinkedHashMap();
    public boolean P;
    public boolean Q;

    public final boolean d(C8352v42 c8352v42) {
        return this.O.containsKey(c8352v42);
    }

    public final Object e(C8352v42 c8352v42) {
        Object obj = this.O.get(c8352v42);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + c8352v42 + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5137j42)) {
            return false;
        }
        C5137j42 c5137j42 = (C5137j42) obj;
        return AbstractC2894ag3.b(this.O, c5137j42.O) && this.P == c5137j42.P && this.Q == c5137j42.Q;
    }

    public final void f(C8352v42 c8352v42, Object obj) {
        boolean z = obj instanceof I0;
        LinkedHashMap linkedHashMap = this.O;
        if (!z || !linkedHashMap.containsKey(c8352v42)) {
            linkedHashMap.put(c8352v42, obj);
            return;
        }
        I0 i0 = (I0) linkedHashMap.get(c8352v42);
        I0 i1 = (I0) obj;
        String str = i1.a;
        if (str == null) {
            str = i0.a;
        }
        InterfaceC0347Di0 interfaceC0347Di0 = i1.b;
        if (interfaceC0347Di0 == null) {
            interfaceC0347Di0 = i0.b;
        }
        linkedHashMap.put(c8352v42, new I0(str, interfaceC0347Di0));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.Q) + AbstractC7055qD2.i(this.O.hashCode() * 31, 31, this.P);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.O.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.P) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.Q) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.O.entrySet()) {
            C8352v42 c8352v42 = (C8352v42) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(c8352v42.a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC8785wg3.e(this) + "{ " + ((Object) sb) + " }";
    }
}
