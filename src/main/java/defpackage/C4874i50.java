package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: i50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4874i50 {
    public final C8791wi a;

    public C4874i50(int i) {
        switch (i) {
            case 2:
                this.a = new C8791wi();
                break;
            default:
                this.a = new C8791wi();
                break;
        }
    }

    public synchronized long a() {
        Long l;
        Set set = AbstractC8705wO1.a;
        l = (Long) AbstractC6552oM.T(AbstractC6552oM.m0(5, AbstractC6552oM.q0(this.a)));
        return l != null ? AbstractC9316yf3.j(((long) Math.ceil((l.longValue() * 1.5d) / 250)) * 250, 2000L, 5000L) : 2000L;
    }

    public C4874i50(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        this.a = new C8791wi(AbstractC6552oM.m0(5, arrayList));
    }
}
