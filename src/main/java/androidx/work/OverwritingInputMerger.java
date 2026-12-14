package androidx.work;

import defpackage.C4182fW;
import defpackage.C6666om0;
import defpackage.OA0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "LOA0;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
public final class OverwritingInputMerger extends OA0 {
    @Override // defpackage.OA0
    public final C4182fW a(ArrayList arrayList) throws Throwable {
        C6666om0 c6666om0 = new C6666om0(15);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(Collections.unmodifiableMap(((C4182fW) it.next()).a));
        }
        c6666om0.J(linkedHashMap);
        C4182fW c4182fW = new C4182fW((HashMap) c6666om0.P);
        C4182fW.b(c4182fW);
        return c4182fW;
    }
}
