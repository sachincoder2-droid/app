package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: wo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8819wo2 {
    public static final C7057qE0 f = new C7057qE0(13);
    public static volatile C8819wo2 g;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public C8819wo2(File file) {
        this.c = file;
        this.d = new Object();
        this.e = new ArrayList();
    }

    public static void a(C8819wo2 c8819wo2, String str, String str2, boolean z, String str3, String str4) {
        Long l;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c8819wo2.d) {
            try {
                c8819wo2.d();
                Iterator it = ((ArrayList) c8819wo2.e).iterator();
                if (it.hasNext()) {
                    Long lValueOf = Long.valueOf(((C8283uo2) it.next()).a);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((C8283uo2) it.next()).a);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                    l = lValueOf;
                } else {
                    l = null;
                }
                long jLongValue = l != null ? l.longValue() : 0L;
                ((ArrayList) c8819wo2.e).add(new C8283uo2(jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1, jCurrentTimeMillis, AbstractC5868ln2.p0(60, AbstractC5868ln2.s0(str).toString()), str2, z, AbstractC5868ln2.p0(200, AbstractC5868ln2.s0(str3.replace('\n', ' ')).toString()), str4));
                c8819wo2.e = new ArrayList(C7057qE0.v((ArrayList) c8819wo2.e, jCurrentTimeMillis));
                c8819wo2.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int b(List list) {
        int size;
        if (!list.isEmpty()) {
            int size2 = list.size();
            List list2 = (List) this.c;
            if (size2 <= list2.size() && (size = list2.size() - list.size()) >= 0) {
                int i = 0;
                while (true) {
                    int size3 = list.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        if (!AbstractC2894ag3.b(list2.get(i + i2), list.get(i2))) {
                            if (i != size) {
                                i++;
                            }
                        }
                    }
                    return i;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public C5329jn c(EnumC4259fn enumC4259fn, String str, int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = (int[]) this.d;
            if (i <= iArr.length - 1) {
                i2 = iArr[i];
            } else {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        return new C5329jn(enumC4259fn, str, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public void d() {
        if (this.a) {
            return;
        }
        this.a = true;
        C3440cj c3440cjB = X53.b((File) this.c, C0653Gg2.o0);
        this.b = X53.e(c3440cjB);
        Long lValueOf = null;
        String str = c3440cjB.a;
        List<C8283uo2> listJ = str != null ? C7057qE0.j(str) : null;
        if (listJ == null) {
            listJ = Q50.O;
        }
        HashSet hashSet = new HashSet(listJ.size() * 2);
        Iterator it = listJ.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((C8283uo2) it.next()).a);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((C8283uo2) it.next()).a);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
        ?? arrayList = new ArrayList(listJ.size());
        boolean z = false;
        for (C8283uo2 c8283uo2 : listJ) {
            if (hashSet.add(Long.valueOf(c8283uo2.a))) {
                arrayList.add(c8283uo2);
            } else {
                jLongValue++;
                hashSet.add(Long.valueOf(jLongValue));
                arrayList.add(new C8283uo2(jLongValue, c8283uo2.b, c8283uo2.c, c8283uo2.d, c8283uo2.e, c8283uo2.f, c8283uo2.g));
                z = true;
            }
        }
        if (!z) {
            arrayList = listJ;
        }
        this.e = new ArrayList((Collection) arrayList);
        if (arrayList != listJ) {
            e();
        }
    }

    public void e() {
        boolean z = this.b;
        boolean zIsEmpty = ((ArrayList) this.e).isEmpty();
        if (z && zIsEmpty) {
            return;
        }
        ArrayList<C8283uo2> arrayList = (ArrayList) this.e;
        JSONArray jSONArray = new JSONArray();
        for (C8283uo2 c8283uo2 : arrayList) {
            jSONArray.put(new JSONObject().put("id", c8283uo2.a).put("at", c8283uo2.b).put("chat", c8283uo2.c).put("kind", c8283uo2.d).put("owner", c8283uo2.e).put("note", c8283uo2.f).put("outcome", c8283uo2.g));
        }
        Bb3.o((File) this.c, new JSONObject().put("v", 1).put("entries", jSONArray).toString());
    }

    public C8819wo2(Context context, String str, C0991Jn0 c0991Jn0, boolean z, boolean z2) {
        this.c = context;
        this.d = str;
        this.e = c0991Jn0;
        this.a = z;
        this.b = z2;
    }

    public C8819wo2(List list, int[] iArr, boolean z, boolean z2, HashMap map) {
        this.c = list;
        this.d = iArr;
        this.a = z;
        this.b = z2;
        this.e = map;
    }
}
