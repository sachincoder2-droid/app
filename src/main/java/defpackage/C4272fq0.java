package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: fq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4272fq0 {
    public static final C4272fq0 a = new C4272fq0();
    public static final C8791wi b = new C8791wi();

    public final synchronized ArrayList a(long j) {
        ArrayList arrayList;
        C8791wi c8791wi = b;
        arrayList = new ArrayList();
        for (Object obj : c8791wi) {
            if (((C4004eq0) obj).b >= j) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
