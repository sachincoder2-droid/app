package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class VM1 {
    public static final VM1 O;
    public static final /* synthetic */ VM1[] P;

    static {
        VM1 vm1 = new VM1("DEFAULT", 0);
        O = vm1;
        VM1 vm2 = new VM1("UNMETERED_ONLY", 1);
        VM1 vm3 = new VM1("UNMETERED_OR_DAILY", 2);
        VM1 vm4 = new VM1("FAST_IF_RADIO_AWAKE", 3);
        VM1 vm5 = new VM1("NEVER", 4);
        VM1 vm6 = new VM1("UNRECOGNIZED", 5);
        P = new VM1[]{vm1, vm2, vm3, vm4, vm5, vm6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, vm1);
        sparseArray.put(1, vm2);
        sparseArray.put(2, vm3);
        sparseArray.put(3, vm4);
        sparseArray.put(4, vm5);
        sparseArray.put(-1, vm6);
    }

    public static VM1 valueOf(String str) {
        return (VM1) Enum.valueOf(VM1.class, str);
    }

    public static VM1[] values() {
        return (VM1[]) P.clone();
    }
}
