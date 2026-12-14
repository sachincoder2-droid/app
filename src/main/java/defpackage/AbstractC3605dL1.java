package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: renamed from: dL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3605dL1 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(EnumC3337cL1.O, 0);
        map.put(EnumC3337cL1.P, 1);
        map.put(EnumC3337cL1.Q, 2);
        for (EnumC3337cL1 enumC3337cL1 : map.keySet()) {
            a.append(((Integer) b.get(enumC3337cL1)).intValue(), enumC3337cL1);
        }
    }

    public static int a(EnumC3337cL1 enumC3337cL1) {
        Integer num = (Integer) b.get(enumC3337cL1);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC3337cL1);
    }

    public static EnumC3337cL1 b(int i) {
        EnumC3337cL1 enumC3337cL1 = (EnumC3337cL1) a.get(i);
        if (enumC3337cL1 != null) {
            return enumC3337cL1;
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("Unknown Priority for value ", i));
    }
}
