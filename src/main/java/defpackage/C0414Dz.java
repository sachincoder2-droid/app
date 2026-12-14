package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: Dz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0414Dz {
    public final ArrayList a = new ArrayList();

    public C0414Dz(LinkedHashSet linkedHashSet) {
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            this.a.add(((InterfaceC1657Py) it.next()).h().e());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0414Dz) {
            return this.a.equals(((C0414Dz) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 53;
    }
}
