package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class A12 {
    public final String a;
    public final String b;
    public final List c;
    public final P60 d;
    public final InterfaceC1551Ox1 e;
    public final long f;
    public final Set g;
    public final String h;

    public A12(String str, String str2, List list, P60 p60, InterfaceC1551Ox1 interfaceC1551Ox1) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = p60;
        this.e = interfaceC1551Ox1;
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((C0512Ex1) it.next()).c;
        }
        this.f = j;
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            long j2 = ((C0512Ex1) it2.next()).e;
        }
        List<C0512Ex1> list2 = this.c;
        ArrayList arrayList = new ArrayList();
        for (C0512Ex1 c0512Ex1 : list2) {
            List list3 = AbstractC1136Kx1.a;
            String str3 = c0512Ex1.a;
            String str4 = null;
            str3 = AbstractC8011tn2.u(str3, "voice/", false) ? str3 : null;
            if (str3 != null) {
                String strX = AbstractC5868ln2.X("voice/", str3);
                if (strX.length() > 0) {
                    str4 = strX;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
        }
        this.g = AbstractC6552oM.t0(arrayList);
        this.h = AbstractC5868ln2.p0(16, AbstractC0450Ei.D(MessageDigest.getInstance("SHA-256").digest(AbstractC6552oM.Q(this.c, "\n", null, null, C7677sZ1.e0, 30).getBytes(SD.a)), "", null, null, C7677sZ1.f0, 30));
    }

    public final C0512Ex1 a(String str) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((C0512Ex1) next).a, str)) {
                return (C0512Ex1) next;
            }
        }
        next = null;
        return (C0512Ex1) next;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.f;
    }

    public final String d() {
        return this.b;
    }

    public /* synthetic */ A12(String str, String str2, List list, P60 p60) {
        this(str, str2, list, p60, C1239Lx1.a);
    }
}
