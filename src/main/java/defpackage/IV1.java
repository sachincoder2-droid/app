package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class IV1 {
    public static final LQ1 d = new LQ1("[A-Za-z0-9_-]{1,64}");
    public static final LQ1 e = new LQ1("[A-Za-z0-9_-]{0,32}");
    public final int a = 64;
    public final long b = 1800000;
    public final LinkedHashMap c = new LinkedHashMap();

    public final synchronized void a(long j, String str) {
        Long lK;
        try {
            this.c.clear();
            if (str != null && str.length() != 0) {
                Iterator it = AbstractC5868ln2.d0(str, new char[]{';'}, 0, 6).iterator();
                while (it.hasNext()) {
                    List listD0 = AbstractC5868ln2.d0((String) it.next(), new char[]{'|'}, 0, 6);
                    if (listD0.size() == 3 && ((CharSequence) listD0.get(0)).length() != 0 && d.e((CharSequence) listD0.get(0)) && e.e((CharSequence) listD0.get(1)) && (lK = AbstractC7743sn2.k((String) listD0.get(2))) != null) {
                        this.c.put(listD0.get(0), new HV1(lK.longValue(), (String) listD0.get(1)));
                    }
                }
                b(j);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(long j) {
        LinkedHashMap linkedHashMap = this.c;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            long j2 = j - ((HV1) entry.getValue()).b;
            long j3 = this.b;
            if (j2 > j3 || ((HV1) entry.getValue()).b > j3 + j) {
                it.remove();
            }
        }
        while (linkedHashMap.size() > this.a) {
            linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
        }
    }
}
