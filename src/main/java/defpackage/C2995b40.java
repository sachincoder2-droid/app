package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: b40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2995b40 implements InterfaceC2727a40 {
    public final DynamicRangeProfiles a;

    public C2995b40(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            W30 w30B = X30.b(jLongValue);
            Re3.e(w30B, "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            hashSet.add(w30B);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.InterfaceC2727a40
    public final Set a() {
        return d(this.a.getSupportedProfiles());
    }

    @Override // defpackage.InterfaceC2727a40
    public final Set b(W30 w30) {
        Long lA = X30.a(w30, this.a);
        Re3.b("DynamicRange is not supported: " + w30, lA != null);
        return d(this.a.getProfileCaptureRequestConstraints(lA.longValue()));
    }

    @Override // defpackage.InterfaceC2727a40
    public final DynamicRangeProfiles c() {
        return this.a;
    }
}
