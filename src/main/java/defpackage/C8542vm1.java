package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: vm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8542vm1 {
    public static final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(AbstractC8274um1 abstractC8274um1) {
        String strD = AbstractC4887i73.d(abstractC8274um1.getClass());
        if (strD.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        LinkedHashMap linkedHashMap = this.a;
        AbstractC8274um1 abstractC8274um2 = (AbstractC8274um1) linkedHashMap.get(strD);
        if (AbstractC2894ag3.b(abstractC8274um2, abstractC8274um1)) {
            return;
        }
        boolean z = false;
        if (abstractC8274um2 != null && abstractC8274um2.b) {
            z = true;
        }
        if (!(!z)) {
            throw new IllegalStateException(("Navigator " + abstractC8274um1 + " is replacing an already attached " + abstractC8274um2).toString());
        }
        if (!abstractC8274um1.b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + abstractC8274um1 + " is already attached to another NavController").toString());
    }

    public final AbstractC8274um1 b(String str) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        AbstractC8274um1 abstractC8274um1 = (AbstractC8274um1) this.a.get(str);
        if (abstractC8274um1 != null) {
            return abstractC8274um1;
        }
        throw new IllegalStateException(AbstractC6079mb1.e("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
