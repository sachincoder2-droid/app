package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Ql1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1711Ql1 extends AbstractC2807aM2 {
    public static final C1607Pl1 c = new C1607Pl1();
    public final LinkedHashMap b = new LinkedHashMap();

    @Override // defpackage.AbstractC2807aM2
    public final void c() {
        LinkedHashMap linkedHashMap = this.b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((C4145fM2) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
