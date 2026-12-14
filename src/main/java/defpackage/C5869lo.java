package defpackage;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: renamed from: lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5869lo extends AbstractC2807aM2 {
    public final String b = "SaveableStateHolder_BackStackEntryKey";
    public final UUID c;
    public WeakReference d;

    public C5869lo(RX1 rx1) {
        Object obj;
        LinkedHashMap linkedHashMap = rx1.a;
        try {
            obj = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            AbstractC9355yo2.m(rx1.c.remove("SaveableStateHolder_BackStackEntryKey"));
            rx1.d.remove("SaveableStateHolder_BackStackEntryKey");
            obj = null;
        }
        UUID uuidRandomUUID = (UUID) obj;
        if (uuidRandomUUID == null) {
            uuidRandomUUID = UUID.randomUUID();
            rx1.b(uuidRandomUUID, this.b);
        }
        this.c = uuidRandomUUID;
    }

    @Override // defpackage.AbstractC2807aM2
    public final void c() {
        WeakReference weakReference = this.d;
        if (weakReference == null) {
            weakReference = null;
        }
        HX1 hx1 = (HX1) weakReference.get();
        if (hx1 != null) {
            hx1.f(this.c);
        }
        WeakReference weakReference2 = this.d;
        (weakReference2 != null ? weakReference2 : null).clear();
    }
}
