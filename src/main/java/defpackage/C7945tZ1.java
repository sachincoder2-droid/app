package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: tZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7945tZ1 {
    public static final C7592sE0 e = new C7592sE0();
    public static volatile C7945tZ1 f;
    public final File a;
    public final Object b = new Object();
    public List c;
    public boolean d;

    public C7945tZ1(Context context) {
        this.a = new File(context.getFilesDir(), "scheduled_tasks.json");
    }

    public static void g(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((C7409rZ1) obj).m) {
                arrayList.add(obj);
            }
        }
        List listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(24));
        int size = listK0.size() - 30;
        if (size > 0) {
            list.removeAll(AbstractC6552oM.t0(AbstractC6552oM.l0(listK0, size)));
        }
    }

    public final List a() {
        List listK0;
        synchronized (this.b) {
            try {
                List listD = d();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (((C7409rZ1) obj).m) {
                        arrayList.add(obj);
                    }
                }
                listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(23));
            } catch (Throwable th) {
                throw th;
            }
        }
        return listK0;
    }

    public final C7409rZ1 b(InterfaceC0139Bi0 interfaceC0139Bi0) {
        synchronized (this.b) {
            List listD = d();
            int i = 0;
            if (!listD.isEmpty()) {
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    if (((C7409rZ1) it.next()).m && (i = i + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            if (i >= 20) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            Iterator it2 = listD.iterator();
            while (it2.hasNext()) {
                hashSet.add(Long.valueOf(((C7409rZ1) it2.next()).a));
            }
            while (hashSet.contains(Long.valueOf(jCurrentTimeMillis))) {
                jCurrentTimeMillis++;
            }
            C7409rZ1 c7409rZ1 = (C7409rZ1) interfaceC0139Bi0.k(Long.valueOf(jCurrentTimeMillis));
            listD.add(c7409rZ1);
            g(listD);
            f(listD);
            return c7409rZ1;
        }
    }

    public final C7409rZ1 c(long j) {
        Object next;
        C7409rZ1 c7409rZ1;
        synchronized (this.b) {
            try {
                Iterator it = d().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C7409rZ1) next).a != j);
                c7409rZ1 = (C7409rZ1) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7409rZ1;
    }

    public final List d() {
        List list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            C3440cj c3440cjB = X53.b(this.a, C7677sZ1.Q);
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str != null) {
                arrayList.addAll(C7592sE0.e(new JSONArray(str)));
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((C7409rZ1) it.next()).a));
        }
        ArrayList arrayListG = WW.g(System.currentTimeMillis(), arrayList2);
        boolean z = !arrayListG.equals(arrayList2);
        if (z) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C7409rZ1) arrayList.get(i)).a != ((Number) arrayListG.get(i)).longValue()) {
                    arrayList.set(i, C7409rZ1.a((C7409rZ1) arrayList.get(i), ((Number) arrayListG.get(i)).longValue(), 0L, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131070));
                }
            }
        }
        this.c = arrayList;
        if (z) {
            f(arrayList);
        }
        return arrayList;
    }

    public final void e(C7409rZ1 c7409rZ1) {
        synchronized (this.b) {
            List listD = d();
            Iterator it = listD.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((C7409rZ1) it.next()).a == c7409rZ1.a) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (AbstractC2894ag3.b(listD.get(i), c7409rZ1)) {
                return;
            }
            listD.set(i, c7409rZ1);
            f(listD);
        }
    }

    public final void f(List list) {
        this.c = list;
        try {
            boolean z = this.d;
            boolean zIsEmpty = list.isEmpty();
            if (z && zIsEmpty) {
                return;
            }
            Bb3.o(this.a, C7592sE0.f(list).toString());
        } catch (Exception unused) {
        }
    }

    public final C7409rZ1 h(long j, InterfaceC0139Bi0 interfaceC0139Bi0) {
        synchronized (this.b) {
            List listD = d();
            Iterator it = listD.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((C7409rZ1) it.next()).a == j) {
                    break;
                }
                i++;
            }
            if (i < 0) {
                return null;
            }
            C7409rZ1 c7409rZ1 = (C7409rZ1) interfaceC0139Bi0.k(listD.get(i));
            if (!AbstractC2894ag3.b(c7409rZ1, listD.get(i))) {
                listD.set(i, c7409rZ1);
                g(listD);
                f(listD);
            }
            return c7409rZ1;
        }
    }
}
