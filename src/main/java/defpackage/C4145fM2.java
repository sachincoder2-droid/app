package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: fM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4145fM2 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2807aM2) it.next()).b();
        }
        linkedHashMap.clear();
    }
}
